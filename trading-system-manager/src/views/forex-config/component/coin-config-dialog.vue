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

      <el-form-item label="Name" prop="name">
        <el-input :disabled="dialogType==2" v-model="ruleForm.name" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Title" prop="title">
        <el-input :disabled="dialogType==2" v-model="ruleForm.title" class="form-input"></el-input>
      </el-form-item>

      <el-form-item label="Sort" prop="sort">
        <el-input-number v-model="ruleForm.sort" class="form-input"></el-input-number>
      </el-form-item>

      <el-form-item label="Status" prop="status">
        <el-select v-model="ruleForm.status" class="form-input">
          <el-option v-for="(value,key) in select.status"
                   :key="key"
                   :label="value"
                   :value="key"></el-option>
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
  import {forexConfigApi} from '@/api/coinConfigApi'
  import {selectOption} from '../../trade-config/common'
  import dialogMixin from '@/components/mixin/dialog-mixin'

  export default {
    mixins: [dialogMixin],
    data() {
      return {
        select: selectOption,
        dialogTitle: 'Create New Forex Coin Configuration',
        rules: {
          name: [
            {required: true, message: 'Please enter the name'},
          ],
          title: [
            {required: true, message: 'Please enter the title'},
          ],
          sort: [
            {required: true, message: 'Please enter the sort order'},
          ],
          status: [
            {required: true, message: 'Please select the status'},
          ],
        },
        ruleForm: {
          name: '',
          title: '',
          sort: '',
          status: '',
        }
      }
    },
    watch: {
      dialogType(val) {
        if (val === 1) {
          this.dialogTitle = "Create New Forex Coin Configuration"
        } else {
          this.dialogTitle = "Edit Forex Coin Configuration"
        }
      }
    },
    methods: {
      createCallback() {
        return forexConfigApi.addForexCoin(this.ruleForm)
      },
      updateCallback() {
        return forexConfigApi.editForexCoin(this.ruleForm)
      },

    }
  }
</script>

<style scoped>

</style>