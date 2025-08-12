<template>
  <div class="assets common-main">
    <el-form ref="assetsFlowForm" :inline="true" :model="ruleForm" :rules="rules" class="search-container"
             :label-position="'right'" label-width="80px">

        <el-form-item label="Account ID">
          <el-input v-model="ruleForm.accountId" placeholder="Account ID" clearable></el-input>
        </el-form-item>

        <el-form-item label="User ID">
          <el-input v-model="ruleForm.userId" placeholder="User ID" clearable></el-input>
        </el-form-item>

        <el-form-item label="Username">
          <el-input v-model="ruleForm.userName" placeholder="Username" clearable></el-input>
        </el-form-item>

        <el-form-item label="Mobile" :span="8">
          <el-input class="inputnumber" type="number" v-model.number="ruleForm.mobile"
                    placeholder="Mobile" clearable></el-input>
        </el-form-item>

        <el-form-item label="Coin">
          <el-select v-model="ruleForm.coinId" placeholder="Coin" clearable>
            <el-option label="All" value=""></el-option>
            <el-option :label="item.name" :value="item.id" v-for="item in coinAll"
                       :key="item.id"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Amount">
          <el-col :span="12">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.amountStart"
                      placeholder="Min Amount" clearable></el-input>
          </el-col>
          <el-col class="line" :span="2">-</el-col>
          <el-col :span="10">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.amountEnd"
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
          <el-button icon="el-icon-search" @click="submitForm('assetsFlowForm')">Search</el-button>
          <el-button icon="el-icon-download" type="primary"
                     @click="exportExcel('assetsFlowForm','/finance/accountDetails/export','Fund Flow')"
                     :disabled="listData.length == 0">Export
          </el-button>
        </el-form-item>

    </el-form>

    <div class="table">
      <el-table :data="listData" style="width: 100%" v-loading="listLoading">

        <el-table-column prop="id" label="ID" width="180">
        </el-table-column>

        <el-table-column prop="accountId" label="Account ID" width="180">
        </el-table-column>

        <el-table-column prop="refAccountId" label="Related Account ID" width="180">
        </el-table-column>

        <el-table-column prop="username" label="Username">
        </el-table-column>

        <el-table-column prop="coinName" label="Coin Name">
          <template slot-scope="scope">
           {{  coinFilter(scope.row.coinId)}}
          </template>
        </el-table-column>

        <el-table-column prop="amount" label="Amount">
        </el-table-column>

        <el-table-column prop="direction" label="Payment Type" width="120">
          <template slot-scope="scope">
            {{scope.row.direction | accountFlowDirectionFilter}}
          </template>
        </el-table-column>

        <el-table-column prop="businessType" label="Business Type" width="120">
           <template slot-scope="scope">
            {{scope.row.businessType | businessTypeFilter}}
          </template>
        </el-table-column>

        <el-table-column prop="orderId" label="Related Order ID" width="180">
        </el-table-column>

        <el-table-column prop="created" label="Transaction Time" width="180">
        </el-table-column>

        <el-table-column prop="remark" label="Remark">
        </el-table-column>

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
  import {assetsApi} from '@/api/assetsApi'

  export default {
    mixins: [commonMixin],
    data() {
      return {
        coinAll: '',
        ruleForm: {
          userId: '',
          userName: '',
          mobile: '',
          coinId: '',
          startTime: '',
          endTime: '',
          amountStart: '',
          amountEnd: '',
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
      this.coinAll = this.getCoinAll;
    },
    methods: {
      // 请求数据列表
      listCallback() {
        return assetsApi.getAccountAssetsFlowList(this.ruleForm, this.listQuery.current, this.listQuery.size)
      },
      coinFilter(coinId) {
           for (let index = 0; index < this.coinAll.length; index++) {
                const element = this.coinAll[index];
                if(element.id==coinId){
                  return element.name ;
                }
           }
        } 

    }
  }
</script>

<style scoped>

</style>