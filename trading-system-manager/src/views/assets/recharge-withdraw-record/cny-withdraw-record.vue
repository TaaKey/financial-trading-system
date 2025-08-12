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

        <el-form-item label="Status">
          <el-select v-model="ruleForm.status" placeholder="Status" clearable>
            <el-option label="Pending" value="0"></el-option>
            <el-option label="Approved" value="1"></el-option>
            <el-option label="Rejected" value="2"></el-option>
            <el-option label="Withdrawal Successful" value="3"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Withdrawal Amount" >
          <el-col :span="12">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.numMin"
                      placeholder="Minimum Withdrawal Amount" clearable></el-input>
          </el-col>
          <el-col class="line" :span="2">-</el-col>
          <el-col :span="10">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.numMax"
                      placeholder="Maximum Withdrawal Amount" clearable></el-input>
          </el-col>
        </el-form-item>

        <el-form-item label="Time" >
          <el-date-picker class="widthauto" v-model="ruleForm.dateRange" :editable="false" value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange" start-placeholder="Start Date" end-placeholder="End Date" clearable>
          </el-date-picker>
        </el-form-item>

        <el-form-item label=" ">
          <el-button icon="el-icon-search" @click="submitForm('financialDetailsForm')">Search</el-button>
          <el-button icon="el-icon-download" type="primary" @click="exportExcel('financialDetailsForm','/finance/cashWithdrawals//records/export','OTC Withdrawal')" :disabled="listData.length == 0">Export（exportCNYWithDrawals）</el-button>
          <!-- <el-button type="primary" @click="exportExcel()" :disabled="listData.length == 0">Export</el-button> -->
        </el-form-item>

    </el-form>

    <div class="table">
      <el-table :data="listData" ref="listDataTable" style="width: 100%" v-loading="listLoading">
        <el-table-column prop="id" label="Order ID" width="180">
        </el-table-column>

        <el-table-column prop="userId" label="User ID" width="180">
        </el-table-column>

        <el-table-column prop="username" label="Username" width="180">
        </el-table-column>

        <el-table-column prop="num" label="Withdrawal Amount(USDT)" width="150">
        </el-table-column>

        <el-table-column prop="fee" label="Fee">
        </el-table-column>

        <el-table-column prop="mum" label="Received Amount(CNY)" width="120">
        </el-table-column>

        <el-table-column prop="truename" label="Withdrawal Account Name" width="120">
        </el-table-column>

        <el-table-column prop="bank" label="Bank Name/Account" width="180">
          <template slot-scope="scope">
              {{scope.row.bank}}{{scope.row.bankCard}}
          </template>
        </el-table-column>

        <el-table-column prop="created" label="Application Time" width="180">
        </el-table-column>

        <el-table-column prop="lastTime" label="Completion Time" width="180">
        </el-table-column>

        <!-- <el-table-column prop="status" label="Status" width="120" >
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
              {{scope.row.statusStr}}
            </el-tag>
          </template>
        </el-table-column> -->

        <el-table-column prop="statusStr" label="Status" width="120">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
             {{scope.row.status|withdrawStatusFilter}}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column prop="remark" label="Audit Remark">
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
          // {required: true, message: 'Please enter the title', trigger: 'blur'},
        ],
      },
    }
  },
  computed:{
    ...mapGetters(['getCoinAll'])
  },
  mounted(){
    this.marketAll = this.getCoinAll
    console.log(this.$refs.listDataTable);
  },
  methods: {
    // Request data list
    listCallback() {
      return financeApi.getFinanceWithdrawalsList(this.ruleForm, this.listQuery.current, this.listQuery.size)
    },
    // Request excel data
    exportListCallback(){
      return financeApi.getFinanceWithdrawalsList(this.ruleForm, this.listQuery.current, 2000)
    },
    // // Export excel
    // exportExcel(){
    //   let listDataTable = this.$refs.listDataTable.columns;
    //
    //   let excelOption = {
    //     tHeader   :[],
    //     filterVal :[],
    //     filename  :'OTC Withdrawal Records'
    //   }
    //
    //   for (var variable in listDataTable) {
    //     if (listDataTable.hasOwnProperty(variable)) {
    //       excelOption.tHeader.push(listDataTable[variable].label)
    //       excelOption.filterVal.push(listDataTable[variable].property)
    //     }
    //   }
    //   this.getExportExcel(excelOption);
    // },

  }
}
</script>

<style scoped>

</style>