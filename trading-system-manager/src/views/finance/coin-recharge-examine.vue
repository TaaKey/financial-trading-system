<template>
<div class="assets common-main">

  <el-form ref="financeRechargeForm" :inline="true" :model="ruleForm" class="form-top" :label-position="'right'" label-width="80px">

    <el-col :span="8">
      <el-form-item label="User ID">
        <el-input v-model="ruleForm.userId" placeholder="User ID"></el-input>
      </el-form-item>
    </el-col>

    <el-col :span="8">
      <el-form-item label="Name">
        <el-input v-model="ruleForm.userName" placeholder="Name"></el-input>
      </el-form-item>
    </el-col>

    <el-col :span="8">
      <el-form-item label="Mobile Number" :span="8">
        <el-input class="inputnumber" type="number" v-model.number="ruleForm.mobile" placeholder="Mobile Number"></el-input>
      </el-form-item>
    </el-col>

    <el-col :span="8">
      <el-form-item label="Coin">
        <el-select v-model="ruleForm.coinId" placeholder="Coin">
          <el-option label="All" value=""></el-option>
          <el-option :label="item.name" :value="item.id" v-for="item in coinAll" :key="item.id"></el-option>
        </el-select>
      </el-form-item>
    </el-col>
    <!-- 0-成功；1-失败 -->
    <el-col :span="8">
      <el-form-item label="Status">
        <el-select v-model="ruleForm.status" placeholder="Status">
          <el-option label="All" value=""></el-option>
          <el-option label="Success" value="0"></el-option>
          <el-option label="Failure" value="1"></el-option>
        </el-select>
      </el-form-item>
    </el-col>

    <el-col :span="8">
      <el-form-item label="Amount" class="flex">
        <el-col :span="12">
          <el-input class="inputnumber" type="number" v-model.number="ruleForm.startAmount" placeholder=""></el-input>
        </el-col>
        <el-col class="line" :span="2">-</el-col>
        <el-col :span="10">
          <el-input class="inputnumber" type="number" v-model.number="ruleForm.endAmount" placeholder=""></el-input>
        </el-col>
      </el-form-item>
    </el-col>

    <el-col :span="8">
      <el-form-item label="Date" class="flex">
        <el-date-picker class="widthauto" v-model="ruleForm.dateRange" :editable="false" value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange" start-placeholder="Start Date" end-placeholder="End Date">
        </el-date-picker>
      </el-form-item>
    </el-col>

    <el-col :span="8">
      <el-form-item label=" ">
        <el-button @click="submitForm('financeRechargeForm')">Search</el-button>
        <el-button type="primary" @click="exportExcel('financeRechargeForm','/finance/coinRecharges/exportCoinRecharge')" :disabled="listData.length == 0">Export (exportCoinRecharge)</el-button>
      </el-form-item>
    </el-col>

  </el-form>

  <div class="table">
    <el-table :data="listData" style="width: 100%" v-loading="listLoading">
      <el-table-column prop="id" label="ID" width="180">
      </el-table-column>

      <el-table-column prop="userId" label="User ID" width="180">
      </el-table-column>

      <el-table-column prop="userName" label="User Name" width="100">
      </el-table-column>

      <el-table-column prop="coinName" label="Coin Name" width="100">
      </el-table-column>

      <el-table-column prop="mum" label="Recharge Amount" width="100">
      </el-table-column>

      <el-table-column prop="address" label="Receiving Address">
      </el-table-column>

      <el-table-column prop="txid" label="Transaction ID" width="250">
      </el-table-column>

      <el-table-column prop="created" label="Recharge Time" >
      </el-table-column>

      <el-table-column prop="status" label="Status" >
        <template slot-scope="scope">
          <el-tag :type="scope.row.status| elTagFilter">
            {{scope.row.status|coinRechargeTypeListFilter}}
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
import { financeApi } from "@/api/financeApi";
export default {
  mixins: [commonMixin],
  data() {
    return {
      dialogFormVisible: false,
      remark: '',
      name: 'Digital Currency Withdrawal Review',
      coinAll: '',
      postData: {},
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
  computed: {
    ...mapGetters(['getCoinAll'])
  },
  mounted() {
    this.coinAll = this.getCoinAll;
  },
  methods: {
    // Request data list
    listCallback() {
      return financeApi.getCoinRecharge(this.ruleForm, this.listQuery.current, this.listQuery.size)
    },
  }
}
</script>

<style scoped>

</style>