<template>
  <div class="common-main">
    <el-form :model="ruleForm" ref="ruleForm" label-width="100px" class="search-container">
      <el-form-item label="Name">
        <el-input v-model="ruleForm.name" placeholder="" clearable></el-input>
      </el-form-item>
      <el-form-item label="Status">
        <el-select v-model="ruleForm.status" placeholder="Please select" clearable>
          <el-option label="Disabled" value="0"></el-option>
          <el-option label="Enabled" value="1"></el-option>
        </el-select>
      </el-form-item>
      <div class="operation-container">
        <el-button icon="el-icon-search" @click="submitForm('ruleForm')">Search</el-button>
        <el-button type="primary" icon="el-icon-edit" @click="created('ruleForm')">Create</el-button>
        <!--<el-button type="danger" icon="el-icon-delete" @click="handleDelete">Delete</el-button>-->
      </div>
    </el-form>

    <el-table :data="listData" v-loading="listLoading" @selection-change="handleSelectionChange">
      <el-table-column prop="id" label="ID">
      </el-table-column>

      <el-table-column prop="name" label="Name">
      </el-table-column>

      <el-table-column prop="code" label="Code">
      </el-table-column>

      <el-table-column prop="coinName" label="Settlement Coin">
      </el-table-column>

      <el-table-column prop="baseCoin" label="Asset Statistics Flag">
        <template slot-scope="scope">
          {{scope.row.baseCoin == 0 ? 'No' : 'Yes'}}
        </template>
      </el-table-column>

      <el-table-column prop="status" label="Status">
        <template slot-scope="scope">
          <el-tag :type="scope.row.status| elTagFilter">
            {{scope.row.status | statusFilter}}
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column width="200" label="Action">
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

    <el-pagination class="pagination-container" background layout="total,prev, pager, next"
                   :current-page.sync="listQuery.current" :page-size="listQuery.size"
                   :total="listQuery.total" @current-change="handlePageChange">
    </el-pagination>

    <tradeAreaDialog ref="tradeAreaDialog" @refreshList="_getList"></tradeAreaDialog>
  </div>
</template>

<script>
  import tradeAreaDialog from './component/trade-area-dialog';
  import commonMixin from '@/components/mixin/common-mixin'
  import {tradeAreaApi} from '@/api/tradeAreaApi'

  export default {
    mixins: [commonMixin],
    components: {tradeAreaDialog},
    data() {
      return {
        ruleForm: {
          name: '',
          code: '',
          status: ''
        },
      }
    },
    methods: {
      // Request data list
      listCallback() {
        return tradeAreaApi.getTradeAreaList(this.ruleForm, this.listQuery.current, this.listQuery.size)
      },
      // Create
      created() {
        this.$refs.tradeAreaDialog.showDialog(1);
      },
      // Edit
      handleEdit(index, row) {
        this.$refs.tradeAreaDialog.showDialog(2, Object.assign({}, row));
      },
      // Batch delete
      deleteCallback(ids) {
        return tradeAreaApi.deleteTradeArea(ids)
      },
      // Enable/Disable
      async changeStatusCallback(id, status) {
        return await tradeAreaApi.setTradeAreaStats({id, status});
      },
    }
  }
</script>