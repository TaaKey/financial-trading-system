<template>
  <div class="common-main">
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px"
             class="search-container">
      <el-form-item label="User ID" prop="userId">
        <el-input v-model="ruleForm.userId" class="form-input" clearable></el-input>
      </el-form-item>

      <el-form-item label="Name" prop="realName">
        <el-input v-model="ruleForm.realName" class="form-input" clearable></el-input>
      </el-form-item>

      <el-form-item label="Phone" prop="mobile">
        <el-input v-model="ruleForm.mobile" class="form-input" clearable></el-input>
      </el-form-item>

      <el-form-item label="Level" prop="level">
        <el-input v-model="ruleForm.level" class="form-input" clearable></el-input>
      </el-form-item>

      <div class="operation-container">
        <el-button icon="el-icon-search" @click="submitForm('ruleForm')">Search</el-button>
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
        prop="id"
        label="User ID"
        width="180"
      >
      </el-table-column>
      <el-table-column
        prop="level"
        label="Level"
      >
      </el-table-column>
      <el-table-column
        prop="mobile"
        label="Phone"
        width="120"
      >
      </el-table-column>
      <el-table-column
        prop="email"
        label="Email"
        width="120"
      >
      </el-table-column>
      <el-table-column
        prop="realName"
        label="Name"
      >
      </el-table-column>
      <el-table-column
        prop="idCard"
        label="ID Card"
        width="180"
      >
      </el-table-column>

      <el-table-column
        prop="reviewsStatus"
        label="Review Status"
        width="100"
      >
        <template slot-scope="scope">
          <el-tag :type="scope.row.reviewsStatus|elTagFilter">
            {{scope.row.reviewsStatus | reviewsStatusFilter}}
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column
        prop="agentNote"
        label="Review Note"
        width="100"
      >
      </el-table-column>

      <el-table-column
        prop="created"
        label="Registration Time"
        width="200"
      >
      </el-table-column>

      <el-table-column
        label="Operation"
        width="200"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="primary"
            @click="handleEdit(scope.$index, scope.row)"
            v-if="scope.row.reviewsStatus==0"
            icon="el-icon-edit">Review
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

    <agentCheckDialog ref="agentCheckDialog" @refreshList="_getList"></agentCheckDialog>
  </div>
</template>

<script>
  import agentCheckDialog from './component/agentcheck-dialog';
  import {agentVerifyApi} from "@/api/agentVerifyApi";
  import commonMixin from '@/components/mixin/common-mixin';

  export default {
    components: {agentCheckDialog},
    mixins: [commonMixin],
    data() {
      return {
        rules: {},
        ruleForm: {}
      };
    },

    methods: {
      async listCallback() {
        return await agentVerifyApi.getAgentSellerList(this.ruleForm,
          this.listQuery.current, this.listQuery.size);
      },
      async handleEdit(index, row) {
        let {reviewsStatus} = row;
        if (reviewsStatus == 1 || reviewsStatus == 2) {
          reviewsStatus += '';
        }
        else {
          reviewsStatus = '';
        }
        await this.$refs.agentCheckDialog.showDialog(2, {
          ...row,
          reviewsStatus,
        });
      }
    }
  };
</script>
