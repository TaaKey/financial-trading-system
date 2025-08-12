<template>
  <el-dialog :title="dialogTitle"
             :visible.sync="dialogVisible"
             @close="closeDialog">
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="150px">

      <el-form-item label="Coin Type" prop="code">
        <el-input v-model="ruleForm.code" class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Description" prop="description">
        <el-input v-model="ruleForm.description" class="form-input"></el-input>
      </el-form-item>
      <!-- 0: Disabled,  1: Enabled -->
      <el-form-item label="Status" prop="status">
        <el-select v-model="ruleForm.status" placeholder="Status">
          <el-option label="Disabled" :value="0"></el-option>
          <el-option label="Enabled" :value="1"></el-option>
        </el-select>
      </el-form-item>

    </el-form>

    <span slot="footer" class="dialog-footer">
      <el-button @click="dialogVisible = false">Cancel</el-button>
      <el-button type="primary" @click="submitForm('ruleForm')">Confirm</el-button>
    </span>
  </el-dialog>
</template>

<script>
  import {coinConfigApi} from "@/api/coinConfigApi";
  import dialogMixin from '@/components/mixin/dialog-mixin';

  export default {
    mixins: [dialogMixin],
    data() {
      return {
        dialogTitle: 'New Configuration',
        rules: {
          code: [
            {required: true, message: 'Please enter the coin type', trigger: 'blur'}
          ],
          description: [
            {required: true, message: 'Please enter the description', trigger: 'blur'}
          ],
          status: [
            {required: true, message: 'Please select the status', trigger: 'blur'}
          ],
        },
        ruleForm: {
          code:'',
          description:'',
          status: '',
        }
      };
    },
    watch: {
      dialogType(val) {
        if (val === 1) {
          this.dialogTitle = "New Configuration";
        } else {
          this.dialogTitle = "Edit Configuration";
        }
      }
    },
    methods: {
      createCallback() {
        return coinConfigApi.createCoinType(this.ruleForm);
      },

      updateCallback() {
        return coinConfigApi.updateCoinType(this.ruleForm);
      },

    }
  };
</script>

<style scoped>

</style>