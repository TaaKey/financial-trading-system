<template>
  <el-dialog
    :title="dialogTitle"
    :visible.sync="dialogVisible"
    width="50%"
    @close="closeDialog"
  >
    <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="100px">
      <el-form-item label="Article Title" prop="title">
        <el-input v-model="ruleForm.title" class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Article Description" prop="description">
        <el-input v-model="ruleForm.description" class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Article Author" prop="author">
        <el-input v-model="ruleForm.author" class="form-input"></el-input>
      </el-form-item>
      <el-form-item label="Article Sort" prop="sort">
        <el-input-number v-model="ruleForm.sort" class="form-input"></el-input-number>
      </el-form-item>
      <el-form-item label="Article Content" prop="content">
        <tinymce :height="150" v-model="ruleForm.content" ref="tinymce"></tinymce>
      </el-form-item>
    </el-form>

    <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="submitForm('ruleForm')">Confirm</el-button>
    </span>
  </el-dialog>
</template>

<script>
  import Tinymce from '@/components/Tinymce'
  import {noticeApi} from "@/api/noticeApi";
  import dialogMixin from '@/components/mixin/dialog-mixin'

  export default {
    components: {Tinymce},
    mixins: [dialogMixin],
    data() {
      return {
        dialogTitle: 'Create Article',
        rules: {
          title: [
            {required: true, message: 'Please enter title', trigger: 'blur'},
          ],
          description: [
            {required: true, message: 'Please enter description', trigger: 'blur'},
          ],
          author: [
            {required: true, message: 'Please enter author', trigger: 'blur'},
          ],
          sort: [
            {required: true, message: 'Please enter sort', trigger: 'blur'},
          ],
          content: [
            {required: true, message: 'Please enter content', trigger: 'blur'},
          ],
        },
        ruleForm: {}
      }
    },
    watch: {
      dialogType(val) {
        if (val === 1) {
          this.dialogTitle = "Create Article"
        } else {
          this.dialogTitle = "Edit Article"
        }
      }
    },
    methods: {
      editCallback() {
        this.$nextTick(() => {
          this.$refs.tinymce.setContent(this.ruleForm.content)
        })
      },
      closeCallback() {
        this.$refs.tinymce.setContent('')
      },
      createCallback() {
        return noticeApi.createNotice(this.ruleForm)
      },
      updateCallback() {
        return noticeApi.updateNotice(this.ruleForm)
      },

    }
  }
</script>

<style scoped>

</style>