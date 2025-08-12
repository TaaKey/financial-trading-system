<template>
  <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" @close="closeDialog">

    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="150px">

      <el-form-item label="Bank Card Name" prop="remark">
        <el-input v-model="ruleForm.remark" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Bank" prop="bank">
        <el-input v-model="ruleForm.bank" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Bank Address" prop="bankAddr">
        <el-input v-model="ruleForm.bankAddr" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Account Holder" prop="realName">
        <el-input v-model="ruleForm.realName" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Account Number" prop="bankCard">
        <el-input v-model="ruleForm.bankCard" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Bank Province" prop="bankProv">
        <el-input v-model="ruleForm.bankProv" class="form-input"></el-input>
      </el-form-item>

      <!-- 0:Disable, 1:Enable -->
      <el-form-item label="Status" prop="status">
        <el-select v-model="ruleForm.status" placeholder="Status">
          <el-option label="Disable" :value="0"></el-option>
          <el-option label="Enable" :value="1"></el-option>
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
  import dialogMixin from '@/components/mixin/dialog-mixin';
  import {userApi} from '@/api/userApi'

  export default {
    mixins: [dialogMixin],
    props: [
      'userId',
    ],
    data() {
      return {
        dialogTitle: 'Edit Bank Card',
        rules: {
          remark:[
            {required: true, message: 'Please enter bank card name', trigger: 'blur'}
          ],
          bank: [
            {required: true, message: 'Please enter bank', trigger: 'blur'}
          ],
          bankAddr: [
            {required: true, message: 'Please enter bank address', trigger: 'blur'}
          ],
          bankCard: [
            {required: true, message: 'Please enter account number', trigger: 'blur'}
          ],
          bankProv: [
            {required: true, message: 'Please enter bank province', trigger: 'blur'}
          ],
          realName: [
            {required: true, message: 'Please enter account holder name', trigger: 'blur'}
          ],
          status: [
            {required: true, message: 'Please select status', trigger: 'blur'}
          ],
        },
        ruleForm: {
          remark:'',
          bank: '',
          bankAddr: '',
          bankCard: '',
          bankProv: '',
          realName: '',
          status: '',
        }
      };
    },
    methods: {
      updateCallback() {
        const props = [
          'remark',
          'bank',
          'bankAddr',
          'bankCard',
          'bankProv',
          'realName',
          'status',
          'id'
        ];

        const data = {};
        props.map(key => data[key] = this.ruleForm[key]);
        return userApi.updateBank({
          ...data,
          userId: this.userId,
        })
      },
    }
  };
</script>

<style scoped>

</style>