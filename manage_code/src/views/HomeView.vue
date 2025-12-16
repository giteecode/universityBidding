<template>
  <div class="home_view">
    <div class="projectTitle">欢迎使用 {{ projectName }}</div>
    <div class="count_list">
      <el-collapse-transition v-if="btnAuth('kaibiaohuiyi', '首页总数')">
        <el-card
          v-show="countTypeList.closekaibiaohuiyiCountType"
          class="card_view count-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">开标会议</div>
              <div class="card_head_right">
                <el-icon
                  @click="countTypeClick('hiddenkaibiaohuiyiCountType')"
                  class="showIcons"
                  :class="
                    countTypeList.hiddenkaibiaohuiyiCountType
                      ? 'showIcons1'
                      : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="countTypeClick('closekaibiaohuiyiCountType')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenkaibiaohuiyiCountType"
            >
              <div class="count_title">开标会议总数</div>
              <div class="count_num">{{ kaibiaohuiyiCount }}</div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('zhaobiaopingbiao', '首页总数')">
        <el-card
          v-show="countTypeList.closezhaobiaopingbiaoCountType"
          class="card_view count-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">招标评标</div>
              <div class="card_head_right">
                <el-icon
                  @click="countTypeClick('hiddenzhaobiaopingbiaoCountType')"
                  class="showIcons"
                  :class="
                    countTypeList.hiddenzhaobiaopingbiaoCountType
                      ? 'showIcons1'
                      : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="countTypeClick('closezhaobiaopingbiaoCountType')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="count_item"
              v-show="countTypeList.hiddenzhaobiaopingbiaoCountType"
            >
              <div class="count_title">招标评标总数</div>
              <div class="count_num">{{ zhaobiaopingbiaoCount }}</div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
    </div>
    <div class="card_list">
      <el-collapse-transition v-if="btnAuth('kaibiaohuiyi', '首页统计')">
        <el-card
          v-show="cardTypeList.closekaibiaohuiyiChartType1"
          class="card_view chart-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">开标会议</div>
              <div class="card_head_right">
                <el-icon
                  @click="cardTypeClick('hiddenkaibiaohuiyiChartType1')"
                  class="showIcons"
                  :class="
                    cardTypeList.hiddenkaibiaohuiyiChartType1
                      ? 'showIcons1'
                      : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="cardTypeClick('closekaibiaohuiyiChartType1')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddenkaibiaohuiyiChartType1"
            >
              <div
                id="kaibiaohuiyitoubiaobaojiaEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
      <el-collapse-transition v-if="btnAuth('zhaobiaopingbiao', '首页统计')">
        <el-card
          v-show="cardTypeList.closezhaobiaopingbiaoChartType1"
          class="card_view chart-item"
        >
          <template #header>
            <div class="index_card_head">
              <div class="card_head_title">招标评标</div>
              <div class="card_head_right">
                <el-icon
                  @click="cardTypeClick('hiddenzhaobiaopingbiaoChartType1')"
                  class="showIcons"
                  :class="
                    cardTypeList.hiddenzhaobiaopingbiaoChartType1
                      ? 'showIcons1'
                      : ''
                  "
                >
                  <ArrowUpBold />
                </el-icon>
                <el-icon
                  @click="cardTypeClick('closezhaobiaopingbiaoChartType1')"
                  class="closeIcons"
                >
                  <CloseBold />
                </el-icon>
              </div>
            </div>
          </template>
          <el-collapse-transition>
            <div
              class="card_item"
              v-show="cardTypeList.hiddenzhaobiaopingbiaoChartType1"
            >
              <div
                id="zhaobiaopingbiaopingbiaojieguoEchart1"
                class="Echart"
                style="width: 100%; height: 400px"
              ></div>
            </div>
          </el-collapse-transition>
        </el-card>
      </el-collapse-transition>
    </div>
  </div>
</template>

