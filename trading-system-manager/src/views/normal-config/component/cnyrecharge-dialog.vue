<template>
  <el-dialog
    :title="dialogTitle"
    :visible.sync="dialogVisible"
    width="50%"
    @close="closeDialog"
  >
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px">
      <el-form-item label="Type" prop="type">
        <!--<el-select v-model="ruleForm.type" placeholder="类型" :disabled="dialogType==2">
          <el-option label="CNY" value="CNY"></el-option>
          <el-option label="SYSTEM" value="SYSTEM"></el-option>
        </el-select>-->
        <el-input v-model="ruleForm.type" class="form-input" :disabled="dialogType==2"></el-input>
      </el-form-item>
      <el-form-item label="Rule Code" prop="code">
        <el-input v-model="ruleForm.code" class="form-input" :disabled="dialogType==2"></el-input>
      </el-form-item>
      <el-form-item label="Rule Name" prop="name">
        <el-input v-model="ruleForm.name" class="form-input" type="text"></el-input>
      </el-form-item>
      <el-form-item label="Rule Description" prop="desc">
        <el-input v-model="ruleForm.desc" class="form-input" type="text"></el-input>
      </el-form-item>
      <el-form-item label="Value" prop="value">
        <el-input v-model="ruleForm.value" class="form-input" type="text"></el-input>
      </el-form-item>
    </el-form>

    <span slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">Cancel</el-button>
      <el-button type="primary" @click="submitForm('ruleForm')">Confirm</el-button>
    </span>
  </el-dialog>
</template>

<script>
  import {normalConfigApi} from "@/api/normalConfigApi";
  import dialogMixin      from '@/components/mixin/dialog-mixin';

  export default {
    mixins : [dialogMixin],
    data() {
      return {
        dialogTitle: 'Create New Configuration',
        coinAll    : '',
        rules      : {
          type : [
            {required: true, message: 'Please enter the type', trigger: 'blur'}
          ],
          code : [
            {required: true, message: 'Please enter the rule code', trigger: 'blur'}
          ],
          name : [
            {required: true, message: 'Please enter the rule name', trigger: 'blur'}
          ],
          desc : [
            {required: true, message: 'Please enter the rule description', trigger: 'blur'}
          ],
          value: [
            {required: true, message: 'Please enter the value', trigger: 'blur'}
          ]
        },
        ruleForm   : {
          type: ''
        }
      };
    },
    watch  : {
      dialogType(val) {
        if (val === 1) {
          this.dialogTitle = "Create New Configuration";
        } else {
          this.dialogTitle = "Edit Configuration";
        }
      }
    },
    methods: {
      async createCallback() {
        return await normalConfigApi.createConfig(this.ruleForm);
      },
      async updateCallback() {
        return await normalConfigApi.updateConfig(this.ruleForm);
      }

    }
  };
</script>

<style scoped>

</style>