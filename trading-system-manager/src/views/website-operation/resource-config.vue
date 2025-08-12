<template>
  <div class="common-main">
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="search-container">
      <el-form-item label="Resource Type" prop="type">
        <el-select v-model="ruleForm.type" class="form-input" placeholder="Please select" clearable>
          <el-option label="Main Banner" value="WEB_BANNER"></el-option>
          <el-option label="Small Banner" value="LINK_BANNER"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="Resource Name" prop="name">
        <el-input v-model="ruleForm.name" class="form-input" clearable></el-input>
      </el-form-item>

      <div class="operation-container">
        <el-button icon="el-icon-search" @click="submitForm('ruleForm')">Search</el-button>
        <el-button type="primary" icon="el-icon-edit" @click="handleCreate">Create</el-button>
        <el-button type="danger" icon="el-icon-delete" @click="handleDelete">Delete</el-button>
      </div>
    </el-form>

    <el-table ref="multipleTable" :data="listData" tooltip-effect="dark" style="width: 100%" @selection-change="handleSelectionChange" v-loading="listLoading">
      <el-table-column type="selection" width="55"></el-table-column>
      <el-table-column prop="name" label="Resource Name" width="200"></el-table-column>
      <el-table-column prop="type" label="Resource Type" width="150">
        <template slot-scope="scope">
          {{scope.row.type | resourceTypeFilter}}
        </template>
      </el-table-column>
      <el-table-column prop="value" label="Image">
        <template slot-scope="scope">
          <img class="logoImg" v-bind:src="scope.row.value"/>
        </template>
      </el-table-column>
      <el-table-column prop="url" label="Link"></el-table-column>
      <el-table-column prop="sort" label="Sort" width="120"></el-table-column>
      <el-table-column prop="created" label="Creation Time" width="160"></el-table-column>
      <el-table-column prop="status" label="Status" width="100">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status| elTagFilter">
            {{scope.row.status | statusFilter}}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="Action" width="200">
        <template slot-scope="scope">
          <el-button size="mini" type="primary" @click="handleEdit(scope.$index, scope.row)" icon="el-icon-edit">Edit</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination class="pagination-container" background layout="total,prev, pager, next" :current-page.sync="listQuery.current" :page-size="listQuery.size" :total="listQuery.total" @current-change="handlePageChange"></el-pagination>
    <resource-dialog ref="resourceDialog" @refreshList="_getList"></resource-dialog>
  </div>
</template>

<script>

  import resourceDialog from './component/resource-dialog'
  import {resourceConfigApi} from '@/api/resourceConfigApi'
  import commonMixin from '@/components/mixin/common-mixin'

  export default {
    components: {resourceDialog},
    mixins: [commonMixin],
    data() {
      return {
        PROTOCOL: process.env.PROTOCOL,
        ruleForm: {
          state: ''
        },
        rules: {},
      }
    },
    methods: {
      listCallback() {
        return resourceConfigApi.getWebConfigList(this.ruleForm, this.listQuery.current, this.listQuery.size)
      },
      async deleteCallback(ids) {
        return await resourceConfigApi.deleteWebConfig(ids)
      },
      handleCreate() {
        this.$refs.resourceDialog.showDialog(1);
      },
      handleEdit(index, row) {
        const {url = ''} = row;
        let res = url;
        if (url) {
          const temp = this.PROTOCOL;
          const lastindex = url.lastIndexOf(temp);
          if (lastindex > -1) {
            res = url.substring(lastindex + temp.length);
          }
        }
        this.$refs.resourceDialog.showDialog(2, {
          ...row,
          url: res,
        });
      },
    }
  }
</script>
