import {datePickerOptions} from '@/utils/elementUtil'
import {formUtils} from '@/utils/formUtil'
import {commonApi} from '@/api/commonApi'
import * as cvs from '@/utils/cvs'
import {uploadApi} from "../../api/uploadApi";


/**
 * 全局CRUD组件抽取
 */
export default {
  mounted() {
    this._getList()
  },
  filters: {
    elTagFilter(status) {
      const statusMap = {
        0: 'danger',
        1: 'success',
        2: 'info',
        3: 'primary',
        4: 'warning',
      }
      return statusMap[status]
    },
    elTagFilter2(status) {
      const statusMap = {
        1: 'danger',
        0: 'success',
      }
      return statusMap[status]
    },
    statusFilter(status) {
      const statusMap = {
        0: 'Disabled',
        1: 'Enabled',
        2: 'Error Status',
      }
      return statusMap[status]
    },
    resourceTypeFilter(type) {
      const statusMap = {
        'WEB_BANNER': 'Main Banner',
        'LINK_BANNER': 'Small Banner'
      }
      return statusMap[type]
    },

    // 实名认证审核状态 userAuthStatus  0 待审核 1 通过 2 拒绝
    userAuthStatusFilter(reviewStatus) {
      const statusMap = {
        0: 'Pending Review',
        1: 'Approved',
        2: 'Rejected'
      }
      return statusMap[reviewStatus]
    },
    // 实名认证状态 authStatus: 0 未认证 1初级 2高级
    authStatusFilter(authStatus) {
      const statusMap = {
        0: 'Not Authenticated',
        1: 'Basic',
        2: 'Advanced'
      }
      return statusMap[authStatus]
    },

    // 代理商注册审核
    reviewsStatusFilter(reviewStatus) {
      const statusMap = {
        0: 'Pending Review',
        1: 'Approved',
        2: 'Rejected'
      }
      return statusMap[reviewStatus]
    },

    // 场外交易充值审核 充值来源类型 alipay，支付宝；cai1pay，财易付；bank，银联；
    rechargeTypeFilter(type) {
      const map = {
        linepay: 'Online Recharge',
        alipay: 'Alipay',
        cai1pay: 'Cai1Pay',
        bank: 'UnionPay'
      }
      return map[type]
    },
    // 场外交易充值审核 充值来源类型 alipay，支付宝；cai1pay，财易付；bank，银联；
    businessTypeFilter(type) {
      const map = {
        recharge_into: 'Recharge',
        withdrawals_out: 'Withdrawal Approved',
        order_create: 'Order Created',
        order_turnover: 'Order Completed',
        order_turnover_poundage: 'Transaction Fee',
        order_cancel: 'Order Canceled',
        register_reward: 'Registration Reward',
        invite_reward: 'Invitation Reward',
        withdrawals: 'Withdrawal Frozen',
        recharge: 'Recharge CNY',
        withdrawals_poundage: 'Withdrawal Fee',
        cny_btcx_exchange: 'Exchange',
        bonus_into: 'Bonus Recharge',
        bonus_freeze: 'Bonus Frozen'
      }
      return map[type]
    },
    // 场外交易充值审核 状态 0-待审核；1-审核通过；2-拒绝；3-充值成功；
    rechargeStatusFilter(type) {
      const map = {
        0: 'Pending Review',
        1: 'Approved',
        2: 'Rejected',
        3: 'Recharge Successful'
      }
      return map[type]
    },
    // cny 提现审核 状态 0-待审核；1-审核通过；2-拒绝；3-提现成功；
    withdrawStatusFilter(type) {
      const map = {
        0: 'Pending Review',
        1: 'Approved',
        2: 'Rejected',
        3: 'Withdrawal Successful'
      }
      return map[type]
    },

    // 虚拟币提现管理列表0-审核中；1-审核通过；2-拒绝；3-撤销；4：审核通过；5-打币中；
    coninWithdrawTypeFilter(type) {
      const map = {
        0: 'Under Review',
        1: 'Transfer Successful',
        2: 'Rejected',
        3: 'Revoked',
        4: 'Approved',
        5: 'Transferring',
        6: 'Wallet Exception, Under Review'
      }
      return map[type]
    },
    // 资金流水列表收付类型1 入账 2 出账
    accountFlowDirectionFilter(type) {
      const map = {
        1: 'Credit',
        2: 'Debit',
      }
      return map[type]
    },
    // 币币交易列表状态 0未成交 1已成交 2已取消 4异常单
    entrustManagerListStatusFilter(type) {
      const map = {
        0: 'Uncompleted',
        1: 'Completed',
        2: 'Canceled',
        4: 'Abnormal Order',
      }
      return map[type]
    },
    // 币币交易列表交易方式 1-买入；2-卖出
    entrustManagerListTradtypeFilter(type) {
      const map = {
        1: 'Buy',
        2: 'Sell',
      }
      return map[type]
    },
    // 创新交易列表价格类型(1 市价 2 限价)
    invovateListFilter(type) {
      const map = {
        1: 'Market Price',
        2: 'Limit Price',
      }
      return map[type]
    },
    // 创新交易列表订单类型1 开仓 2 平仓
    invovateOrderTypeFilter(type) {
      const map = {
        1: 'Open Position',
        2: 'Close Position',
      }
      return map[type]
    },
    // 虚拟币充值记录状态 0-待入账；1-充值失败；2-到账失败；3-到账成功；
    coinRechargeTypeListFilter(type) {
      const map = {
        0: 'Successful',
        1: 'Failed',
      }
      return map[type]
    },
    // 客服回复状态（1 未处理 2已处理）
    serviceStatusFilter(status) {
      const map = {
        1: 'Unprocessed',
        2: 'Processed',
      }
      return map[status]
    },
    // 资金账户列表状态
    accountAssetsListStatus(type) {
      const map = {
        1: 'Normal',
        2: 'Frozen'
      };
      return map[type]
    },
    // 交易区域配置类型 1 币币交易 2 创新交易
    tradeAreaListType(type) {
      const map = {
        1: 'Spot Trading',
        2: 'Innovation Trading'
      }
      return map[type]
    },
    // 创建矿池状态
    poolStatusFilter(authStatus) {
      const statusMap = {
        0: 'Pending Review',
        1: 'Approved',
        2: 'Rejected'
      }
      return statusMap[authStatus]
    },
    // 手动打款
    withdrawType(type) {
      const map = {
        0: 'Internal',
        1: 'External Auto',
        2: 'External Manual'
      }
      return map[type]
    }
},
  data() {
    return {
      listLoading: true,
      datePickerOptions: datePickerOptions,
      listQuery: {
        size: 15,
        total: 0,
        current: 1
      },
      listData: [],
      deleteItems: [],
      //oss预上传数据
      uploadHost:"",
      // 上传携带参数
      uploadData:{},
    }
  },
  methods: {
    async _getList() {
      this.listLoading = true
      let res = await this.listCallback()
      this.listLoading = false
      if (typeof this.needListProcess === "function") {
        this.listData = this.needListProcess(res.records)
      } else {
        this.listData = res.records
      }
      this.listQuery.current = res.current
      this.listQuery.size = res.size
      this.listQuery.total = res.total
    },
    submitForm(formName) {
      this.listQuery.current = 1;
      this.$refs[formName].validate((valid) => {
        if (valid) {
          this._getList()

        } else {
          console.log('error submit!!');
          return false;
        }
      });
    },
    // 导出excel
    exportExcel(formName, url, fileName) {

      this.$refs[formName].validate((valid) => {
        if (valid) {

          let {ruleForm, current, size} = this.$refs[formName].$parent;
          let params = {}
          formUtils.formDateRange(params, ruleForm);
          params.current = current
          params.size = size

          commonApi.exportExcel(url, params).then((res) => {
            let filename = fileName || decodeURIComponent(res.headers['content-filename']);
            cvs.exportCsv(res.data, filename);
          });
        } else {
          console.log('error submit!!');
          return false;
        }
      });
    },
    handleSelectionChange(val) {
      this.deleteItems = val;
    },
    handleDelete() {
      if (this.deleteItems.length === 0) {
        this.$alert('Please select the items to be deleted!', 'Prompt', {
          confirmButtonText: 'OK',
          type: 'warning',
          callback: action => {
          }
        });
      } else {
        this.$alert('Are you sure you want to delete?', 'Prompt', {
          confirmButtonText: 'OK',
          type: 'warning',
          callback: action => {
            if (action === "confirm") {
              this._deleteItems()
            }
          }
        });
      }
    },
    async handleChangeStatus(index, row) {
      let {id, status} = row;
      status = (status === 1 ? 0 : 1);
      await  this.changeStatusCallback(id, status)
      this.$notify({
        type: 'success',
        title: 'Prompt',
        message: "Update successful!"
      });
      this._getList();
    },
    handlePageChange(currentPage) {
      this.listQuery.current = currentPage
      this._getList()
    },
    async _deleteItems() {
      let ids = this.deleteItems.map((item) => {
        console.log(item)
        return item.id
      });
      console.log("ids", ids)

      await this.deleteCallback(ids)
      this.$notify({
        type: 'success',
        title: 'Prompt',
        message: 'Delete successful!',
      });
      this._getList()
    },
    async beforeUpload(){
      let res = await uploadApi.getPreUpload()
      if(res){
        let preUploadData = res
        console.log(preUploadData)
        let {dir,policy,signature,callback,accessid,host} = preUploadData
        this.uploadHost = host
        this.uploadData.name=signature
        this.uploadData.key=`${dir}${new Date().getTime()}.jpg`
        this.uploadData.policy=policy
        this.uploadData.OSSAccessKeyId=accessid
        this.uploadData.success_action_status=200
        this.uploadData.callback=callback
        this.uploadData.signature=signature
      }else{
        return Promise.reject()
      }
    },
    handleUploadSuccess(response) {
      const { status,uri } = response
      const aliyunFileUrl = 'https://coin-exchange-imgs.oss-cn-beijing.aliyuncs.com/'
      if(status === "OK"){
        this.coinForm.img = aliyunFileUrl + uri
        console.log(this.coinForm.img)
      }
    }
  }
}
