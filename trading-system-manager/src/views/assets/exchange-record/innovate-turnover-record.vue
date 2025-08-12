<template lang="html">
  <div class="common-main">

    <el-form ref="innovateTurnoverRecordForm" :inline="true" :model="ruleForm" class="search-container" :label-position="'right'" label-width="80px">
      <el-form-item label="Market">
          <el-select v-model="ruleForm.marketId" placeholder="Market" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option :label="item.name" :value="item.id" v-for="item in marketAll" :key="item.id"></el-option>
          </el-select>
        </el-form-item>

     <el-form-item label="Trade Type">
          <el-select v-model="ruleForm.tradeType" placeholder="Trade Type" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option label="Buy" value="1"></el-option>
            <el-option label="Sell" value="2"></el-option>
          </el-select>
        </el-form-item>

      <el-form-item label="Order ID">
          <el-input v-model="ruleForm.orderId" placeholder="Order ID"  class="inputauto" clearable></el-input>
        </el-form-item>

      <el-form-item label="User ID" :span="8">
          <el-input v-model="ruleForm.userId" placeholder="User ID"  class="inputauto" clearable></el-input>
        </el-form-item>

      <el-form-item label="Username" :span="8">
          <el-input v-model="ruleForm.userName" placeholder="Username"  class="inputauto" clearable></el-input>
        </el-form-item>

      <el-form-item label="Phone" :span="8">
          <el-input  class="inputauto" clearable type="number" v-model.number="ruleForm.mobile" placeholder="Phone"></el-input>
        </el-form-item>

      <el-form-item label="Time" class="flex">
          <el-date-picker  class="inputauto" clearable v-model="ruleForm.dateRange" :editable="false" value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange" start-placeholder="Start Date" end-placeholder="End Date">
          </el-date-picker>
        </el-form-item>

      <el-form-item label=" ">
          <el-button icon="el-icon-search"  @click="submitForm('innovateTurnoverRecordForm')">Search</el-button>
          <el-button
          icon="el-icon-download"
          type="primary"
          @click="exportExcel('innovateTurnoverRecordForm','/turnoverOrder/exportList','Innovative Trade Turnover')"
          :disabled="listData.length == 0">Export</el-button>
        </el-form-item>

    </el-form>

    <div class="table">
      <el-table :data="listData" v-loading="listLoading">
        <el-table-column prop="id" label="Order ID" width="180">
        </el-table-column>

        <el-table-column prop="marketName" label="Market" width="180">
        </el-table-column>

        <el-table-column prop="buyOrderId" label="Buyer Order ID" width="180">
        </el-table-column>

        <el-table-column prop="buyUserId" label="Buyer User ID" width="180">
        </el-table-column>

        <el-table-column prop="sellOrderId" label="Seller Order ID" width="180">
        </el-table-column>

        <el-table-column prop="sellUserId" label="Seller User ID" width="180">
        </el-table-column>

<el-table-column prop="tradeType" label="Trade Type">
  <template slot-scope="scope">
    {{scope.row.tradeType|entrustManagerListTradtypeFilter}}
  </template>
</el-table-column>

        <el-table-column prop="price" label="Price">
        </el-table-column>

        <el-table-column prop="volume" label="Volume">
        </el-table-column>

        <el-table-column prop="dealBuyFee" label="Buyer Fee" width="120">
        </el-table-column>

        <el-table-column prop="dealSellFee" label="Seller Fee" width="120">
        </el-table-column>

        <el-table-column prop="created" label="Turnover Time" width="180">
        </el-table-column>

        <el-table-column prop="status" label="Status">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
              {{scope.row.status|entrustManagerListStatusFilter}}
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
import { mapGetters } from 'vuex'
import { assetsApi } from '@/api/assetsApi'
import { commonApi } from '@/api/commonApi'
import {forexConfigApi} from '@/api/coinConfigApi'

export default {
  mixins: [commonMixin],
  data() {
    return {
      marketAll: '',
      ruleForm: {
        marketId: '',
        tradeType: '',
        type: 2, //1 币币交易 2 创新交易
        userId: '',
        orderId:'',
        id: '',
        userName: '',
        dateRange: '',
        mobile: '',
      },

    }
  },
  async mounted() {
    this.marketAll =await forexConfigApi.getMarketAll();
  },

  methods: {
    // 请求数据列表
    listCallback() {
      return assetsApi.getInnovateRecordList(this.ruleForm, this.listQuery.current, this.listQuery.size)
    },

  }
}
</script>

<style lang="css">
</style>
