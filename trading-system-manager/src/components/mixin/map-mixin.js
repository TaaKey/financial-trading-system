import { datePickerOptions } from '@/utils/elementUtil'
import { formUtils } from '@/utils/formUtil'
import { commonApi } from '@/api/commonApi'

/**
 * 全局key-value映射
 */
export default {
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
    statusFilter(status) {
      const statusMap = {
        0: 'Error Status',
        1: 'Enabled',
        2: 'Disabled',
        true: 'Enabled',
        false: 'Disabled'
      }
      return statusMap[status]
    },
    resourceTypeFilter(type) {
      const statusMap = {
        1: 'Main Banner',
        2: 'Small Banner'
      }
      return statusMap[type]
    },
    // Field Off-Exchange Trading Recharge Audit Recharge Source Type alipay, Alipay; cai1pay, Cai1Pay; bank, UnionPay;
    rechargeTypeFilter(type) {
      const rechargeType = {
        linepay: 'Online Recharge',
        alipay: 'Alipay',
        cai1pay: 'Cai1Pay',
        bank: 'UnionPay'
      }
      return rechargeType[type]
    },
    // Field Off-Exchange Trading Recharge Audit Status 0-Pending Review; 1-Approved; 2-Rejected; 3-Recharge Successful;
    rechargeStatusFilter(type) {
      const rechargeStatus = {
        0: 'Pending Review',
        1: 'Approved',
        2: 'Rejected',
        3: 'Recharge Successful'
      }
      return rechargeStatus[type]
    },
    // Field Off-Exchange Trading Withdrawal Audit Status 0-Pending Review; 1-Approved; 2-Rejected; 3-Withdrawal Successful;
    withdrawStatusFilter(type) {
      const withDrawStatus = {
        0: 'Pending Review',
        1: 'Approved',
        2: 'Rejected',
        3: 'Withdrawal Successful'
      }
      return withDrawStatus[type]
    },
    // Field Off-Exchange Trading Recharge Audit Recharge Source Type alipay, Alipay; cai1pay, Cai1Pay; bank, UnionPay;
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
    // Field Virtual Coin Withdrawal Management List Status 0-Under Review; 1-Approved; 2-Rejected; 3-Withdrawal Successful; 4: Revoked; 5-Transferring;
    coninWithdrawTypeFilter(type) {
      const coninWithdrawType = {
        0: 'Under Review',
        1: 'Approved',
        2: 'Rejected',
        3: 'Withdrawal Successful',
        4: 'Revoked',
        5: 'Transferring',
      }
      return coninWithdrawType[type]
    },
    // Field Funds Flow List Direction Type 1 Credit; 2 Debit;
    accountFlowDirectionFilter(type) {
      const accountFlowDirection = {
        1: 'Credit',
        2: 'Debit',
      }
      return accountFlowDirection[type]
    },
    // Field Spot Trading List Status 0-Uncompleted; 1-Completed; 2-Canceled; 4-Abnormal Order;
    entrustManagerListStatusFilter(type) {
      const map = {
        0: 'Uncompleted',
        1: 'Completed',
        2: 'Canceled',
        4: 'Abnormal Order',
      }
      return map[type]
    },
    // Field Spot Trading List Trade Type 1-Buy; 2-Sell;
    entrustManagerListTradtypeFilter(type) {
      const map = {
        1: 'Buy',
        2: 'Sell',
      }
      return map[type]
    },
    // Field Innovation Trading List Price Type (1 Market Price; 2 Limit Price)
    invovateListFilter(type) {
      const map = {
        1: 'Market Price',
        2: 'Limit Price',
      }
      return map[type]
    },
    // Field Innovation Trading List Order Type 1-Open Position; 2-Close Position;
    invovateOrderTypeFilter(type) {
      const map = {
        1: 'Open Position',
        2: 'Close Position',
      }
      return map[type]
    },
  },
  data() {
    return {}
  },
  methods: {

  }
}
