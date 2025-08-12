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
          <el-input class="inputauto" clearable type="number" v-model.number="ruleForm.mobile" placeholder="Mobile"></el-input>
        </el-form-item>

        <el-form-item label="Coin">
          <el-select v-model="ruleForm.coinId" placeholder="Coin" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option :label="item.name" :value="item.id" v-for="item in coinAll" :key="item.id"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Status">
          <el-select v-model="ruleForm.status" placeholder="Status" class="inputauto" clearable>
            <el-option label="Pending" value="0"></el-option>
            <el-option label="Approved" value="1"></el-option>
            <el-option label="Rejected" value="2"></el-option>
            <el-option label="Recharge Successful" value="3"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Amount" >
          <el-col :span="12">
            <el-input class="inputnumber" placeholder="Min Amount" type="number" v-model.number="ruleForm.numMin" clearable></el-input>
          </el-col>
          <el-col class="line" :span="2">-</el-col>
          <el-col :span="10">
            <el-input class="inputnumber" placeholder="Max Amount" type="number"
                      v-model.number="ruleForm.numMax"
                      clearable></el-input>
          </el-col>
        </el-form-item>

        <el-form-item label="Time">
          <el-date-picker class="widthauto" v-model="ruleForm.dateRange" :editable="false" value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange" start-placeholder="Start Date" end-placeholder="End Date" clearable>
          </el-date-picker>
        </el-form-item>

        <el-form-item label=" ">
          <el-button icon="el-icon-search" @click="submitForm('financialDetailsForm')">Search</el-button>
          <el-button icon="el-icon-download" type="primary" @click="exportExcel('financialDetailsForm','/finance/cashRecharges/exportCNYRecharge','OTC Recharge')" :disabled="listData.length == 0">Export CNY Recharge Records</el-button>
        </el-form-item>

    </el-form>

    <div class="table">
      <el-table :data="listData" style="width: 100%" v-loading="listLoading">
        <el-table-column prop="id" label="Order ID" width="180">
        </el-table-column>
        <el-table-column prop="userId" label="User ID" width="180">
        </el-table-column>

        <el-table-column prop="username" label="Username" width="100">
        </el-table-column>

        <el-table-column prop="realName" label="Real Name" width="100">
        </el-table-column>

        <el-table-column prop="coinName" label="Coin" width="100">
        </el-table-column>

        <el-table-column prop="num" label="Amount(USDT)" width="150">
        </el-table-column>

        <el-table-column prop="fee" label="Fee" width="100">
        </el-table-column>

        <el-table-column prop="mum" label="Received(CNY)" width="150">
        </el-table-column>

        <el-table-column prop="type" label="Payment Method" width="100">
          <template slot-scope="scope">
            {{scope.row.type | rechargeTypeFilter}}
          </template>
        </el-table-column>

        <el-table-column prop="tradeno" label="Order No." width="180">
        </el-table-column>

        <el-table-column prop="remark" label="Reference No." width="120">
        </el-table-column>

        <el-table-column prop="created" label="Recharge Time" width="180">
        </el-table-column>

        <el-table-column prop="lastTime" label="Complete Time" width="200">
        </el-table-column>

        <el-table-column prop="statusStr" label="Status" width="120"> 
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
              {{scope.row.status|rechargeStatusFilter}}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="step" label="Audit Level" width="80">
        </el-table-column>

        <el-table-column prop="auditRemark" label="Audit Remark" class="remarks">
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
        numMin: '',
        numMax: '',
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
      return financeApi.getFinanceRechargeList(this.ruleForm, this.listQuery.current, this.listQuery.size)
    },
  }
}
</script>

<style scoped>

</style>
