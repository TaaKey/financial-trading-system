<template>
  <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" @close="closeDialog">
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="150px">
      <el-form-item label="Name" prop="name">
        <el-input v-model="ruleForm.name" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Code" prop="code">
        <el-input v-model="ruleForm.code" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Settlement Coin" prop="coinId">
        <el-select v-model="ruleForm.coinId" placeholder="Settlement Coin">
          <el-option :label="item.name" :value="item.id" v-for="item in coinAll"
                   :key="item.id"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Asset Statistics Flag" prop="baseCoin">
        <el-select v-model="ruleForm.baseCoin" placeholder="Asset Statistics Flag">
          <el-option label="No" value="0"></el-option>
          <el-option label="Yes" value="1"></el-option>
        </el-select>
      </el-form-item>

      <!-- 0 Disabled 1 Enabled -->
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
  import {tradeAreaApi} from "@/api/tradeAreaApi";
  import {forexConfigApi,marketApi} from '@/api/coinConfigApi'
  import dialogMixin from '@/components/mixin/dialog-mixin';

  export default {
    mixins: [dialogMixin],
    data() {
      return {
        dialogTitle: 'Create New Configuration',
        coinAll: '',
        rules: {
          code: [
            {required: true, message: 'Please enter the code', trigger: 'blur'}
          ],
          name: [
            {required: true, message: 'Please enter the name', trigger: 'blur'}
          ],
          type: [
            {required: true, message: 'Please enter the type', trigger: 'blur'}
          ],
          baseCoin: [
            {required: true, message: 'Please enter the asset statistics flag', trigger: 'blur'}
          ],
          status: [
            {required: true, message: 'Please enter the status', trigger: 'blur'}
          ],
          coinId: [
            {required: true, message: 'Please enter the settlement coin', trigger: 'blur'}
          ],
        },
        ruleForm: {
          status: '',
          type: '',
        }
      };
    },
    async mounted() {
      this.coinAll = await marketApi.getCoinAll()
    },
    watch: {
      dialogType(val) {
        if (val === 1) {
          this.dialogTitle = "Create New Area Configuration";
        } else {
          this.dialogTitle = "Edit Area Configuration";
        }
      }
    },
    methods: {
      createCallback() {

        const {coinId} = this.ruleForm;
        const coinName = this.coinAll.find(item => item.id == coinId).title
        return tradeAreaApi.createdInnovateTradeArea({
          ...this.ruleForm,
          coinName,
        });
      },
      updateCallback() {
        return tradeAreaApi.updateInnovateTradeArea(this.ruleForm);
      },

    }
  };
</script>

<style scoped>

</style>