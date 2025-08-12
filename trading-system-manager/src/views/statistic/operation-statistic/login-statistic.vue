<template>
  <div class="common-main">
    <!-- Search Form -->
    <el-form :rules="rules" :model="ruleForm" ref="ruleForm" label-width="100px" class="search-container">
      <el-form-item label="Statistic Time" prop="countTime">
        <el-date-picker
          v-model="ruleForm.dateRange"
          type="daterange"
          align="right"
          start-placeholder="Start Date"
          end-placeholder="End Date"
          :picker-options="datePickerOptions"
          value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      
      <div class="operation-container">
        <el-button icon="el-icon-search" @click="submitForm('ruleForm')">Search</el-button>
      </div>
    </el-form>
    <!-- Search Form End -->

    <!-- Table -->
    <el-table
      ref="multipleTable"
      :data="listData"
      tooltip-effect="dark"
      style="width:100%"
      @selection-change="handleSelectionChange"
      v-loading="listLoading"
    >
      <el-table-column 
        label="Statistic Time"
        prop="loginDate"
      >
      </el-table-column>
      <el-table-column 
        label="Login Users"
        prop="loginNum"
      >
      </el-table-column>
      <el-table-column 
        label="Trading Users"
        prop="tradeNum"
      >
      </el-table-column>
      <el-table-column 
        label="Recharge Users"
        prop="rechargeNum"
      >
      </el-table-column>
      <el-table-column 
        label="Withdrawal Users"
        prop="withdrawNum"
      >
      </el-table-column>
      <el-table-column 
        label="Coin Recharge Users"
        prop="rechargeCoinNum"
      >
      </el-table-column>
      <el-table-column 
        label="Coin Withdrawal Users"
        prop="withdrawCoinNum"
      >
      </el-table-column>
    </el-table>
    <!-- Table End -->

    <!-- Page -->
    <el-pagination
      class="pagination-container"
      background
      layout="total,prev, pager, next"
      :current-page.sync="listQuery.current"
      :page-size="listQuery.size"
      :total="listQuery.total"
      @current-change="handlePageChange"
    >
    </el-pagination>
    <!-- Page End -->
  </div>
</template>

<script>
import {countApi} from "@/api/countApi";
import commonMixin from "@/components/mixin/common-mixin"
export default {
  mixins:[commonMixin],
  data() {
    return {
      rules:{},
      ruleForm:{}
    }
  },
  methods: {
    listCallback(){
      let url = '/users/count/login';
      return countApi.getCountList(this.ruleForm,this.listQuery.current, this.listQuery.size,url);
    }
  }
}
</script>