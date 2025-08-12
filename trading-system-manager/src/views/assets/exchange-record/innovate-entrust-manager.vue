<template lang="html">
  <div class="common-main">

    <el-form ref="innovateEntrustManagerForm" :inline="true" :model="ruleForm" class="search-container" :label-position="'right'" label-width="80px">

        <el-form-item label="Market">
          <el-select v-model="ruleForm.marketId" placeholder="Market" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option :label="item.name" :value="item.id" v-for="item in marketAll" :key="item.id"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Trade Type">
          <el-select v-model="ruleForm.type" placeholder="Trade Type" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option label="Buy" value="1"></el-option>
            <el-option label="Sell" value="2"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Price Type">
          <el-select v-model="ruleForm.priceType" placeholder="Price Type" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option label="Market Price" value="1"></el-option>
            <el-option label="Limit Price" value="2"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Order Type">
          <el-select v-model="ruleForm.orderType" placeholder="Order Type" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option label="Open" value="1"></el-option>
            <el-option label="Close" value="2"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Trade Status">
          <el-select v-model="ruleForm.status" placeholder="Trade Status" class="inputauto" clearable>
            <el-option label="All" value=""></el-option>
            <el-option label="Pending" value="0"></el-option>
            <el-option label="Completed" value="1"></el-option>
            <el-option label="Cancelled" value="2"></el-option>
            <el-option label="Abnormal" value="4"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Order ID">
          <el-input v-model="ruleForm.id" placeholder="Order ID"  class="inputauto" clearable></el-input>
        </el-form-item>

        <el-form-item label="User ID" :span="8">
          <el-input v-model="ruleForm.userId" placeholder="User ID"  class="inputauto" clearable></el-input>
        </el-form-item>

        <el-form-item label="Username" :span="8">
          <el-input v-model="ruleForm.userName" placeholder="Username" class="inputauto" clearable></el-input>
        </el-form-item>

        <el-form-item label="Phone" :span="8">
          <el-input  class="inputauto" clearable type="number" v-model.number="ruleForm.mobile" placeholder="Phone"></el-input>
        </el-form-item>

        <el-form-item label="Time" class="flex">
          <el-date-picker  class="inputauto" clearable v-model="ruleForm.dateRange" :editable="false" value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange" start-placeholder="Start Date" end-placeholder="End Date">
          </el-date-picker>
        </el-form-item>

        <el-form-item label=" ">
          <el-button icon="el-icon-search" @click="submitForm('innovateEntrustManagerForm')">Search</el-button>
          <el-button icon="el-icon-download" type="primary" @click="exportExcel('innovateEntrustManagerForm','/forexEntrustOrder/exportList','Innovative Trade Entrust')" :disabled="listData.length == 0">Export</el-button>
        </el-form-item>

    </el-form>

    <div class="table">
      <el-table
        :data="listData" style="width: 100%" v-loading="listLoading">
        <el-table-column prop="id" label="Order ID" width="180">
        </el-table-column>

        <el-table-column prop="userId" label="User ID" width="180">
        </el-table-column>

        <el-table-column prop="userName" label="Username">
        </el-table-column>

        <el-table-column prop="marketName" label="Market" width="120">
        </el-table-column>

        <el-table-column prop="price" label="Entrust Price">
        </el-table-column>

        <el-table-column prop="volume" label="Entrust Quantity">
        </el-table-column>

        <el-table-column prop="type" label="Trade Type">
          <template slot-scope="scope">
            {{scope.row.type|entrustManagerListTradtypeFilter}}
          </template>
        </el-table-column>

        <el-table-column prop="priceType" label="Price Type">
          <template slot-scope="scope">
            {{scope.row.priceType|invovateListFilter}}
          </template>
        </el-table-column>

        <el-table-column prop="tradeType" label="Order Type">
          <template slot-scope="scope">
            {{scope.row.tradeType|invovateOrderTypeFilter}}
          </template>
        </el-table-column>

        <el-table-column prop="fee" label="Fee">
        </el-table-column>

        <el-table-column prop="lockMargin" label="Locked Margin" width="120">
        </el-table-column>

        <el-table-column prop="deal" label="Dealt Quantity">
        </el-table-column>

        <el-table-column prop="created" label="Entrust Time" width="180">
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
import {forexConfigApi} from '@/api/coinConfigApi'

export default {
  mixins: [commonMixin],
  data() {
    return {
      marketAll: '',
      ruleForm: {
        marketId: '',
        type: '',
        priceType:'',
        orderType:'',
        status:'',
        id: '',
        userId: '',
        userName: '',
        mobile: '',
        dateRange: '',
        type: '',
      },

    }
  },
  async mounted() {
    this.marketAll =await forexConfigApi.getMarketAll();
  },
  created() {
  },
  methods: {

    // 请求数据列表
    listCallback() {
      return assetsApi.getInnovateEntrustManagerList(this.ruleForm, this.listQuery.current, this.listQuery.size)
    },

  }
}
</script>

<style lang="css">
</style>
