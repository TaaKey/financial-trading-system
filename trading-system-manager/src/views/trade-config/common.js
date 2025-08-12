export const selectOption = {
  // 类型
  type: {
    'xnb': 'CNY',
    'default': 'Bitcoin Series',
    'eth': 'Ethereum',
    'ethToken': 'Ethereum Token'
  },
  // 钱包类型
  wallet_type: {
    'rgb': 'Subscription Coin',
    'qbb': 'Wallet Coin'
  },
  // 状态
  status: {
    0: 'Disabled',
    1: 'Enabled',
  },
  //是否自动打币
  isAuto:{
    0: "Automatic Transfer",
    1: "Manual Transfer"
  },
  // 充值状态
  rechargeFlag: {
    0: 'Off',
    1: 'On',
  },
  // 提现状态
  withdrawFlag: {
    0: 'Off',
    1: 'On',
  },
  // 钱包归集地址状态
  adminAddressStatus: {
    1: 'Consolidation',
    2: 'Transfer',
    3: 'Fee',
    4: 'Recharge'
  },
  // 合并深度
  mergeDepth: {
    0.01: 0.01,
    0.001: 0.001,
    0.0001: 0.0001,
  },
  tradeWeekData: ['Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday', 'Sunday'],
  mergeDepthData: ["1", "0.1", "0.01", "0.001", "0.0001", "0.00001", "0.000001", "0.0000001", "0.00000001", "0.000000001"],
  createMergeDepthData: (scale = 0, mergeDepthData) => {
    const result = [];
    let all = parseInt(scale) + 1;
    for (let i = 0; i < all; i++) {
      result[i] = mergeDepthData[i];
    }
    return result;
  }
}