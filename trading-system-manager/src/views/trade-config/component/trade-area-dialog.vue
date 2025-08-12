<template>
  <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" @close="closeDialog">
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="150px">
      <el-form-item label="Name" prop="name">
        <el-input v-model="ruleForm.name" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Code" prop="code">
        <el-input v-model="ruleForm.code" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Settlement Currency" prop="coinId">
        <el-select v-model="ruleForm.coinId" placeholder="Settlement Currency">
          <el-option :label="item.name" :value="item.id" v-for="item in coinAll"
                     :key="item.id"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Asset Statistics Flag" prop="baseCoin">
        <el-select v-model="ruleForm.baseCoin" placeholder="Asset Statistics Flag">
          <el-option label="No" value="0"></el-option>
          <el-option label="Yes" value="1"></el-option>
        </el-select>
        <el-tooltip class="item" effect="dark" content="The unit for statistical user assets in currency trading, generally set to 'Yes' when the settlement currency is USDT, otherwise set to 'No'" placement="top">
          <i style="color:#E6A23C" class="el-icon-question"></i>
        </el-tooltip>
      </el-form-item>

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
  import dialogMixin from '@/components/mixin/dialog-mixin';
  import {mapGetters} from 'vuex'

  export default {
    mixins: [dialogMixin],
    data() {
      return {
        dialogTitle: 'New Configuration',
        coinAll: '',
        rules: {
          code: [
            {required: true, message: 'Please enter the code', trigger: 'blur'}
          ],
          name: [
            {required: true, message: 'Please enter the name', trigger: 'blur'}
          ],
          baseCoin: [
            {required: true, message: 'Please select asset statistics flag', trigger: 'blur'}
          ],
          status: [
            {required: true, message: 'Please select status', trigger: 'blur'}
          ],
          coinId: [
            {required: true, message: 'Please select settlement currency', trigger: 'blur'}
          ],
        },
        ruleForm: {
          status: '',
          type: '',
        }
      };
    },
    computed: {
      ...mapGetters(['getCoinAll'])
    },
    created() {
      this.coinAll = this.getCoinAll;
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
        this.coinAll.forEach((i, k) => {
          if (i.id == this.ruleForm.coinId) {
            this.ruleForm.coinName = i.title;
          }
        })
        return tradeAreaApi.createdTradeArea(this.ruleForm);
      },

      updateCallback() {
        return tradeAreaApi.updateTradeArea(this.ruleForm);
      },

    }
  };
</script>

<style scoped>

</style>
