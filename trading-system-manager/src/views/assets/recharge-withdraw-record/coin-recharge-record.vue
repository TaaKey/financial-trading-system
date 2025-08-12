<template>
  <div class="assets common-main">
    <el-form ref="financialDetailsForm" :inline="true" :model="ruleForm" :rules="rules"
             class="search-container" :label-position="'right'" label-width="80px">

        <el-form-item label="User ID">
          <el-input v-model="ruleForm.userId" placeholder="User ID" class="inputauto"
                    clearable></el-input>
        </el-form-item>

        <el-form-item label="Username">
          <el-input v-model="ruleForm.userName" placeholder="Username" class="inputauto"
                    clearable></el-input>
        </el-form-item>

        <el-form-item label="Mobile" :span="8">
          <el-input class="inputnumber inputauto" type="number" v-model.number="ruleForm.mobile"
                    placeholder="Mobile" clearable></el-input>
        </el-form-item>

        <el-form-item label="Coin">
          <el-select v-model="ruleForm.coinId" placeholder="Coin" clearable>
            <el-option label="All" value=""></el-option>
            <el-option :label="item.name" :value="item.id" v-for="item in coinAll"
                       :key="item.id"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Status" clearable>
          <el-select v-model="ruleForm.status" placeholder="Status" clearable>
            <el-option label="Pending" value="0"></el-option>
            <el-option label="Recharge Failed" value="1"></el-option>
            <el-option label="Receipt Failed" value="2"></el-option>
            <el-option label="Receipt Successful" value="3"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Amount">
          <el-col :span="12">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.numMin"
                      placeholder="Min Amount" clearable></el-input>
          </el-col>
          <el-col class="line" :span="1">-</el-col>
          <el-col :span="10">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.numMax"
                      placeholder="Max Amount" clearable></el-input>
          </el-col>
        </el-form-item>

        <el-form-item label="Time">
          <el-date-picker class="widthauto" v-model="ruleForm.dateRange" :editable="false"
                          value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange"
                          start-placeholder="Start Date" end-placeholder="End Date" clearable>
          </el-date-picker>
        </el-form-item>

        <el-form-item label=" ">
          <el-button icon="el-icon-search" @click="submitForm('financialDetailsForm')">Search
          </el-button>
          <el-button icon="el-icon-download" type="primary"
                     @click="exportExcel('financialDetailsForm','/coinRecharge/exportCoinRecharge','Coin Recharge Records')"
                     :disabled="listData.length == 0">Export（exportCoinRecharge）
          </el-button>
        </el-form-item>

    </el-form>

    <div class="table">
      <el-table :data="listData" style="width: 100%" v-loading="listLoading">
        <el-table-column prop="id" label="Order ID" width="180">
        </el-table-column>

        <el-table-column prop="userId" label="User ID" width="180">
        </el-table-column>

        <el-table-column prop="username" label="Username">
        </el-table-column>

        <el-table-column prop="coinName" label="Coin Name">
        </el-table-column>

        <el-table-column prop="amount" label="Amount">
        </el-table-column>

        <el-table-column prop="address" label="Receiving Address" width="200">
        </el-table-column>

        <el-table-column prop="txid" label="Transaction ID" width="200">
        </el-table-column>

        <el-table-column prop="created" label="Recharge Time" width="200">
        </el-table-column>

        <el-table-column prop="lastUpdateTime" label="Completion Time" width="200">
        </el-table-column>

        <!-- <el-table-column prop="status" label="Status" width="100">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter2">
             {{scope.row.status|rechargeStatusFilter}}
            </el-tag>
          </template>
        </el-table-column> -->

      </el-table>
    </div>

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
        coinAll: '',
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
            // {required: true, message: '请输入标题', trigger: 'blur'},
          ],
        },
      }
    },
    computed: {
      ...mapGetters(['getCoinAll'])
    },
    mounted() {
      this.coinAll = this.getCoinAll
    },
    methods: {
      // 请求数据列表
      listCallback() {
        return financeApi.getCoinRecharge(this.ruleForm, this.listQuery.current, this.listQuery.size)
      },
    }
  }
</script>

<style scoped>

</style>