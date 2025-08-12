<template>
  <div class="common-main">
    <el-form
      ref="entrustManagerForm"
      :inline="true"
      :model="ruleForm"
      class="search-container"
      :label-position="'right'"
      label-width="80px">

      <el-form-item label="Market">
        <el-select v-model="ruleForm.marketId" placeholder="Market" class="form-input" clearable>
          <el-option label="All" value=""></el-option>
          <el-option :label="item.name" :value="item.id" v-for="item in marketAll"
                     :key="item.id"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Trade Type">
        <el-select v-model="ruleForm.type" placeholder="Trade Type" class="form-input" clearable>
          <el-option label="All" value=""></el-option>
          <el-option label="Buy" value="1"></el-option>
          <el-option label="Sell" value="2"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Trade Status">
        <el-select v-model="ruleForm.status" placeholder="Trade Status" class="form-input" clearable>
          <el-option label="All" value=""></el-option>
          <el-option label="Pending" value="0"></el-option>
          <el-option label="Completed" value="1"></el-option>
          <el-option label="Cancelled" value="2"></el-option>
          <el-option label="Abnormal" value="4"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Order ID">
        <el-input v-model="ruleForm.id" placeholder="Order ID" class="form-input" clearable></el-input>
      </el-form-item>

      <el-form-item label="User ID" :span="8">
        <el-input v-model="ruleForm.userId" placeholder="User ID" class="form-input"
                  clearable></el-input>
      </el-form-item>

      <el-form-item label="Username" :span="8">
        <el-input v-model="ruleForm.userName" placeholder="Username" class="form-input"
                  clearable></el-input>
      </el-form-item>

      <el-form-item label="Phone" :span="8">
        <el-input class="form-input" clearable type="number" v-model.number="ruleForm.mobile"
                  placeholder="Phone"></el-input>
      </el-form-item>

      <el-form-item label="Time" :span="16">
        <el-date-picker  clearable v-model="ruleForm.dateRange" :editable="false"
                        value-format="yyyy-MM-dd" format="yyyy-MM-dd" type="datetimerange"
                        start-placeholder="Start Date" end-placeholder="End Date">
        </el-date-picker>
      </el-form-item>

      <el-form-item label=" ">
        <el-button icon="el-icon-search" @click="submitForm('entrustManagerForm')">Search</el-button>
        <el-button type="primary" icon="el-icon-edit"
                   @click="exportExcel('entrustManagerForm','/entrustOrder/exportList','Spot Trade Entrust')"
                   :disabled="listData.length == 0">Export
        </el-button>
      </el-form-item>

    </el-form>

    <div class="table">
      <el-table :data="listData" v-loading="listLoading">
        <el-table-column prop="id" label="Order ID" width="170">
        </el-table-column>

        <el-table-column prop="userId" label="User ID" width="180">
        </el-table-column>

        <el-table-column prop="userName" label="Username">
        </el-table-column>

        <el-table-column prop="marketName" label="Market" width="120">
        </el-table-column>

        <el-table-column prop="price" label="Entrust Price" width="120">
        </el-table-column>

        <el-table-column prop="volume" label="Entrust Quantity">
        </el-table-column>

        <el-table-column prop="predictTurnoverAmount" label="Estimated Turnover Amount" width="150">
        </el-table-column>

        <el-table-column prop="deal" label="Dealt Quantity">
        </el-table-column>

        <el-table-column prop="fee" label="Fee" width="120">
        </el-table-column>

        <el-table-column prop="freeze" label="Frozen Amount" width="120">
        </el-table-column>

        <el-table-column prop="type" label="Trade Type">
          <template slot-scope="scope">
            {{scope.row.type | entrustManagerListTradtypeFilter}}
          </template>
        </el-table-column>

        <el-table-column prop="status" label="Status">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
              {{scope.row.status | entrustManagerListStatusFilter}}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column prop="created" label="Entrust Time" width="180">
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
        marketAll: '',
        ruleForm: {
          marketId: '',
          type: '',
          userId: '',
          id: '',
          userName: '',
          dateRange: '',
          status: '',
          mobile: '',
        },

        rules: {
          title: [
            // {required: true, message: '请输入标题', trigger: 'blur'},
          ],
        },


        resourceData: [{
          name: "网站标题",
          type: "合作机构",
          code: "webtitle",
          value: "hashtoken",
          createTime: "2018-06-12",
          status: "启用",
        }],
      }
    },
    computed: {
      ...mapGetters(['getMarketAll'])
    },
    mounted() {
      this.marketAll = this.getMarketAll
    },
    methods: {
      // 请求数据列表
      listCallback() {
        return assetsApi.getEntrustManagerList(this.ruleForm, this.listQuery.current, this.listQuery.size)
      },

    }
  }
</script>

<style scoped>

</style>
