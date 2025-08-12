<template>
  <el-dialog
    :title="dialogTitle"
    :visible.sync="dialogVisible"
    width="80%"
    @close="closeDialog"
  >
    <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">Back</el-button>
    </span>
    <el-table 
      ref="multipleTable"
      :data="listData"
      tooltip-effect="dark"
      style="width: 100%"
      highlight-current-row
      @selection-change="handleSelectionChange"
      v-loading="listLoading"
    >
      <el-table-column
        prop="userId"
        label="User ID"
      >
      </el-table-column>

      <el-table-column 
       prop="btcAmount"
       label="BTC Holdings"
      >
      </el-table-column>
      
      <el-table-column 
       prop="usdtAmount"
       label="CNY Holdings"
      >
      </el-table-column>

      <el-table-column 
       prop="ethAmount"
       label="ETH Holdings"
      >
      </el-table-column>

      <el-table-column 
       prop="ltcAmount"
       label="LTC Holdings"
      >
      </el-table-column>
    </el-table>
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
  </el-dialog>
</template>

<script>
  import Tinymce from '@/components/Tinymce'
  import {countApi} from "@/api/countApi";
  import commonMixin from '@/components/mixin/common-mixin'
  import dialogMixin from '@/components/mixin/dialog-mixin'

  export default {
    components: {Tinymce},
    mixins: [dialogMixin,commonMixin],
    data() {
      return {
        dialogTitle: 'User BTC Holdings',
        rules: {}
      }
    },
    methods: {
      listCallback(){
      let url = '/trade/count/top/balance';
      return countApi.getCountList(this.ruleForm,this.listQuery.current, this.listQuery.size,url);
    },
    }
  }
</script>

<style scoped>

</style>