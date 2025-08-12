<template>
  <div class="common-main">
    <div class="operation-container">
      <el-button type="primary" icon="el-icon-edit" @click="handleCreateArticleType">Create</el-button>
      <el-button type="danger" icon="el-icon-delete" @click="handleDelete">Delete</el-button>
    </div>

    <el-table
      ref="multipleTable"
      :data="articleTypeData"
      tooltip-effect="dark"
      style="width: 100%"
      @selection-change="handleSelectionChange">
      <el-table-column
        type="selection"
        width="55">
      </el-table-column>
      <el-table-column
        prop="type"
        label="Article Type"
      >
      </el-table-column>
      <el-table-column
        prop="content"
        label="Description"
      >
      </el-table-column>
      <el-table-column
        prop="createTime"
        label="Creation Time"
      >
      </el-table-column>
      <el-table-column
        prop="state"
        label="Status"
        width="100"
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
        </template>
      </el-table-column>
    </el-table>

    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="40%"
      @close="handleClose"
      @open="handleOpen"
    >
      <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="search-container">
        <el-form-item label="Article Type" prop="type">
          <el-input v-model="ruleForm.type" class="form-input"></el-input>
        </el-form-item>
        <el-form-item label="Description" prop="desc">
          <el-input v-model="ruleForm.desc" class="form-input"></el-input>
        </el-form-item>
        <el-form-item label="Status" prop="state">
          <el-select v-model="ruleForm.state" class="form-input" placeholder="Please Select">
            <el-option label="Enabled" value="1"></el-option>
            <el-option label="Disabled" value="2"></el-option>
          </el-select>
        </el-form-item>
      </el-form>

      <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="dialogVisible = false">Confirm</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>

  export default {
    data() {
      return {
        dialogTitle:'New Article Type',

        dialogVisible:false,
        ruleForm:{
          state:''
        },
        rules:{

        },

        articleTypeData: [{
          createTime: '2025-05-03',
          type: 'Announcement',
          state:1,
          content: '1 Queen\'s Road Central, Central, Hong Kong'
        }, {
          createTime: '2025-05-02',
          type: 'News',
          state:1,
          content: '1 Queen\'s Road Central, Central, Hong Kong'
        }],
        deleteItems:[]
      }
    },
    methods: {
      handleCreateArticleType(){
        this.dialogVisible = true
      },
      handleSelectionChange(val) {
        this.deleteItems = val;
      },
      handleDelete(){
        if(this.deleteItems.length === 0){
          this.$alert('Please select the article type to delete', 'Prompt', {
            confirmButtonText: 'Confirm',
            type: 'warning',
            callback: action => {
            }
          });
        }else{
          this.$alert('Are you sure you want to delete this article type?', 'Prompt', {
            confirmButtonText: 'Confirm',
            type: 'warning',
            callback: action => {
              alert("ok")
            }
          });
        }
      },
      handleEdit(index, row){
        this.dialogTitle='Edit Article Type'
        this.dialogVisible = true
        this.ruleForm = row
      },
      handleOpen(){

      },
      handleClose(){

      }
    }
  }
</script>
