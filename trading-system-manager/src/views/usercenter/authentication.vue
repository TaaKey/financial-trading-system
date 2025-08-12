<template>
  <div class="common-main">
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px"
             class="search-container">
      <el-form-item label="User ID" prop="userId">
        <el-input v-model="ruleForm.userId" class="form-input" clearable></el-input>
      </el-form-item>

      <el-form-item label="Username" prop="userName">
        <el-input v-model="ruleForm.userName" class="form-input" clearable></el-input>
      </el-form-item>

      <el-form-item label="Real Name" prop="realName">
        <el-input v-model="ruleForm.realName" class="form-input" clearable></el-input>
      </el-form-item>

      <el-form-item label="Mobile" prop="mobile">
        <el-input v-model="ruleForm.mobile" class="form-input" clearable></el-input>
      </el-form-item>

      <el-form-item label="Audit Status" prop="reviewsStatus">
        <el-select v-model="ruleForm.reviewsStatus" class="form-input" placeholder="Please select" clearable>
          <el-option label="Pending" value="0"></el-option>
          <el-option label="Approved" value="1"></el-option>
          <el-option label="Rejected" value="2"></el-option>
        </el-select>
      </el-form-item>
      <!-- <el-form-item label="time" prop="created">
        <el-date-picker
          v-model="ruleForm.dateRange"
          type="daterange"
          align="right"
          unlink-panels
          range-separator="-"
          start-placeholder="start date"
          end-placeholder="end date"
          :picker-options="datePickerOptions"
          value-format="yyyy-MM-dd">
        </el-date-picker>
      </el-form-item> -->
      <div class="operation-container">
        <el-button icon="el-icon-search" @click="submitForm('ruleForm')">Search</el-button>
      </div>
    </el-form>

    <el-table
      :data="listData"
      style="width: 100%"
      v-loading="listLoading"
    >
      <el-table-column
        prop="id"
        label="User ID"
        width="180"
      >
      </el-table-column>
      <el-table-column
        prop="username"
        label="Username"
        width="120"
      >
      </el-table-column>
      <el-table-column
        prop="mobile"
        label="Mobile"
        width="150">
      </el-table-column>
      <el-table-column
        prop="email"
        label="Email"
        width="150">
      </el-table-column>
      <el-table-column
        prop="realName"
        label="Real Name">
      </el-table-column>
      <el-table-column
        prop="idCard"
        label="ID Number"
        width="200">
      </el-table-column>
      <el-table-column
        prop="created"
        label="Time"
        width="200">
      </el-table-column>
      <el-table-column
        prop="authStatus"
        label="Authentication Status"
        width="120">
        <template slot-scope="scope">
          <el-tag :type="scope.row.reviewsStatus|elTagFilter">
            {{scope.row.reviewsStatus | authStatusFilter}}
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column
        prop="reviewsStatus"
        label="Audit Status"
        width="150">
        <template slot-scope="scope">
          <el-tag :type="scope.row.reviewsStatus|elTagFilter">
            {{scope.row.reviewsStatus | reviewsStatusFilter}}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column
        label="Operations">
        <template slot-scope="scope">
          <el-button type="primary" size="small" icon="el-icon-edit"
                     v-if="scope.row.reviewsStatus==0"
                     @click="handleVerify(scope.row.id)">Audit
          </el-button>
          <el-button type="primary" size="small" icon="el-icon-search"
                     v-if="scope.row.reviewsStatus!=0"
                     @click="handleVerify(scope.row.id)">View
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
  </div>
</template>

<script>
  import commonMixin from '@/components/mixin/common-mixin'
  import {userApi} from "../../api/userApi";

  export default {
    mixins: [commonMixin],
    data() {
      return {
        ruleForm: {
          realName: '',
          userId: '',
          userName: '',
          mobile: '',
          reviewsStatus:'0',
          dateRange:''
        },
        rules: {},
      }
    },
    methods: {
      listCallback() {
        return userApi.getUserAuthList(this.ruleForm,
          this.listQuery.current, this.listQuery.size)
      },
      handleVerify(id) {
        this.$router.push({path: `authentication-detail/${id}`})
      },
    }
  }
</script>
