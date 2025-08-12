<template>
  <div class="common-main">
    <el-tabs type="border-card">
      <el-tab-pane label="User Info">

        <el-row type="flex">
          <el-col :span="3">
            <div class="label">ID</div>
          </el-col>
          <el-col :span="9">
            <div class="label-content">{{this.user.id}}</div>
          </el-col>
          <el-col :span="3">
            <div class="label">Username</div>
          </el-col>
          <el-col :span="9">
            <div class="label-content">{{this.user.username}}</div>
          </el-col>
        </el-row>

        <el-row type="flex">
          <el-col :span="3">
            <div class="label">Mobile</div>
          </el-col>
          <el-col :span="9">
            <div class="label-content">{{this.user.mobile}}</div>
          </el-col>
          <el-col :span="3">
            <div class="label">Real Name</div>
          </el-col>
          <el-col :span="9">
            <div class="label-content">{{this.user.realName}}</div>
          </el-col>
        </el-row>

        <el-row type="flex">
          <el-col :span="3">
            <div class="label">ID Type</div>
          </el-col>
          <el-col :span="9">
            <div class="label-content">{{this.getIdCardType(this.user.idCardType)}}</div>
          </el-col>
          <el-col :span="3">
            <div class="label">ID Number</div>
          </el-col>
          <el-col :span="9">
            <div class="label-content">{{this.user.idCard}}</div>
          </el-col>
        </el-row>

        <el-row type="flex">
          <el-col :span="3">
            <div class="label">Email</div>
          </el-col>
          <el-col :span="9">
            <div class="label-content">{{this.user.email}}</div>
          </el-col>
          <el-col :span="3">
            <div class="label">Registration Time</div>
          </el-col>
          <el-col :span="9">
            <div class="label-content">{{this.user.created}}</div>
          </el-col>
        </el-row>

      </el-tab-pane>
      <el-tab-pane label="Bank Card Management">
        <user-bank :userId="userId"></user-bank>
      </el-tab-pane>
      <el-tab-pane label="Wallet Address">
        <user-address :userId="userId"></user-address>
      </el-tab-pane>
      <el-tab-pane label="Withdrawal Address">
        <user-wallet :userId="userId"></user-wallet>
      </el-tab-pane>
      <el-tab-pane label="User Invitation List">
        <user-inviter :userId="userId"></user-inviter>
      </el-tab-pane>

    </el-tabs>
  </div>
</template>

<script>
  import {userApi} from '@/api/userApi'
  import commonMixin from '@/components/mixin/common-mixin'
  import userBank from './user-manager/user-bank'
  import userWallet from './user-manager/user-wallet'
  import userAddress from './user-manager/user-Address'
  import userInviter from './user-manager/user-inviter'

  export default {
    components: {userBank, userWallet, userAddress, userInviter},
    data() {
      return {
        userId: this.$route.params.userId,
        user: {},
      }
    },
    async mounted() {
      const userId = this.userId;
      // 获取用户详情
      const user = await userApi.getUserDetail(userId);
      this.user = user;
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
    }
  }
</script>
