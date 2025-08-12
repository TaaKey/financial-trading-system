<template>
  <div class="assets common-main">

    <el-form ref="financeRechargeForm" :inline="true" :model="ruleForm" class="search-container"
             :label-position="'right'" label-width="80px">

      <el-form-item label="User ID">
        <el-input v-model="ruleForm.userId" placeholder="User ID" clearable></el-input>
      </el-form-item>

      <el-form-item label="Name">
        <el-input v-model="ruleForm.userName" placeholder="Name" clearable></el-input>
      </el-form-item>

      <el-form-item label="Mobile Number">
        <el-input class="inputnumber" type="number" v-model.number="ruleForm.mobile"
                  placeholder="Mobile Number" clearable></el-input>
      </el-form-item>

      <el-form-item label="Coin">
        <el-select v-model="ruleForm.coinId" placeholder="Coin" clearable>
          <el-option label="All" value=""></el-option>
          <el-option :label="item.name" :value="item.id" v-for="item in coinAll"
                     :key="item.id"></el-option>
        </el-select>
      </el-form-item>

      <!-- 0-审核中；1-审核通过；2-拒绝；3-提币成功；4：撤销；5-打币中； -->
      <el-form-item label="Status">
        <el-select v-model="ruleForm.status" placeholder="Status" clearable>
          <el-option label="Pending Review" value="0"></el-option>
          <el-option label="Withdrawal Successful" value="1"></el-option>
          <el-option label="Review Rejected" value="2"></el-option>
          <el-option label="Cancelled" value="3"></el-option>
          <el-option label="Review Approved" value="4"></el-option>
          <el-option label="Transferring" value="5"></el-option>
          <el-option label="Wallet Exception, Pending Review" value="6"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Withdrawal Amount">
        <el-col :span="12">
          <el-input class="inputnumber" type="number" v-model.number="ruleForm.startAmount"
                    placeholder="" clearable></el-input>
        </el-col>
        <el-col class="line" :span="2">-</el-col>
        <el-col :span="10">
          <el-input class="inputnumber" type="number" v-model.number="ruleForm.endAmount"
                    placeholder="" clearable></el-input>
        </el-col>
      </el-form-item>

      <el-form-item label="Date">
        <el-date-picker class="widthauto" v-model="ruleForm.dateRange" :editable="false"
                        value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange"
                        start-placeholder="Start Date" end-placeholder="End Date" clearable>
        </el-date-picker>
      </el-form-item>

      <el-form-item label=" ">
        <el-button icon="el-icon-search" @click="submitForm('financeRechargeForm')">Search</el-button>
        <el-button icon="el-icon-download" type="primary"
                   @click="exportExcel('financeRechargeForm','/coinWithdraw/exportList','Digital Currency Withdrawal Review')"
                   :disabled="listData.length == 0">Export (Digital Currency Withdrawal Review Records)
        </el-button>
      </el-form-item>

    </el-form>

    <div class="table">
      <el-table :data="listData" style="width: 100%" v-loading="listLoading">
        <el-table-column prop="id" label="ID" width="80">
        </el-table-column>

        <el-table-column prop="userName" label="User Name" width="100">
        </el-table-column>

        <el-table-column prop="coinName" label="Coin Name">
        </el-table-column>

        <el-table-column prop="num" label="Withdrawal Quantity">
        </el-table-column>

        <el-table-column prop="mum" label="Actual Withdrawal">
        </el-table-column>

        <el-table-column prop="fee" label="Fee">
        </el-table-column>

        <el-table-column prop="address" label="Wallet Address" width="200">
        </el-table-column>

        <el-table-column prop="txid" label="Transaction ID" width="200">
        </el-table-column>

        <el-table-column prop="created" label="Application Time" width="160">
        </el-table-column>

        <el-table-column prop="auditTime" label="Review Time" width="160">
        </el-table-column>

        <el-table-column prop="remark" label="Review Remark" width="150">
        </el-table-column>

        <el-table-column prop="status" label="Status" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
              {{scope.row.status | coninWithdrawTypeFilter}}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="type" label="Transfer Type" width="80">
          <template slot-scope="scope">
            {{scope.row.type | withdrawType}}
          </template>
        </el-table-column>
        <el-table-column prop="step" label="Review Level" width="80">
        </el-table-column>

        <el-table-column label="Action" width="100">
          <template slot-scope="scope">
            <el-button @click="handleAudit(scope.row)"
                       type="primary"
                       size="small"
                       v-if="scope.row.status == 0">
              Review
            </el-button>
            <!--手动打款-->
            <el-button @click="handleManualWithdraw(scope.row)"
                       type="primary"
                       size="small"
                       v-if="scope.row.status == 4 && scope.row.type ==2">
              Confirm Transfer
            </el-button>

          </template>
        </el-table-column>
      </el-table>
    </div>
    <!--审核对话框-->
    <el-dialog width="600px" title="Review Prompt" :visible.sync="dialogFormVisible">
      <el-form :model="auditForm" :rules="auditRules" ref="ruleRef">
        <el-form-item label="Review Remark" :label-width="'120px'" prop="remark">
          <el-input v-model="auditForm.remark"></el-input>
        </el-form-item>
        <el-form-item class="dialog-footer">
          <el-button @click="submitAudit('reject','ruleRef')">Reject</el-button>
          <el-button type="primary" @click="submitAudit('accept','ruleRef')">Approve</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
    <!--手动打款对话框-->
    <el-dialog width="600px" title="Manual Transfer Information" :visible.sync="manualVisible">
      <el-form :model="manualForm" :rules="manualRules" ref="manualRef">
        <el-form-item label="Transaction ID" :label-width="'120px'" prop="txid">
          <el-input v-model="manualForm.txid"></el-input>
        </el-form-item>
        <el-form-item label="Chain Fee" :label-width="'120px'" prop="chainFee">
          <el-input type="number" v-model="manualForm.chainFee"></el-input>
        </el-form-item>
        <el-form-item class="dialog-footer">
          <el-button type="primary" @click="submitManual('manualRef')">Confirm</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <el-pagination class="pagination-container" background layout="total,prev, pager, next"
                   :current-page.sync="listQuery.current" :page-size="listQuery.size"
                   :total="listQuery.total" @current-change="handlePageChange">
    </el-pagination>

  </div>