<script setup>
import { inject, nextTick, ref, getCurrentInstance } from 'vue'
const context = getCurrentInstance()?.appContext.config.globalProperties
const projectName = context.$project.projectName
const countTypeList = ref({})
const getCountList = () => {
  countTypeList.value.closekaibiaohuiyiCountType = true
  countTypeList.value.hiddenkaibiaohuiyiCountType = true
  if (btnAuth('kaibiaohuiyi', '首页总数')) {
    getkaibiaohuiyiCount()
  }
  countTypeList.value.closezhaobiaopingbiaoCountType = true
  countTypeList.value.hiddenzhaobiaopingbiaoCountType = true
  if (btnAuth('zhaobiaopingbiao', '首页总数')) {
    getzhaobiaopingbiaoCount()
  }
}
const kaibiaohuiyiCount = ref(0)
const getkaibiaohuiyiCount = () => {
  context
    ?.$http({
      url: 'kaibiaohuiyi/count',
      method: 'get',
    })
    .then((res) => {
      kaibiaohuiyiCount.value = res.data.data
    })
}
const zhaobiaopingbiaoCount = ref(0)
const getzhaobiaopingbiaoCount = () => {
  context
    ?.$http({
      url: 'zhaobiaopingbiao/count',
      method: 'get',
    })
    .then((res) => {
      zhaobiaopingbiaoCount.value = res.data.data
    })
}
const countTypeClick = (e) => {
  countTypeList.value[e] = !countTypeList.value[e]
}
//权限验证
const btnAuth = (e, a) => {
  return context?.$toolUtil.isAuth(e, a)
}
let echarts = inject('echarts')
const cardTypeClick = (e) => {
  cardTypeList.value[e] = !cardTypeList.value[e]
  setTimeout(() => {
    getCardList()
  }, 1000)
}
const cardTypeList = ref({
  closekaibiaohuiyiChartType1: true,
  hiddenkaibiaohuiyiChartType1: true,
  closezhaobiaopingbiaoChartType1: true,
  hiddenzhaobiaopingbiaoChartType1: true,
})
const getCardList = () => {
  if (btnAuth('kaibiaohuiyi', '首页统计')) {
    getkaibiaohuiyiChart1()
  }
  if (btnAuth('zhaobiaopingbiao', '首页统计')) {
    getzhaobiaopingbiaoChart1()
  }
}
import '@/assets/js/echarts-theme'
const getkaibiaohuiyiChart1 = () => {
  nextTick(() => {
    var toubiaobaojiaEchart1 = echarts.init(
      document.getElementById('kaibiaohuiyitoubiaobaojiaEchart1'),
      'theme'
    )
    context
      ?.$http({
        url: `kaibiaohuiyi/value/xiangmumingcheng/toubiaobaojia?order=desc`,
        method: 'get',
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].xiangmumingcheng)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].xiangmumingcheng,
          })
        }
        var option = {}
        option = {
          title: {
            text: '招标金额',
            left: 'center',
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c}',
          },
          xAxis: {
            data: xAxis,
            type: 'category',
            axisLabel: {
              interval: 0,
              rotate: 30,
            },
          },
          yAxis: {
            type: 'value',
            minInterval: 1,
          },
          series: {
            data: yAxis,
            type: 'line',
          },
        }
        Object.assign(option.series, { smooth: true })
        toubiaobaojiaEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        toubiaobaojiaEchart1.setOption(option)
        //根据窗口的大小变动图表
        toubiaobaojiaEchart1.resize()
      })
  })
}
const getzhaobiaopingbiaoChart1 = () => {
  nextTick(() => {
    var pingbiaojieguoEchart1 = echarts.init(
      document.getElementById('zhaobiaopingbiaopingbiaojieguoEchart1'),
      'theme'
    )
    context
      ?.$http({
        url: 'zhaobiaopingbiao/group/pingbiaojieguo',
        method: 'get',
      })
      .then((obj) => {
        let res = obj.data.data
        let xAxis = []
        let yAxis = []
        let dataList = []
        for (let i = 0; i < res.length; i++) {
          xAxis.push(res[i].pingbiaojieguo)
          yAxis.push(parseFloat(res[i].total))
          dataList.push({
            value: parseFloat(res[i].total),
            name: res[i].pingbiaojieguo,
          })
        }
        var option = {}
        option = {
          title: {
            text: '评标结果',
            left: 'center',
          },
          legend: {
            orient: 'vertical',
            left: 'left',
          },
          tooltip: {
            trigger: 'item',
            formatter: '{b} : {c} ({d}%)',
          },
          series: [
            {
              left: '30%',
              type: 'pie',
              radius: '55%',
              center: ['50%', '60%'],
              data: dataList,
              emphasis: {
                itemStyle: {
                  shadowBlur: 10,
                  shadowOffsetX: 0,
                  shadowColor: 'rgba(0, 0, 0, 0.5)',
                },
              },
            },
          ],
        }
        pingbiaojieguoEchart1.clear()
        // 使用刚指定的配置项和数据显示图表。
        pingbiaojieguoEchart1.setOption(option)
        //根据窗口的大小变动图表
        pingbiaojieguoEchart1.resize()
      })
  })
}

