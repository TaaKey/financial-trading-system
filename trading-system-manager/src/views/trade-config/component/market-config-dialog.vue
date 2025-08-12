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
      label-width="150px">

      <el-form-item label="Trading Area" prop="tradeAreaId">
        <el-select v-model="ruleForm.tradeAreaId" @change="changeTradeArea" class="form-input"
                   :disabled="dialogType==21">
          <el-option v-for="item in tradeAreaSelect"
                     :key="item.id"
                     :label="item.name"
                     :value="item.id"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Quote Currency" prop="buyCoinId">
        <el-select v-model="ruleForm.buyCoinId" class="form-input" :disabled="dialogType==2">
          <el-option v-for="item in coinidSelect"
                     :key="item.id"
                     :label="item.name"
                     :value="item.id"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Base Currency" prop="sellCoinId">
        <el-select v-model="ruleForm.sellCoinId" class="form-input" :disabled="dialogType==2">
          <el-option v-for="item in coinidSelect"
                     :key="item.id"
                     :label="item.name"
                     :value="item.id"></el-option>
        </el-select>
      </el-form-item>

      <el-form-item label="Opening Price" prop="openPrice">
        <el-input-number v-model="ruleForm.openPrice" class="form-input"></el-input-number>
      </el-form-item>

      <el-form-item label="Trading Cycle" prop="tradeWeekArray">
        <el-checkbox-group v-model="ruleForm.tradeWeekArray">
          <el-checkbox :label="item" v-for="item in tradeWeekData" :key="item.id"></el-checkbox>
        </el-checkbox-group>
      </el-form-item>

      <el-form-item label="Trading Time" prop="tradeTimeArray">
        <el-time-picker
          is-range
          v-model="ruleForm.tradeTimeArray"
          range-separator="to"
          start-placeholder="Start Time"
          end-placeholder="End Time"
          placeholder="Select Time Range">
        </el-time-picker>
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

      <el-form-item label="Buy Fee" prop="feeBuy">
        <el-input-number v-model="ruleForm.feeBuy">
        </el-input-number>
      </el-form-item>

      <el-form-item label="Sell Fee" prop="feeSell">
        <el-input-number v-model="ruleForm.feeSell">
        </el-input-number>
      </el-form-item>

      <el-form-item label="Price Decimal Places" prop="priceScale">
        <el-input-number v-model="ruleForm.priceScale"
                         :min="minPriceScale"
                         :max="maxPriceScale"
                         @change="changePriceScale">
        </el-input-number>
      </el-form-item>

      <el-form-item label="Merge Depth" prop="mergeDepthArray" v-if="this.marketType==1">
        <el-checkbox-group v-model="ruleForm.mergeDepthArray">
          <el-checkbox :label="item"
                       v-for="item in ruleForm.mergeDepthData"
                       :key="item.id"></el-checkbox>
        </el-checkbox-group>
      </el-form-item>

      <el-form-item label="Quantity Decimal Places" prop="numScale">
        <el-input-number v-model="ruleForm.numScale">
        </el-input-number>
      </el-form-item>

      <el-form-item label="Minimum Order" prop="numMin">
        <el-input-number v-model="ruleForm.numMin">
        </el-input-number>
      </el-form-item>

      <el-form-item label="Maximum Order" prop="numMax">
        <el-input-number v-model="ruleForm.numMax">
        </el-input-number>
      </el-form-item>

      <el-form-item :label="item.name"
                    :prop="item.props"
                    v-if="item.type!='string'"
                    :key="item.type"
                    v-for="item in otherFiels">
        <el-input-number v-model="ruleForm[item.props]">
        </el-input-number>
      </el-form-item>

      <el-form-item :label="item.name"
                    :prop="item.props"
                    v-if="item.type=='string'"
                    :key="item.type"
                    v-for="item in otherFiels">
        <el-input v-model="ruleForm[item.props]">
        </el-input>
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
  import {marketApi} from '@/api/coinConfigApi'
  import dialogMixin from '@/components/mixin/dialog-mixin'

  export default {
    mixins: [dialogMixin],
    props: [
      'marketType',
      'otherRules',
      'otherRuleForm',
      'otherFiels',
      'tradeAreaAPI',
      'buyCoinIdAPI',
      'coinidAPI',
    ],
    data() {
      return {
        dialogTitle: 'Create Market',
        minPriceScale: 0,
        maxPriceScale: 8,
        rules: {
          tradeAreaId: [
            {required: true, message: 'Please select a trading area'},
          ],
          buyCoinId: [
            {required: true, message: 'Please select a quote currency'},
          ],
          sellCoinId: [
            {required: true, message: 'Please select a base currency'},
          ],
          openPrice: [
            {required: true, message: 'Please enter the opening price'},
          ],
          tradeWeekArray: [
            {required: true, message: 'Please enter the trading cycle'},
          ],

          tradeTimeArray: [
            {required: true, message: 'Please enter the trading time'},
          ],
          sort: [
            {required: true, message: 'Please enter the sort'},
          ],
          status: [
            {required: true, message: 'Please select a status'},
          ],
          mergeDepthArray: [
            {required: true, message: 'Please select merge depths'},
            {validator: validateDepth, message: 'Please select 3 merge depths', trigger: blur}
          ],
          feeBuy: [
            {required: true, message: 'Please enter the buy fee'},
          ],

          feeSell: [
            {required: true, message: 'Please enter the sell fee'},
          ],
          priceScale: [
            {required: true, message: 'Please enter the price decimal places'},
          ],
          numScale: [
            {required: true, message: 'Please enter the quantity decimal places'},
          ],
          numMin: [
            {required: true, message: 'Please enter the minimum order'},
          ],
          numMax: [
            {required: true, message: 'Please enter the maximum order'},
          ],


        },
        ruleForm: {
          tradeAreaId: '',
          buyCoinId: '',
          sellCoinId: '',
          openPrice: '',
          tradeWeekArray: [],

          tradeTimeArray: '',
          sort: '',
          status: '',
          mergeDepthArray: [],
          mergeDepthData: [],
          feeBuy: '',

          feeSell: '',
          priceScale: '',
          numScale: '',
          numMin: '',
          numMax: '',
        }
      }
    },
    async mounted() {
      this.rules = {
        ...this.rules,
        ...this.otherRules,
      }
      this.ruleForm = {
        ...this.ruleForm,
        ...this.otherRuleForm,
      }

      if (this.marketType == 1) {
        const [tradeAreaSelect, coinidSelect] = await Promise.all([
          this.tradeAreaAPI(),
          this.coinidAPI()
        ]);
        this.tradeAreaSelect = tradeAreaSelect;
        this.coinidSelect = coinidSelect;
        this.minPriceScale = 2;
        this.maxPriceScale = 8;
      }
      else {
        const tradeAreaSelect = await this.tradeAreaAPI();
        this.tradeAreaSelect = tradeAreaSelect;
        this.minPriceScale = 0;
        this.maxPriceScale = 8;
        this.changeTradeArea();
      }
    },
    watch: {
      dialogType(val) {
        if (val === 1) {
          this.dialogTitle = "Create Market"
        } else {
          this.dialogTitle = "Edit Market"
        }
      }
    },
    methods: {
      editCallback(row) {
        if (this.marketType == 2) {
          this.changeTradeArea();
        }
      },
      // Trade Area Change
      async changeTradeArea() {
        if (this.marketType == 1 || !this.ruleForm.tradeAreaId) {
          return;
        }
        const tradeId = this.ruleForm.tradeAreaId;
        const coinidSelect = await this.coinidAPI(tradeId);
        this.coinidSelect = coinidSelect;
      },
      // 价格小数位数 change 事件
      changePriceScale(val) {
        const data = selectOption.mergeDepthData;
        this.ruleForm.mergeDepthData = selectOption.createMergeDepthData(val, data);
      },
      // 获取请求的 data
      getRequestData() {
        const {tradeTimeArray, tradeWeekArray, mergeDepthArray} = this.ruleForm;
        const mergeDepthData = selectOption.mergeDepthData;
        const converToTimeStr = (date) => {
          const hours = date.getHours();
          const mins = date.getMinutes();
          const add0 = (i) => {
            return i < 10 ? `0${i}` : i;
          }
          return `${add0(hours)}:${add0(mins)}`;
        }

        const data = {
          ...this.ruleForm,
          pointValue: `0.${'0'.repeat(this.ruleForm.priceScale - 1)}1`,
          tradeWeek: tradeWeekArray.map(item => (this.tradeWeekData.indexOf(item) + 1)).join(','),
          tradeTime: `${converToTimeStr(tradeTimeArray[0])}-${converToTimeStr(tradeTimeArray[1])}`,
          mergeDepth: mergeDepthArray.map(item => (mergeDepthData.indexOf(item))).join(','),
        }

        delete data.mergeDepthData;
        delete data.mergeDepthArray;
        delete data.tradeTimeArray;
        delete data.tradeWeekArray;
        return data;
      },
      createCallback() {
        return marketApi.addMarket(this.getRequestData())
      },
      updateCallback() {
        return marketApi.editMarket(this.getRequestData())
      },

    }
  }
</script>

<style scoped>

</style>