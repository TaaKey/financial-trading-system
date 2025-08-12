<template>
  <div class="assets common-main">

    <el-form ref="financeRechargeForm" :inline="true" :model="ruleForm" class="search-container"
             :label-position="'right'" label-width="80px">

        <!-- User ID input -->
        <el-form-item label="User ID">
          <el-input v-model="ruleForm.userId" placeholder="User ID" clearable></el-input>
        </el-form-item>

        <!-- Username input -->
        <el-form-item label="Username">
          <el-input v-model="ruleForm.userName" placeholder="Username" clearable></el-input>
        </el-form-item>

        <!-- Mobile Number input -->
        <el-form-item label="Mobile Number" :span="8">
          <el-input class="inputnumber" type="number" v-model.number="ruleForm.mobile"
                    placeholder="Mobile Number" clearable></el-input>
        </el-form-item>

        <!-- Withdrawal Status selection -->
        <!-- 0-Pending; 1-Approved; 2-Rejected; 3-Completed -->
        <el-form-item label="Status">
          <el-select v-model="ruleForm.status" placeholder="Status" clearable>
            <el-option label="All" value=""></el-option>
            <el-option label="Pending" value="0"></el-option>
            <el-option label="Approved" value="1"></el-option>
            <el-option label="Rejected" value="2"></el-option>
            <el-option label="Completed" value="3"></el-option>
          </el-select>
        </el-form-item>

        <!-- Withdrawal Amount range input -->
        <el-form-item label="Withdrawal Amount">
          <el-col :span="10">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.numMin"
                      placeholder="" clearable></el-input>
          </el-col>
          <el-col class="line" :span="2">-</el-col>
          <el-col :span="10">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.numMax"
                      placeholder="" clearable></el-input>
          </el-col>
        </el-form-item>

        <!-- Date range picker -->
        <el-form-item label="Date">
          <el-date-picker class="widthauto" v-model="ruleForm.dateRange" :editable="false"
                          value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange"
                          start-placeholder="Start Date" end-placeholder="End Date" clearable>
          </el-date-picker>
        </el-form-item>

        <!-- Search and Export buttons -->
        <el-form-item label=" ">
          <el-button icon="el-icon-search" @click="submitForm('financeRechargeForm')">Search</el-button>
          <el-button icon="el-icon-download" type="primary"
                     @click="exportExcel('financeRechargeForm','/finance/cashWithdrawals/exportCNYWithDrawals','GCN Withdrawal Examination')"
                     :disabled="listData.length == 0">Export (GCN Withdrawal Examination Records)
          </el-button>
        </el-form-item>

    </el-form>

    <!-- Data table -->
    <div class="table">
      <el-table :data="listData" style="width: 100%" v-loading="listLoading">
        <el-table-column prop="id" label="ID" width="180">
        </el-table-column>

        <el-table-column prop="userId" label="User ID" width="180">
        </el-table-column>

        <el-table-column prop="username" label="Username" width="100">
        </el-table-column>

        <el-table-column prop="num" label="Withdrawal Amount (USDT)" width="150">
        </el-table-column>

        <el-table-column prop="fee" label="Fee" width="100">
        </el-table-column>

        <el-table-column prop="mum" label="Arrival Amount (CNY)" width="150">
        </el-table-column>

        <el-table-column prop="truename" label="Withdrawal Account Name" width="150">
        </el-table-column>

        <el-table-column prop="bankNameAndCard" label="Bank Name/Account" width="150">
         <template slot-scope="scope">
              {{scope.row.bank}}{{scope.row.bankCard}}
          </template>
        </el-table-column>

        <el-table-column prop="created" label="Application Time" width="160">
        </el-table-column>

        <el-table-column prop="lastTime" label="Completion Time" width="200">
        </el-table-column>

        <el-table-column prop="status" label="Status" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
              {{scope.row.status | withdrawStatusFilter}}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column prop="remark" label="Audit Remark">
        </el-table-column>

        <el-table-column prop="step" label="Audit Level" width="80">
        </el-table-column>

        <el-table-column label="Action" width="100">
          <template slot-scope="scope">
            <el-button
              @click="handleAudit(scope.row)"
              type="primary"
              size="small"
              v-if="scope.row.status == 0">Audit
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- Audit dialog -->
    <el-dialog width="600px" title="Audit Prompt" :visible.sync="dialogFormVisible">
      <el-form :model="auditForm" :rules="auditRules" ref="ruleRef">
        <el-form-item label="Audit Remark" :label-width="'120px'" prop="remark">
          <el-input v-model="auditForm.remark"></el-input>
        </el-form-item>
        <el-form-item class="dialog-footer">
          <el-button @click="auditOperant('reject','ruleRef')">Reject</el-button>
          <el-button type="primary" @click="auditOperant('accept','ruleRef')">Accept</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <!-- Pagination -->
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
        remark: '',
        name: 'Over-the-counter Withdrawal Examination',
        coinAll: '',
        postData: {},
        ruleForm: {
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
      // Request data list
      listCallback() {
        return financeApi.getFinanceWithdrawalsList(this.ruleForm, this.listQuery.current, this.listQuery.size)
      },

      // Withdrawal audit
      handleAudit(row) {
        this.dialogFormVisible = true;
        this.postData.id = row.id;
        this.auditForm.remark = '';
        if (this.$refs['ruleRef']) {
          this.$refs['ruleRef'].resetFields();
        }
      },

      // Audit operation
      auditOperant(type, formName) {
        this.postData.remark = this.auditForm.remark;
        // Reject audit
        if (type == 'reject') {
          this.$refs[formName].validate((valid) => {
            if (valid) {
              this.postData.status = 2;
              this.request();
            } else {
              return false;
            }
          })
        } else if (type == 'accept') {
          this.postData.status = 1;
          this.$refs[formName].resetFields();
          this.request();
        }
      },

      async request() {
        await financeApi.checkFinanceWithdrawals(this.postData);
        this.$notify({
          type: 'success',
          title: 'Prompt',
          message: 'Operation successful!',
        });
        this.dialogFormVisible = false;
        this._getList();
      }
    }
  }
</script>

<style scoped>

</style>