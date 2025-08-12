<!-- Recharge Statistics -->
<template>
  <div class="common-main">
    <!-- Search Form -->
    <el-form :rules="rules" :model="ruleForm" ref="ruleForm" label-width="100px" class="search-container">
      <el-form-item label="Statistic Time" prop="countTime">
        <!-- Date Picker -->
        <el-date-picker
          v-model="ruleForm.dateRange"
          type="daterange"
          align="right"
          unlink-panels
          range-separator="-"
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
      style="width: 100%"
      @selection-change="handleSelectionChange"
      v-loading="listLoading"
    >
    <el-table-column
      prop="created"
      label="Statistic Time"
    >
    </el-table-column>

    <el-table-column
      prop="sumAmount"
      label="Recharge Amount"
    >
    </el-table-column>

    <!--<el-table-column-->
      <!--prop="sumMum"-->
      <!--label="Arrival Amount"-->
    <!--&gt;-->
    <!--</el-table-column>-->

    <el-table-column
      prop="counts"
      label="Recharge Count"
    >
    </el-table-column>

    <!--<el-table-column-->
      <!--prop="validCounts"-->
      <!--label="Successful Count"-->
    <!--&gt;-->
    <!--</el-table-column>-->

    <el-table-column
      prop="userCounts"
      label="Recharge Users"
    >
    </el-table-column>

    <el-table-column
      prop="userId"
      label="Most Recharge User ID"
    >
    </el-table-column>
    </el-table>
    <!-- Table End-->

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
import commonMixin from '@/components/mixin/common-mixin'
export default {
  mixins: [commonMixin],
  data() {
    return {
      rules:{},
      ruleForm:{}
    }
  },
  methods: {
    listCallback(){
      let url = '/coinRechargeCount/getList';
      return countApi.getCountList(this.ruleForm,this.listQuery.current, this.listQuery.size,url);
    }
  }
}
</script>

<style scoped>

</style>