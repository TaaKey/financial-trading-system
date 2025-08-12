<template>
  <el-dialog
    :title="dialogTitle"
    :visible.sync="dialogVisible"
    width="40%"
  >
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="dialog-form">
      <!--<el-form-item label="Department" prop="name">-->
      <!--<el-input v-model="ruleForm.department"></el-input>-->
      <!--</el-form-item>-->
      <!---->
      <el-form-item label="ID" prop="id">
        <el-input v-model="ruleForm.id" disabled class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Username" prop="username">
        <el-input v-model="ruleForm.username" class="form-input" disabled></el-input>
      </el-form-item>

      <el-form-item label="Country Code" prop="countryCode">
        <el-input v-model="ruleForm.countryCode" class="form-input" disabled></el-input>
      </el-form-item>

      <el-form-item label="Phone Number" prop="mobile">
        <el-input v-model="ruleForm.mobile" class="form-input" disabled></el-input>
      </el-form-item>

      <el-form-item label="Email" prop="email">
        <el-input v-model="ruleForm.email" class="form-input" disabled></el-input>
      </el-form-item>

      <el-form-item label="Real Name" prop="realName">
        <el-input v-model="ruleForm.realName" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="ID Card" prop="idCard">
        <el-input v-model="ruleForm.idCard" class="form-input" disabled></el-input>
      </el-form-item>

      <el-form-item label="Real Name Auth Status">
        {{ruleForm.authStatus|authStatusFilter}}
      </el-form-item>

      <el-form-item label="User Status" prop="status">
        <el-switch v-model="statusFlag" active-text="Enable"
                   inactive-text="Disable"></el-switch>
      </el-form-item>
    </el-form>
    <span slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">Cancel</el-button>
      <el-button type="primary" @click="submitForm('ruleForm')">Confirm</el-button>
    </span>
  </el-dialog>
</template>
<script>
  import {userApi} from "@/api/userApi";
  import dialogMixin from '@/components/mixin/dialog-mixin'

  export default {
    mixins: [dialogMixin],
    data() {
      return {
        dialogTitle: 'Edit',
        rules: {
          username: [
            {required: true, message: 'Please enter username', trigger: 'blur'},
          ],
          mobile: [
            {required: true, message: 'Please enter phone number', trigger: 'blur'},
          ],
        },
        ruleForm: {

        }
      }
    },
    methods: {

      updateCallback() {
        return userApi.updateUser(this.ruleForm)
      },
      editCallback(row){
        this.statusFlag = row.status === 1
      },
    }
  }
</script>

<style scoped>

</style>