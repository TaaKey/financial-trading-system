<template>
  <div class="assets common-main">
    <el-form ref="financialDetailsForm" :inline="true" :model="ruleForm" :rules="rules" class="search-container" :label-position="'right'" label-width="80px">

        <el-form-item label="User ID">
          <el-input v-model="ruleForm.userId" placeholder="User ID" class="inputauto" clearable></el-input>
        </el-form-item>

        <el-form-item label="Username">
          <el-input v-model="ruleForm.userName" placeholder="Username" class="inputauto"
                    clearable></el-input>
        </el-form-item>

        <el-form-item label="Mobile" :span="8">
          <el-input class="inputnumber inputauto" type="number" v-model.number="ruleForm.mobile" placeholder="Mobile" clearable></el-input>
        </el-form-item>

        <el-form-item label="Coin">
          <el-select v-model="ruleForm.coinId" placeholder="Coin" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option :label="item.name" :value="item.id" v-for="item in coinAll" :key="item.id"></el-option>
          </el-select>
        </el-form-item>

      <!-- 0-审核中；1-审核通过；2-拒绝；3-提币成功；4：撤销；5-打币中 -->
        <el-form-item label="Status">
          <el-select v-model="ruleForm.status" placeholder="Status" clearable>
            <el-option label="Pending" value="0"></el-option>
            <el-option label="Withdraw Successful" value="1"></el-option>
            <el-option label="Rejected" value="2"></el-option>
            <el-option label="Revoked" value="3"></el-option>
            <el-option label="Approved" value="4"></el-option>
            <el-option label="Transfer Successful" value="5"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Withdraw Amount">
          <el-col :span="12">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.startAmount" placeholder="" clearable></el-input>
          </el-col>
          <el-col class="line" :span="2">-</el-col>
          <el-col :span="10">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.endAmount" placeholder="" clearable></el-input>
          </el-col>
        </el-form-item>

        <el-form-item label="Time" >
          <el-date-picker class="widthauto" v-model="ruleForm.dateRange" :editable="false" value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange" start-placeholder="Start Date" end-placeholder="End Date" clearable>
          </el-date-picker>
        </el-form-item>

        <el-form-item label=" ">
          <el-button icon="el-icon-search" @click="submitForm('financialDetailsForm')">Search</el-button>
          <el-button icon="el-icon-download" type="primary" @click="exportExcel('financialDetailsForm','/coinWithdraw/exportList','Withdraw Records')" :disabled="listData.length == 0">Export（exportList）</el-button>
        </el-form-item>

    </el-form>

    <div class="table">
      <el-table :data="listData" style="width: 100%" v-loading="listLoading">
        <el-table-column prop="id" label="Order ID">
        </el-table-column>

        <el-table-column prop="userName" label="Username" width="120">
        </el-table-column>

        <el-table-column prop="coinName" label="Coin Name">
        </el-table-column>

        <el-table-column prop="num" label="Withdraw Amount">
        </el-table-column>

        <el-table-column prop="mum" label="Actual Withdraw">
        </el-table-column>

        <el-table-column prop="fee" label="Fee">
        </el-table-column>

        <el-table-column prop="address" label="Wallet Address" width="200">
        </el-table-column>

        <el-table-column prop="txid" label="Transaction ID" width="200">
        </el-table-column>

        <el-table-column prop="created" label="Application Time" width="160">
        </el-table-column>

        <el-table-column prop="auditTime" label="Audit Time" width="160">
        </el-table-column>

        <el-table-column prop="remark" label="Audit Remark">
        </el-table-column>

        <el-table-column prop="status" label="Status" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
              {{scope.row.status | coninWithdrawTypeFilter}}
            </el-tag>
          </template>
        </el-table-column>

      </el-table>
    </div>

    <el-pagination class="pagination-container" background layout="total,prev, pager, next" :current-page.sync="listQuery.current" :page-size="listQuery.size" :total="listQuery.total" @current-change="handlePageChange">
    </el-pagination>
  </div>
</template>

<script>
import commonMixin from '@/components/mixin/common-mixin'
import {mapGetters} from 'vuex'
import { financeApi } from "@/api/financeApi";
export default {
  mixins: [commonMixin],
  data() {
    return {
      coinAll:'',
      ruleForm: {
        coinId:'',
        userId: '',
        userName: '',
        mobile: '',
        status: '',
        endAmount: '',
        startAmount: '',
        dateRange: ''
      },
      rules: {
        title: [
          // {required: true, message: '请输入标题', trigger: 'blur'},
        ],
      },
    }
  },
  computed:{
    ...mapGetters(['getCoinAll'])
  },
  mounted(){
    this.coinAll = this.getCoinAll
  },
  methods: {
    // 请求数据列表
    listCallback() {
      return financeApi.getCoinWithdraw(this.ruleForm, this.listQuery.current, this.listQuery.size)
    },
  }
}
</script>

<style scoped>

</style>
