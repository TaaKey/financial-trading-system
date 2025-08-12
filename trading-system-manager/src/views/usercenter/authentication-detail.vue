<template>
  <div class="common-main">
    <el-row type="flex">
      <el-col :span="3">
        <div class="label">ID</div>
      </el-col>
      <el-col :span="9">
        <div class="label-content" v-text="user.id"></div>
      </el-col>
      <el-col :span="3">
        <div class="label">Username</div>
      </el-col>
      <el-col :span="9">
        <div class="label-content" v-text="user.userName"></div>
      </el-col>
    </el-row>

    <el-row type="flex">
      <el-col :span="3">
        <div class="label">Mobile</div>
      </el-col>
      <el-col :span="9">
        <div class="label-content" v-text="user.mobile"></div>
      </el-col>
      <el-col :span="3">
        <div class="label">Real Name</div>
      </el-col>
      <el-col :span="9">
        <div class="label-content" v-text="user.realName"></div>
      </el-col>
    </el-row>
    <el-row type="flex">
      <el-col :span="3">
        <div class="label">ID Type</div>
      </el-col>
      <el-col :span="9">
        <div class="label-content">{{getIdCardType(user.idCardType)}}</div>
      </el-col>
      <el-col :span="3">
        <div class="label">ID Number</div>
      </el-col>
      <el-col :span="9">
        <div class="label-content" v-text="user.idCard"></div>
      </el-col>
    </el-row>
    <el-row type="flex">
      <el-col :span="3">
        <div class="label">Email</div>
      </el-col>
      <el-col :span="9">
        <div class="label-content" v-text="user.email"></div>
      </el-col>
      <el-col :span="3">
        <div class="label">Registration Time</div>
      </el-col>
      <el-col :span="9">
        <div class="label-content" v-text="user.created"></div>
      </el-col>
    </el-row>

    <el-row type="flex">
      <el-col :span="3">
        <div class="label">ID Photos</div>
      </el-col>
    </el-row>

    <el-row type="flex" justify="space-around">
      <el-col :span="7" :key="item.index" v-for="item in userAuthInfoList">
        <div class="img-container" @click="imgEnlarge(item.imageUrl)">
          <img :src="item.imageUrl" alt="">
        </div>
      </el-col>
    </el-row>

    <el-row type="flex">
      <el-col :span="3">
        <div class="label">Audit History</div>
      </el-col>
      <el-col :span="21" v-if="userAuthAuditRecord.length>0">
        <p v-for="item in userAuthAuditRecord" :key="item.id" style="margin: 10px 0px 0px 0px;">
          {{item.auditUserName}}:{{item.status == 1 ? 'Approved' : 'Rejected'}}（{{item.remark}}）
        </p>
      </el-col>
    </el-row>

    <el-form :model="ruleForm"
             :rules="rules"
             ref="ruleForm"
             class="verify-form">

      <el-form-item label="Audit Status" prop="status">
        <el-select
          v-model="ruleForm.status"
          class="form-input"
          placeholder="Please select">
          <el-option label="Reject" value="2"></el-option>
          <el-option label="Approve" value="1"></el-option>
          <el-option label="Pending" value="0"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Reject Reason" prop="remark" v-show="reject" class="red-require">
        <el-input v-model="ruleForm.remark" placeholder="Please enter reject reason" class="form-input"></el-input>
      </el-form-item>

      <el-row type="flex" class="operation-container" justify="flex-start">
        <el-col :span="3">
          <el-button type="primary" @click="submitForm('ruleForm')" >Confirm</el-button>
        </el-col>
        <el-col :span="3">
          <el-button type="danger" @click="handleCancel">Back</el-button>
        </el-col>
      </el-row>
    </el-form>

    <el-dialog
      title=""
      :visible.sync="centerDialogVisible"
      width="30%"
      center>
      <img :src="checkImg" width="100%"/>
    </el-dialog>
  </div>
</template>

<script>
  import {userApi} from "../../api/userApi";

  export default {
    data() {
      let that = this;
      let validateRemark = function (rule, value, callback) {
        if (that.reject && !value) {
          callback(new Error('Please fill in the reject reason!'));
        } else {
          callback();
        }
      };

      return {
        reject: false,
        id: '',
        user: {},
        userAuthAuditRecord: {},
        userAuthInfoList: {},
        centerDialogVisible: false,
        checkImg: '',
        ruleForm: {
          status: '',
          remark: '',
          authCode:''
        },
        rules: {
          reviewsStatus: [
            {required: true, message: 'Please select the audit status', trigger: 'change'}
          ],
          remark: [
            {validator: validateRemark, trigger: "change"}
          ]
        }
      };
    },
    async mounted() {
      let id = this.$route.params.id;
      this.id = id;

      const {user,  authAuditRecordList ,userAuthInfoList} = await userApi.selUserAuthDetail(id);
      this.user = user;
      this.userAuthInfoList = userAuthInfoList;
      var lastUserAuth 
      var authCode = '';
      if(authAuditRecordList && authAuditRecordList.length>0){
        console.log(authAuditRecordList)
          this.userAuthAuditRecord = authAuditRecordList ;
          lastUserAuth = authAuditRecordList[0] ;
          authCode = lastUserAuth.authCode ;
      }
      if(userAuthInfoList){
        console.log(userAuthInfoList[0])
          authCode = userAuthInfoList[0].authCode ;
      }
      console.log(authCode)
      this.ruleForm = {
        status: user.reviewsStatus + '',
        authCode: authCode,
        remark: lastUserAuth == null ? '': lastUserAuth.remark
      };
    },
    watch: {
      "ruleForm.status"(curVal) {
        if (curVal == 2) {
          this.reject = true;
        } else {
          this.reject = false;
        }
      }
    },
    methods: {
      getIdCardType(type) {
        switch (type) {
          case 1:
            return 'ID Card'
          case 2:
            return 'Military Officer ID'
          case 3:
            return 'Passport'
          case 4:
            return 'Taiwan Resident Pass'
          case 5:
            return 'Hong Kong and Macau Resident Pass'
          case 9:
          default:
            return 'Other';
        }
      },
      submitForm(formName) {
        let id = this.id;
        let review = this.ruleForm.status;
        let remark = this.ruleForm.remark;
        let authCode = this.ruleForm.authCode;
        let that = this;

        this.$refs[formName].validate(async (valid) => {
          if (valid) {
            const data = await that.handleVerify(id, review, remark,authCode);
            this.$notify({
              title: 'Success',
              message: 'Real-name authentication audit successful',
              type: 'success',
              duration: 2000
            });
          } else {
            return false;
          }
        });
      },
      async handleVerify(id, review, remark,authCode) {
        await userApi.updateVerify(id, review, remark,authCode);
        this.$router.push("../authentication");
      },
      handleCancel() {
        this.$router.push("../authentication");
      },
      async imgEnlarge(imgUrl) {
        this.checkImg = imgUrl;
        this.centerDialogVisible = true;
      }
    }
  };
</script>