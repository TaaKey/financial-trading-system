<template>
  <div class="assets common-main">
    <el-form ref="accountAssetsForm" :inline="true" :model="ruleForm" :rules="rules"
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

        <el-form-item label="Status">
          <el-select v-model="ruleForm.status" placeholder="Status" clearable>
            <el-option label="All" value=""></el-option>
            <el-option label="Normal" value="1"></el-option>
            <el-option label="Frozen" value="2"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="Account Balance">
          <el-col :span="12">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.startAmount"
                      clearable placeholder=""></el-input>
          </el-col>
          <el-col class="line" :span="2">-</el-col>
          <el-col :span="10">
            <el-input class="inputnumber" type="number" v-model.number="ruleForm.endAmount"
                      clearable placeholder=""></el-input>
          </el-col>
        </el-form-item>

        <el-form-item label=" ">
          <el-button icon="el-icon-search" @click="submitForm('accountAssetsForm')">Search</el-button>
          <el-button icon="el-icon-download" type="primary"
                     @click="exportExcel('accountAssetsForm','/account/exportList','Account Assets')"
                     :disabled="listData.length == 0">Export
          </el-button>
        </el-form-item>
    </el-form>

    <div class="table">
      <el-table :data="listData" style="width: 100%" v-loading="listLoading">
        <el-table-column prop="id" label="ID" width="180">
        </el-table-column>

        <el-table-column prop="userId" label="User ID" width="180">
        </el-table-column>

        <el-table-column prop="userName" label="Username" width="120">
        </el-table-column>

        <el-table-column prop="realName" label="Real Name" width="120">
        </el-table-column>

        <el-table-column prop="coinName" label="Coin Name">
        </el-table-column>

        <el-table-column prop="mobile" label="Mobile" width="150">
        </el-table-column>

        <el-table-column prop="balanceAmount" label="Account Balance">
        </el-table-column>

        <el-table-column prop="freezeAmount" label="Frozen Balance">
        </el-table-column>

        <el-table-column prop="recAddr" label="Wallet Address">
        </el-table-column>

        <el-table-column prop="rechargeAmount" label="Total Recharge">
        </el-table-column>

        <el-table-column prop="withdrawalsAmount" label="Total Withdrawal">
        </el-table-column>

        <el-table-column prop="statusStr" label="Status">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status| elTagFilter">
              {{scope.row.status | accountAssetsListStatus}}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column label="Operations" width="250">
          <template slot-scope="scope">

            <el-button
              @click="recharge(scope.row)"
              type="primary"
              size="small">Recharge
            </el-button>

            <el-button
              v-if="scope.row.status == 1"
              @click="handleFreeze(scope.row)"
              size="small"
              type="danger">Freeze
            </el-button>

            <el-button
              v-if="scope.row.status == 2"
              @click="handleUnfreeze(scope.row)"
              size="small">Unfreeze
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-pagination class="pagination-container" background layout="total,prev, pager, next"
                   :current-page.sync="listQuery.current" :page-size="listQuery.size"
                   :total="listQuery.total" @current-change="handlePageChange">
    </el-pagination>

    <account-recharge ref="recharge" @refreshList="_getList"></account-recharge>
  </div>
</template>

<script>
  import commonMixin from '@/components/mixin/common-mixin'
  import accountRecharge from './account-recharge';
  import {assetsApi} from '@/api/assetsApi'
  import {mapGetters} from 'vuex'

  export default {
    components: {accountRecharge},
    mixins: [commonMixin],
    name: 'sccount-assets',
    data() {
      return {
        dialogVisible: false,
        coinAll: '',
        ruleForm: {
          coinId: '',
          userId: '',
          userName: '',
          mobile: '',
          coinId: '',
          status: '',
          startAmount: '',
          endAmount: '',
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
    created() {
      this.coinAll = this.getCoinAll;
    },
    methods: {
      // 请求数据列表
      listCallback() {
        return assetsApi.getAccountAssetsList(this.ruleForm, this.listQuery.current, this.listQuery.size)
      },
      // 冻结
      async handleFreeze(row) {
        let res = await assetsApi.accountAssetsOpearte(row);
        if(res.errcode === 0){
          row.status = 2;
          this.$notify({
            type: 'success',
            title: 'Prompt',
            message: 'Operation successful!',
          });
          this._getList();
        }
      },
      // 解冻
      async handleUnfreeze(row) {
        let res = await assetsApi.accountAssetsOpearte(row);
        if(res.errcode === 0 ){
          row.status = 1;
          this.$notify({
            type: 'success',
            title: 'Prompt',
            message: 'Operation successful!',
          });
          this._getList();
        }

      },
      // 充值
      recharge(row) {
        const {coinId, userId} = row;
        this.$refs.recharge.showDialog(2, {coinId, userId});
      },
    }
  }
</script>

<style lang="scss" scoped>

</style>