const init = () => {
  getCountList()
  getCardList()
}
init()
</script>
<style lang="scss" scoped>
// 首页盒子
.home_view {
  background-image: url('http://localhost:8080/universityBidding/file/60616291f70642f1aba356139f3fc2db.webp') !important;
}
.home_view .projectTitle {
}

.showIcons {
  transition: transform 0.3s;
  margin-right: 10px;
}

.showIcons1 {
  transform: rotate(-180deg);
}

// 总数盒子
.count_list {
  // 总数card
  .card_view {
    // card头部
    .el-card__header {
      // 头部盒子
      .index_card_head {
        // 标题
        .card_head_title {
        }
        // 按钮盒子
        .card_head_right {
          // 按钮
          .el-icon {
          }
        }
      }
    }
    // body
    .el-card__body {
      // body盒子
      .count_item {
        // 总数标题
        .count_title {
        }
        // 总数数字
        .count_num {
        }
      }
    }
  }
}

// 统计图盒子
.card_list {
  // 统计图card
  .card_view {
    // 头部
    .el-card__header {
      // 头部盒子
      .index_card_head {
        // 标题
        .card_head_title {
        }
        // 按钮盒子
        .card_head_right {
          // 按钮
          .el-icon {
          }
        }
      }
    }
    // body
    .el-card__body {
      // body盒子
      .card_item {
      }
    }
  }
}
</style>
<style>
/*总盒子*/
.home_view {
  width: 100%;
  margin: 0 auto;
  padding: 20px 40px 20px 40px;
  height: auto;
  min-height: 100vh;
  background: url(http://localhost:8080/universityBidding/file/226db5213b844e3785e554748e4d09fe.png)
    no-repeat center top / cover !important;
  border-radius: 0px;
  display: flex;
  flex-wrap: wrap;
  align-items: flex-start;
}
.home_view .projectTitle {
  width: 100%;
  font-size: 28px;
  font-weight: bold;
  padding: 40px 0px 20px;
  height: auto;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0px 0px 20px;
  color: #d3623d;
}

/*总数*/
/*总盒子*/
.home_view .count_list {
  width: calc(100% - 20px);
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  padding: 20px 0 0px;
  align-items: flex-start;
  background: #fff;
  margin: 0 auto 20px;
}
/*卡片盒子*/
.home_view .count_list .card_view {
  width: calc(25% - 40px);
  height: auto;
  margin: 0px 20px 20px;
  box-sizing: border-box;
  border: 2px solid #d3623d;
  border-radius: 0px;
  background: url(http://localhost:8080/universityBidding/file/2626fb5752f24b44bb1d33bdc9100b99.png)
      no-repeat right top,
    #fff;
  padding: 5px 20px;
  flex: 1;
  box-shadow: none;
}

/*head 总盒子*/
.home_view .count_list .card_view .el-card__header {
  width: 100%;
  border: 0px solid rgb(238, 238, 238);
  display: none;
}
/*item*/
.home_view .count_list .card_view .el-card__header .index_card_head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  height: 10px;
}
/*标题*/
.home_view
  .count_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_title {
  font-size: 14px;
  color: rgb(51, 51, 51);
}
/*按钮盒子*/
.home_view
  .count_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_right {
  display: flex;
  align-items: center;
}
/*按钮*/
.home_view
  .count_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_right
  .showIcons {
  color: rgb(102, 102, 102);
  font-size: 20px;
  cursor: pointer;
}
/*body 总盒子*/
.home_view .count_list .card_view .el-card__body {
  padding: 0px;
  background: none;
}
/*item*/
.home_view .count_list .card_view .el-card__body .count_item {
  padding: 10px;
  text-align: left;
  display: flex;
  align-items: flex-start;
  justify-content: flex-start;
  flex-direction: column;
}
/*标题*/
.home_view .count_list .card_view .el-card__body .count_item .count_title {
  font-size: 18px;
  color: rgb(33, 33, 33);
  line-height: 1.5;
  display: inline-block;
  margin: 0px 0px 0px 0px;
  font-weight: 500;
  order: 2;
}
/*数字*/
.home_view .count_list .card_view .el-card__body .count_item .count_num {
  font-size: 32px;
  color: #000;
  line-height: 1.5;
  display: inline-block;
  font-weight: 500;
}

/*图表*/
/*总盒子*/
.home_view .card_list {
  width: 100%;
  display: flex;
  flex-wrap: wrap;
  padding: 0px 0px 20px;
  align-items: flex-start;
  order: 11;
}
/*卡片 总盒子*/
.home_view .card_list .card_view {
  width: calc(33.33% - 20px);
  height: auto;
  margin: 0px 10px 30px;
  box-sizing: border-box;
  border-radius: 0px;
  padding: 20px 10px 10px;
  box-shadow: none;
  border: 0px solid #ddd;
  background: #fff;
}

/*head 总盒子*/
.home_view .card_list .card_view .el-card__header {
  width: 100%;
  border: 0px solid rgb(238, 238, 238);
  background: rgb(255, 255, 255);
  display: none;
}
/*item*/
.home_view .card_list .card_view .el-card__header .index_card_head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  width: 100%;
  height: 10px;
}
/*标题*/
.home_view
  .card_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_title {
}
/*按钮盒子*/
.home_view
  .card_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_right {
  display: none;
}
/*按钮*/
.home_view
  .card_list
  .card_view
  .el-card__header
  .index_card_head
  .card_head_right
  .showIcons {
  color: rgb(238, 238, 238);
  font-size: 20px;
  cursor: pointer;
}

