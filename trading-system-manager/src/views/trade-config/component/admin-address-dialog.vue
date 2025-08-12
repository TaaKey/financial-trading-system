<template>
  <el-dialog
    :title="dialogTitle"
    :visible.sync="dialogVisible"
    width="50%"
    @close="closeDialog"
  >
    <el-form
      :model="ruleForm"
      :rules="rules"
      ref="ruleForm"
      label-width="100px">

      <!-- <el-form-item label="Wallet Currency" prop="coinType">
        <el-select v-model="ruleForm.coinType" class="form-input">
          <el-option v-for="item in select.type"
                     :key="item.id"
                     :label="item.name"
                     :value="item.type"></el-option>
        </el-select>
      </el-form-item> -->

      <el-form-item label="Wallet Address" prop="address">
        <el-input v-model="ruleForm.address" class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Address Type" prop="status">
        <el-select v-model="ruleForm.status" class="form-input">
          <el-option v-for="(value,key) in select.adminAddressStatus"
                     :key="key"
                     :label="value"
                     :value="key"></el-option>
        </el-select>
      </el-form-item>
      <el-form-item label="Keystore" prop="keystore">
        <el-input v-model="ruleForm.keystore" class="form-input" placeholder="Private key or keystore (ETH series coins must fill in keystore, private key is not supported for now)"></el-input>
      </el-form-item>

      <el-form-item label="Password" prop="pwd">
        <el-input v-model="ruleForm.pwd" class="form-input" placeholder="Only ETH, ETC series need to fill in the password"></el-input>
      </el-form-item>

    </el-form>

    <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="submitForm('ruleForm')">Confirm</el-button>
      </span>
  </el-dialog>
</template>

<script>
  import {selectOption} from '../common'
  import {coinConfigApi} from '@/api/coinConfigApi'
  import dialogMixin from '@/components/mixin/dialog-mixin'

  export default {
    mixins: [dialogMixin],
    data() {
      return {
        select: selectOption,
        dialogTitle: 'Create Wallet Collection Address',
        rules: {
          coinType: [
            {required: true, message: 'Please select the currency type'},
          ],
          address: [
            {required: true, message: 'Please enter the wallet address'},
          ],
          keystore: [
          ],
          pwd: [
          ],
          status: [
            {required: true, message: 'Please select the status'},
          ],
        },
        ruleForm: {
          coinId: '',
          coinType: '',
          address: '',
          keystore: '',
          pwd: '',
          status: '',
        }
      }
    },
    watch: {
      dialogType(val) {
        if (val === 1) {
          this.dialogTitle = "Create Wallet Collection Address"
        } else {
          this.dialogTitle = "Edit Wallet Collection Address"
        }
      }
    },
    methods: {
      createCallback() {
        return coinConfigApi.addAdminAddress(this.ruleForm)
      },
      updateCallback() {
        return coinConfigApi.editAdminAddress(this.ruleForm)
      },

    }
  }
</script>

<style scoped>

</style>