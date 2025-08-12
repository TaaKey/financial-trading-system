<template>
  <el-dialog
    :title="dialogTitle"
    :visible.sync="dialogVisible"
    width="40%"
    @close="closeDialog"
  >
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" class="conin-config-add"
             label-width="100px">
      <el-form-item label="Resource Name" prop="name">
        <el-input v-model="ruleForm.name" class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Resource Type" prop="type">
        <el-select v-model="ruleForm.type" class="form-input" placeholder="Please select">
          <el-option label="Large Banner" value="WEB_BANNER"></el-option>
          <el-option label="Small Banner" value="LINK_BANNER"></el-option>
        </el-select>
      </el-form-item>

      <!--<el-form-item label="Config Value" prop="template">-->
      <!--<el-input v-model="ruleForm.value" class="form-input"></el-input>-->
      <!--</el-form-item>-->

      <!-- <el-form-item label="Image" prop="value">
        <el-upload
          ref="elUpload"
          class="upload-demo"
          action="admin/image/AliYunImgUpload"
          name="file"
          :on-success="handleUploadSuccess"
          :multiple="false"
          :headers="uploadHeader"
        >
          <el-button size="small" type="primary">Click to Upload</el-button>
        </el-upload>
        <img v-if="ruleForm.value"
               :src="ruleForm.value"
               class="avatar">
          <i v-else class="el-icon-plus avatar-uploader-icon"></i>
      </el-form-item> -->
      <el-form-item label="Image">
        <el-upload
          class="avatar-uploader"
           ref="elUpload"
           action="admin/image/AliYunImgUpload"
          :show-file-list="false"
          :headers="uploadHeaders"
          :on-success="handleUploadSuccess"
         >
          <img v-if="ruleForm.value"
               :src="ruleForm.value"
               class="avatar">
          <i v-else class="el-icon-plus avatar-uploader-icon"></i>
        </el-upload>
      </el-form-item>

      <el-form-item label="Link" prop="url">
        <el-input placeholder="Please enter link" v-model="ruleForm.url" class="form-input">
          <template slot="prepend">{{PROTOCOL}}</template>
        </el-input>
      </el-form-item>

      <el-form-item label="Sort" prop="sort">
        <el-input-number v-model="ruleForm.sort" class="form-input" type="number"></el-input-number>
      </el-form-item>
      <el-form-item label="Status">
        <el-switch
          v-model="statusFlag"
          active-text="Enable"
          inactive-text="Disable">
        </el-switch>
      </el-form-item>
    </el-form>
    <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="submitForm('ruleForm')">Confirm</el-button>
      </span>
  </el-dialog>
</template>

<script>
  import dialogMixin from '@/components/mixin/dialog-mixin'
  import { resourceConfigApi } from '@/api/resourceConfigApi'
  import {uploadApi} from "@/api/uploadApi";

  export default {
    mixins: [dialogMixin],
    data() {
      return {
        PROTOCOL: process.env.PROTOCOL,
        // dialogData:'',
        dialogTitle: 'Create Resource Config',
        ruleForm: {
          name: '',
          type: '',
          value: '',
          url: '',
          sort: ''
        },
        statusFlag: '',
        rules: {
          name: [
            { required: true, message: 'Please enter name', trigger: 'blur' }
          ],
          value: [{ required: true, message: 'Please upload resource image', trigger: 'blur' }],
          type: [{ required: true, message: 'Please select resource type', trigger: 'blur' }]
        },
        // Upload related
        fileList: [],
        uploadHeaders: {
          Authorization: sessionStorage.token
        }
      }
    },
    watch: {
      dialogType(val) {
        if (val === 1) {
          this.statusFlag = 0
          this.dialogTitle = 'Create Resource Config'
        } else {
          this.dialogTitle = 'Edit Resource Config'
        }
      }
    },
    methods: {
      getRequestData() {
        const {url = ''} = this.ruleForm;
        return {
          ...this.ruleForm,
          url: url ? `${this.PROTOCOL}${url}` : '',
        }
      },
      createCallback() {
        return resourceConfigApi.createWebConfig(this.getRequestData())
      },
      updateCallback() {
        return resourceConfigApi.updateWebConfig(this.getRequestData())
      },
      editCallback(row){
        this.statusFlag = row.status === 1
      }
    }
  }
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
  .form-input {
    width: 350px;
  }
</style>