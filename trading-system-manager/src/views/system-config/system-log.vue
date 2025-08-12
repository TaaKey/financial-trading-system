<template>
  <div class="common-main">
    <el-table
      ref="multipleTable"
      :data="listData"
      tooltip-effect="dark"
      style="width: 100%"
      @selection-change="handleSelectionChange"
      v-loading="listLoading"
    >
      <el-table-column
        prop="group"
        label="Log Type"
      >
      </el-table-column>

      <el-table-column
        prop="created"
        label="Time"
      >
      </el-table-column>
      <el-table-column
        prop="userId"
        label="Operator ID"
      >
      </el-table-column>
      <el-table-column
        prop="ip"
        label="IP Address"
      >
      </el-table-column>
      <el-table-column
        prop="remark"
        label="Details"
      >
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
  </div>
</template>

<script>
  import commonMixin from '@/components/mixin/common-mixin'
  import { sysConfigApi } from '@/api/sysConfigApi'

  export default {
    mixins: [commonMixin],
    data() {
      return {
        rules: {},
        ruleForm: {
          userName: '',
          dateRange: ''
        }
      }
    },
    methods: {
      listCallback() {
        return sysConfigApi.getSysUserLog(this.ruleForm,
          this.listQuery.current, this.listQuery.size)
      },
      getInitForm(data) {
        const { role_strings = '' } = data
        return {
          ...data,
          role_strings_array: role_strings.split(',').filter(item => !!item)
        }
      },
      handleCreate() {
        this.$refs.employeeDialog.showDialog(1, this.getInitForm({}))
      },
      handleEdit(index, row) {
        this.$refs.employeeDialog.showDialog(2, this.getInitForm({ ...row }))
      }
    }
  }
</script>

<style scoped>

</style>

