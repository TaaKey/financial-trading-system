<template>
  <div>
    <el-table
      ref="multipleTable"
      :data="listData"
      tooltip-effect="dark"
      style="width: 100%"
      v-loading="listLoading">

      <el-table-column
        prop="id"
        label="ID"
        width="180">
      </el-table-column>

      <el-table-column
        prop="remark"
        label="Bank Card Name"
        width="200">
      </el-table-column>

      <el-table-column
        prop="bank"
        label="Bank"
        width="150">
      </el-table-column>

      <el-table-column
        prop="realName"
        label="Account Holder"
        width="100">
      </el-table-column>

      <el-table-column
        prop="bankCard"
        label="Account Number"
        width="250">
      </el-table-column>

      <el-table-column
        prop="status"
        label="Status"
        width="100">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status|elTagFilter">
            {{scope.row.status | statusFilter}}
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column
        prop="created"
        label="Created Time"
        width="180">
      </el-table-column>

      <el-table-column
        label="Actions"
        width="200"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="primary"
            @click="editBank(scope.$index, scope.row)" icon="el-icon-edit">Edit
          </el-button>

          <el-button
            size="mini"
            v-show="scope.row.status===0"
            @click="handleChangeStatus(scope.$index, scope.row)" icon="el-icon-edit">Enable
          </el-button>

          <el-button
            size="mini"
            type="danger"
            v-show="scope.row.status===1"
            @click="handleChangeStatus(scope.$index, scope.row)" icon="el-icon-edit">Disable
          </el-button>
        </template>
      </el-table-column>
    </el-table>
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
    <user-bank-dialog :userId="userId"
                      ref="userBankDialog"
                      @refreshList="_getList"></user-bank-dialog>
  </div>
</template>

<script>
  import {userApi} from '@/api/userApi'
  import commonMixin from '@/components/mixin/common-mixin'
  import userBankDialog from './user-bank-dialog'

  export default {
    mixins: [commonMixin],
    components: {userBankDialog},
    props: [
      'userId',
    ],
    methods: {
      listCallback() {
        const userId = this.userId;
        return userApi.getBankList(
          userId,
          this.listQuery.current,
          this.listQuery.size
        );
      },
      editBank(index, row) {
        this.$refs.userBankDialog.showDialog(2, {...row});
      },
      async changeStatusCallback(id, status) {
        return await userApi.updateBankStatus(id,status);
      },
    }
  }
</script>