/*body 总盒子*/
.home_view .card_list .card_view .el-card__body {
  padding: 0px;
  background: rgb(255, 255, 255);
}
.home_view .card_list .card_view .el-card__body .card_item {
  padding: 0px;
  text-align: center;
}
.home-calendar {
  border: 0px solid rgb(218, 218, 218);
  box-shadow: rgba(0, 0, 0, 0.1) 0px 0px 0px;
  margin: 0px auto 30px;
  border-radius: 0px;
  color: rgb(102, 102, 102);
  background: #fff;
  width: calc(100% - 20px);
  font-size: inherit;
  height: auto;
  padding: 0 0 15px;
  order: 2;
  border-width: 0px;
  border-style: solid;
  border-color: #ffc77f50;
}
.home-calendar .header {
  padding: 17px 40px;
  flex-wrap: wrap;
  background: #d3623d;
  display: flex;
  width: 100%;
  justify-content: space-between;
  height: auto;
}
.home-calendar .header .btn {
  cursor: pointer;
  border: 0px solid rgb(153, 153, 153);
  padding: 0px 0px 0px 12px;
  align-items: center;
  color: #fff;
  border-radius: 4px;
  display: flex;
  width: auto;
  font-size: 16px;
  justify-content: center;
}
.home-calendar .header .title {
  padding: 0px 10px;
  font-size: 24px;
  align-items: center;
  justify-content: center;
  display: flex;
  color: #fff;
}
.home-calendar table {
  width: 100%;
  padding: 0px 0px 0px;
  height: auto;
}
.home-calendar tbody,
thead {
  width: 100%;
}
.home-calendar tr {
  width: 100%;
  align-items: center;
  justify-content: center;
  display: flex;
}
.home-calendar th {
  align-items: center;
  flex: 1;
  display: flex;
  line-height: 50px;
  justify-content: center;
}
.home-calendar td {
  cursor: pointer;
  padding: 6px 12px 6px;
  flex: 1;
  display: flex;
  justify-content: center;
  text-align: center;
}
.home-calendar td.today .text {
  width: 80%;
  height: 80%;
  padding: 5px 0;
  background: #d3623d !important;
  color: #fff;
  border-radius: 0px;
}
.home-calendar td.festival .text {
  width: 80%;
  height: 80%;
  padding: 5px 0;
  background: #d3623d20;
  border-radius: 0px;
}
</style>
