<template>
  <market-config
    :marketType="marketType"
    :searchListAPI="searchListAPI"
    :tradeAreaSelectAPI="tradeAreaSelectAPI"
    :coinSelectAPI="coinSelectAPI"
    :otherRules="otherRules"
    :otherRuleForm="otherRuleForm"
    :otherFiels="otherFiels"
    :coinidAPI="coinidAPI"
  />
</template>
<script>
  import marketConfig from '../trade-config/component/base-market-config.vue';
  import {forexConfigApi} from "@/api/coinConfigApi";

  export default {
    components: {marketConfig},
    data() {
      return {
        // Market Type, 1: Spot, 2: Innovation
        marketType: 2,
        // List API
        searchListAPI: forexConfigApi.getCoinMarketList,
        // Trading Area API
        tradeAreaSelectAPI: forexConfigApi.getTradeAreaAll,
        // Market Name API
        coinSelectAPI: forexConfigApi.getMarketAll,
        // Quote Currency/Base Currency
        coinidAPI: forexConfigApi.getCoinById,
        // Modifiable Fields
        otherFiels: [
          {
            props: 'contractUnit',
            name: 'Contract Unit'
          },
          {
            props: 'marginRate',
            name: 'Margin Rate'
          },
          {
            type: 'string',
            props: 'fxcmSymbol',
            name: 'FXCM API Trading Pair'
          },
          {
            type: 'string',
            props: 'yahooSymbol',
            name: 'Yahoo API Trading Pair'
          },
          {
            type: 'string',
            props: 'aliyunSymbol',
            name: 'Aliyun API Trading Pair'
          },
        ],
        otherRules: {
          contractUnit: [
            {required: true, message: 'Please enter the contract unit'},
          ],
          marginRate: [
            {required: true, message: 'Please enter the margin rate'},
          ],
          fxcmSymbol: [
            {required: true, message: 'Please enter the FXCM API trading pair'},
          ],
          yahooSymbol: [
            {required: true, message: 'Please enter the Yahoo API trading pair'},
          ],
          aliyunSymbol: [
            {required: true, message: 'Please enter the Aliyun API trading pair'},
          ],
        },
        otherRuleForm: {
          contractUnit:'',
          marginRate: '',
          fxcmSymbol: '',
          yahooSymbol: '',
          aliyunSymbol: '',
        }
      }
    }
  }
</script>
