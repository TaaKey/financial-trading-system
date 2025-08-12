<template>
  <div class="common-main">
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="search-container">
      <el-form-item label="Create Time" prop="createTime">
        <el-date-picker
          v-model="ruleForm.dateRange"
          type="daterange"
          align="right"
          unlink-panels
          range-separator="-"
          start-placeholder="Start Date"
          end-placeholder="End Date"
          :picker-options="datePickerOptions"
          value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="Status" prop="status">
        <el-select v-model="ruleForm.status" class="form-input" placeholder="Please select" clearable>
          <el-option label="Pending" :value="1"></el-option>
          <el-option label="Processed" :value="2"></el-option>
        </el-select>
      </el-form-item>
      <div class="operation-container">
        <el-button  icon="el-icon-search" @click="submitForm('ruleForm')">Search</el-button>
      </div>
    </el-form>

    <el-table
      ref="multipleTable"
      :data="listData"
      tooltip-effect="dark"
      v-loading="listLoading"
    >
      <el-table-column
        prop="username"
        label="Username"
      >
      </el-table-column>
      <el-table-column
        prop="realName"
        label="Real Name"
      >
      </el-table-column>
      <el-table-column
        prop="question"
        label="Question"
      >
      </el-table-column>
      <el-table-column
        prop="created"
        label="Create Time"
        width="160"
      >
      </el-table-column>
      <el-table-column
        prop="created"
        label="Reply Time"
        width="160"
      >
      </el-table-column>
      <el-table-column
        prop="status"
        label="Status"
        width="100"
      >
        <template slot-scope="scope">
          <el-tag :type="scope.row.status| elTagFilter2">
            {{scope.row.status|serviceStatusFilter}}
          </el-tag>
        </template>
      </el-table-column>
      <!--<el-table-column-->
      <!--prop="service"-->
      <!--label="Service Staff"-->
      <!--&gt;-->
      <!--</el-table-column>-->
      <el-table-column
        label="Actions"
        width="200"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="primary"
            @click="handleEdit(scope.$index, scope.row)" icon="el-icon-edit">Reply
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
    <reply-dialog ref="replyDialog" @refreshList="_getList"></reply-dialog>
  </div>
</template>

<script>
  import commonMixin from '@/components/mixin/common-mixin'
  import replyDialog from './component/reply-dialog'
  import {serviceApi} from "../../api/serviceApi";

  export default {
    components:{replyDialog},
    mixins: [commonMixin],
    data() {
      return {
        ruleForm: {
          status:''
        },
        rules: {},
      }
    },
    methods: {
      listCallback() {
        return serviceApi.getWorkIssueList(this.ruleForm,
          this.listQuery.current, this.listQuery.size)
      },
      handleEdit(index,row){
        this.$refs.replyDialog.showDialog(2,row)
      }
    }
  }
</script>
