<template>
  <div class="common-main">
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="search-container">

      <el-form-item label="Title" prop="title">
        <el-input v-model="ruleForm.title" class="form-input" clearable></el-input>
      </el-form-item>
      <el-form-item label="Creation Time" prop="createTime">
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
        <el-select v-model="ruleForm.status" class="form-input" placeholder="Please Select" clearable>
          <el-option label="Enabled" value="1"></el-option>
          <el-option label="Disabled" value="0"></el-option>
        </el-select>
      </el-form-item>
      <div class="operation-container">
        <el-button icon="el-icon-search" @click="submitForm('ruleForm')">Search</el-button>
        <el-button type="primary" icon="el-icon-edit" @click="handleCreate">Create</el-button>
        <el-button type="danger" icon="el-icon-delete" @click="handleDelete">Delete</el-button>
      </div>
    </el-form>

    <el-table
      ref="multipleTable"
      :data="listData"
      tooltip-effect="dark"
      style="width: 100%"
      @selection-change="handleSelectionChange"
      v-loading="listLoading"
    >
      <el-table-column
        type="selection"
        width="55">
      </el-table-column>
      <el-table-column
        prop="title"
        label="Title"
      >
      </el-table-column>
      <el-table-column
        prop="description"
        label="Description"
        class-name="article-content-class"
      >
      </el-table-column>
      <el-table-column
        prop="author"
        label="Author"
      >
      </el-table-column>
      <el-table-column
        prop="sort"
        label="Sort"
        width="120"
      >
      </el-table-column>
      <el-table-column
        prop="status"
        label="Status"
        width="100"
      >
        <template slot-scope="scope">
          <el-tag :type="scope.row.status| elTagFilter">
            {{scope.row.status|statusFilter}}
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column
        prop="created"
        label="Creation Time"
        width="200"
      >
      </el-table-column>
      <el-table-column
        label="Actions"
        width="200"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="primary"
            @click="handleEdit(scope.$index, scope.row)" icon="el-icon-edit">Edit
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

    <article-dialog ref="articleDialog" @refreshList="_getList"></article-dialog>
  </div>
</template>

<script>
  import articleDialog from './component/article-dialog'
  import {noticeApi} from "@/api/noticeApi";
  import commonMixin from '@/components/mixin/common-mixin'

  export default {
    components: {articleDialog},
    mixins: [commonMixin],
    data() {
      return {
        rules: {
          title: [
            // {required: true, message: '请输入标题', trigger: 'blur'},
          ],
        },
        ruleForm: {
          title: '',
          dateRange: '',
          status: ''
        },
      }
    },

    methods: {
      listCallback() {
        return noticeApi.getNoticeList(this.ruleForm,
          this.listQuery.current, this.listQuery.size)
      },
      deleteCallback(ids) {
        return noticeApi.deleteNotice(ids)
      },
      handleCreate() {
        this.$refs.articleDialog.showDialog(1,{});
      },
      handleEdit(index, row) {
        this.$refs.articleDialog.showDialog(2,Object.assign({}, row));
      },
      async changeStatusCallback(id, status) {
        console.log(id+"-------"+status)
        return await noticeApi.updateStatus(id,status);
      },
    }
  }
</script>
