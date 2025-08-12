<template>
  <el-dialog
    title="Reply to Customer"
    :visible.sync="dialogVisible"
    width="40%"
  >
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px" class="dialog-container">
      <el-form-item label="Username" prop="username">
        <el-input v-model="ruleForm.username" disabled class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Real Name" prop="realName">
        <el-input v-model="ruleForm.realName" disabled class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Create Time" prop="created">
        <el-input v-model="ruleForm.created" disabled class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Question" prop="question">
        <el-input
          type="textarea"
          :autosize="{ minRows: 5, maxRows: 5}"
          v-model="ruleForm.question" disabled class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Reply" prop="answer">
        <el-input
          type="textarea"
          :autosize="{ minRows: 10, maxRows: 10}"
          placeholder="Please enter content"
          v-model="ruleForm.answer" class="form-input">
        </el-input>
      </el-form-item>
    </el-form>

    <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="submitForm('ruleForm')">Confirm</el-button>
      </span>
  </el-dialog>
</template>

<script>
  import {serviceApi} from "@/api/serviceApi";
  import dialogMixin from '@/components/mixin/dialog-mixin'

  export default {
    mixins:[dialogMixin],
    data() {
      return {
        rules: {
          answer: [
            {required: true, message: 'Please enter reply content!', trigger: 'blur'},
          ],
        },
        ruleForm: {}
      }
    },

    methods: {

      updateCallback() {
        return serviceApi.updateWorkIssue(this.ruleForm)
      },

    }
  }
</script>

<style scoped>

</style>