</template>

<script>
  import commonMixin from '@/components/mixin/common-mixin'
  import {mapGetters} from 'vuex'
  import {financeApi} from "@/api/financeApi";

  export default {
    mixins: [commonMixin],
    data() {
      return {
        dialogFormVisible: false,
        manualVisible:false,
        remark: '',
        name: 'Digital Currency Withdrawal Review',
        coinAll: '',
        postData: {},
        ruleForm: {
          coinId: '',
          userId: '',
          userName: '',
          mobile: '',
          status: '',
          numMin: '',
          numMax: '',
          dateRange: ''
        },
        rules: {
          title: [
            // {required: true, message: 'Please enter the title', trigger: 'blur'},
          ],
        },
        auditForm: {
          remark: '',
        },
        auditRules: {
          remark: [{required: true, message: 'Please enter the reason for rejection', trigger: 'blur'}]
        },
        manualForm:{
          txid:"",
          chainFee:""
        },
        manualRules:{
          txid: [{required: true, message: 'Please enter the transaction ID', trigger: 'blur'}],
          chainFee: [{required: true, message: 'Please enter the chain fee', trigger: 'blur'}]
        }
      }
    },
    computed: {
      ...mapGetters(['getCoinAll'])
    },
    mounted() {
      this.coinAll = this.getCoinAll;
    },
    methods: {
      // 请求数据列表
      async listCallback() {
        return await financeApi.getCoinWithdraw(this.ruleForm, this.listQuery.current,
          this.listQuery.size)
      },

      // 充值审核
      handleAudit(row) {
        this.dialogFormVisible = true;
        this.postData.id = row.id;
        this.auditForm.remark = '';
      },
      // 手动打款
      handleManualWithdraw(row){
        this.manualForm = {}
        this.manualVisible = true
        this.manualForm.id = row.id;
      },
      submitManual(formName){
        this.$refs[formName].validate((valid) => {
          if (valid) {
            this._manualWithdraw()
          } else {
            console.log('error submit!!');
            return false;
          }
        });
      },

      async _manualWithdraw(){
        await financeApi.manualWithdraw(this.manualForm);

        setTimeout(()=>{
          this.$notify({
            type: 'success',
            title: 'Prompt',
            message: 'Operation successful!',
          });
          this._getList();
          this.manualVisible = false;

        },2000)
      },
      // 审核操作
      submitAudit(type, formName) {

        // 拒绝审核
        if (type == 'reject') {
          this.$refs[formName].validate((valid) => {
            if (valid) {
              this.postData.remark = this.auditForm.remark;
              this.postData.status = 2;
              this._withdrawAudit();
            } else {
              return false;
            }
          })
        } else if (type == 'accept') {
          this.postData.status = 4;
          this.$refs[formName].resetFields();
          this._withdrawAudit();
        }


      },

      async _withdrawAudit() {
        await financeApi.checkCoinWithdraw(this.postData);
        this.$notify({
          type: 'success',
          title: 'Prompt',
          message: 'Operation successful!',
        });
        this._getList();
        this.dialogFormVisible = false;
      }
    }
  }
</script>

<style scoped>

</style>