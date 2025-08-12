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
  import marketConfig from './component/base-market-config.vue';
  import {marketApi} from "@/api/coinConfigApi";

  export default {
    components: {marketConfig},
    data() {
      return {
        // Market type, 1: Spot, 2: Innovation
        marketType: 1,
        // List API
        searchListAPI: marketApi.getCoinMarketList,
        // Trade area API
        tradeAreaSelectAPI: marketApi.getTradeAreaAll,
        // Market name API
        coinSelectAPI: marketApi.getMarketAll,
        // Quotation currency/base currency
        coinidAPI: marketApi.getCoinAll,
        // Editable fields
        otherFiels: [
          {
            props: 'tradeMin',
            name: 'Minimum trade amount'
          },
          {
            props: 'tradeMax',
            name: 'Maximum trade amount'
          },
        ],
        otherRules: {
          tradeMin: [
            {required: true, message: 'Please enter the minimum trade amount'},
          ],
          tradeMax: [
            {required: true, message: 'Please enter the maximum trade amount'},
          ],
        },
        otherRuleForm: {
          tradeMin: '',
          tradeMax: '',
        }
      }
    }
  }
</script>