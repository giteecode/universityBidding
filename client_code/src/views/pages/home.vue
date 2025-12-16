<template>
  <div>
    <div class="home_box">
      <!-- 招标信息推荐 -->
      <div class="recomList_view">
        <div class="recomList_title">
          <span>招标信息推荐</span>
        </div>
        <div class="recommendList">
          <div
            class="item"
            v-for="(item, index) in zhaobiaoxinxiRecomList"
            :key="index"
            @click="detailClick('zhaobiaoxinxi', item.id)"
          >
            <div class="img-box">
              <img
                v-if="isHttp(item.tupian)"
                :src="item.tupian.split(',')[0]"
                alt=""
              />
              <img
                v-else
                :src="
                  item.tupian ? $config.url + item.tupian.split(',')[0] : ''
                "
                alt=""
              />
            </div>
            <div class="content-box">
              <div class="title">项目名称：{{ item.xiangmumingcheng }}</div>
              <div class="title">招标项目：{{ item.zhaobiaoxiangmu }}</div>
              <div class="statistic">
                <div class="collect">
                  <span class="iconfont icon-likeline4"></span>
                  <div class="num">{{ item.storeupNumber }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="recommend_more_view" @click="moreClick('zhaobiaoxinxi')">
          <span class="recommend_more_text">查看更多 +</span>
        </div>
      </div>
      <!-- 开标会议推荐 -->
      <div class="recomList_view">
        <div class="recomList_title">
          <span>开标会议推荐</span>
        </div>
        <div class="recommendList">
          <div
            class="item"
            v-for="(item, index) in kaibiaohuiyiRecomList"
            :key="index"
            @click="detailClick('kaibiaohuiyi', item.id)"
          >
            <div class="img-box">
              <img
                v-if="isHttp(item.tupian)"
                :src="item.tupian.split(',')[0]"
                alt=""
              />
              <img
                v-else
                :src="
                  item.tupian ? $config.url + item.tupian.split(',')[0] : ''
                "
                alt=""
              />
            </div>
            <div class="content-box">
              <div class="title">项目名称：{{ item.xiangmumingcheng }}</div>
              <div class="title">
                {{ item.toubiaobaojia }}
              </div>
              <div class="title">技术方案：{{ item.jishufangan }}</div>
              <div class="statistic">
                <div class="collect">
                  <span class="iconfont icon-likeline4"></span>
                  <div class="num">{{ item.storeupNumber }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>
        <div class="recommend_more_view" @click="moreClick('kaibiaohuiyi')">
          <span class="recommend_more_text">查看更多 +</span>
        </div>
      </div>
      <!-- 招标资讯 -->
      <div class="newsList_view">
        <div class="ntitle">
          <div class="n2">NEWS INFORMATION</div>
          <div class="n1">招标资讯</div>
        </div>

        <div class="nlist">
          <ul>
            <li
              v-for="(item, index) in newsList"
              :key="index"
              @click="newsDetailClick(item)"
            >
              <div class="tim">
                <div class="t1">{{ moment(item.addtime).format('DD') }}</div>
                <div class="t2">
                  {{ moment(item.addtime).format('YYYY-MM-DD') }}
                </div>
              </div>

              <div class="infobox">
                <div class="nam">{{ item.title }}</div>
                <div class="info">{{ item.introduction }}</div>
              </div>

              <div v-if="index == 0" class="imgbox">
                <img :src="item.imgUrl" />
              </div>
            </li>
          </ul>
        </div>

        <div class="nmore" @click="moreClick('news')" style="cursor: pointer">
          查看更多 +
        </div>
      </div>
    </div>
    <formModel ref="newsFormModelRef"></formModel>
  </div>
</template>

<script setup>
import { ref, getCurrentInstance } from 'vue'
import moment from 'moment'
import { useRouter } from 'vue-router'
const context = getCurrentInstance()?.appContext.config.globalProperties
const router = useRouter()
//招标信息推荐
const zhaobiaoxinxiRecomList = ref([])
const getzhaobiaoxinxiRecomList = () => {
  let autoSortUrl = 'zhaobiaoxinxi/autoSort'
  let params = {
    page: 1,
    limit: 4,
  }
  context
    ?.$http({
      url: autoSortUrl,
      method: 'get',
      params: params,
    })
    .then((res) => {
      zhaobiaoxinxiRecomList.value = res.data.data.list
      zhaobiaoxinxiRecomList.value.forEach((item) => {
        if (!isHttp(item.tupian)) {
          item.imgUrls = item.tupian
            .split(',')
            .map((item) => context.$config.url + item)
        }
      })
    })
}
//开标会议推荐
const kaibiaohuiyiRecomList = ref([])
const getkaibiaohuiyiRecomList = () => {
  let autoSortUrl = 'kaibiaohuiyi/autoSort'
  let params = {
    page: 1,
    limit: 4,
  }
  context
    ?.$http({
      url: autoSortUrl,
      method: 'get',
      params: params,
    })
    .then((res) => {
      kaibiaohuiyiRecomList.value = res.data.data.list
      kaibiaohuiyiRecomList.value.forEach((item) => {
        if (!isHttp(item.tupian)) {
          item.imgUrls = item.tupian
            .split(',')
            .map((item) => context.$config.url + item)
        }
      })
    })
}
//招标资讯弹窗
import formModel from './news/formModel'
const newsFormModelRef = ref(null)
//招标资讯
const newsList = ref([])
const getNewsList = () => {
  context
    ?.$http({
      url: 'news/list',
      method: 'get',
      params: {
        page: 1,
        limit: 4,
        sort: 'id',
        order: 'desc',
      },
    })
    .then((res) => {
      newsList.value = res.data.data.list
      newsList.value.forEach((item) => {
        if (!isHttp(item.picture)) {
          item.imgUrl = context.$config.url + item.picture.split(',')[0]
        }
      })
    })
}
const newsDetailClick = (item) => {
  if (item && item.id) {
    newsFormModelRef.value.init(item.id)
  }
}
//判断图片链接是否带http
const isHttp = (str) => {
  return str && str.substr(0, 4) == 'http'
}
//跳转详情
const detailClick = (table, id) => {
  router.push(`/index/${table}Detail?id=${id}`)
}
const moreClick = (table) => {
  router.push(`/index/${table}List`)
}
const init = () => {
  //招标信息推荐
  getzhaobiaoxinxiRecomList()
  //开标会议推荐
  getkaibiaohuiyiRecomList()
  //招标资讯
  getNewsList()
}
init()
</script>

<style lang="scss">
.home_box {
}

// 推荐
.recomList_view {
  .recomList_title {
  }
  // list
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1.05) skew(0deg, 0deg)
      translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .recommend_more_view {
    cursor: pointer;
    top: 60px;
    position: absolute;
    right: calc((100% - 1180px) / 2);
    .recommend_more_text {
    }
  }
}
// 推荐
// 新闻资讯
.newsList_view {
  .newsList_title {
  }
  // list
  .news_list_one {
    display: flex;
    flex-wrap: wrap;
    .news_item {
      box-shadow: 0 4px 6px rgba(0, 0, 0, 0.3);
      margin: 0 10px 10px;
      background: #fff;
      display: flex;
      width: calc(33% - 20px);
      align-items: center;
      .news_img_box {
        width: 40%;
        font-size: 0;
        .news_img {
          object-fit: cover;
          width: 100%;
          height: 200px;
        }
      }
      .news_content {
        margin: 0 0 0 20px;
        width: calc(60% - 20px);
        .news_title {
          font-weight: bold;
          font-size: 20px;
        }
        .news_text {
          font-size: 14px;
          line-height: 1.5;
        }
        .news_time {
          color: #999;
          width: 100%;
          text-align: right;
        }
      }
    }
  }
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .news_more_view {
    .news_more_text {
    }
    .el-icon {
    }
  }
}
// 新闻资讯
// 首页展示
.homeList_view {
  .homeList_title {
  }
  // list
  // list
  // animation
  .animation_box {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  .animation_box img {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    z-index: initial;
  }
  .animation_box img:hover {
    transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
    -webkit-perspective: 1000px;
    perspective: 1000px;
    transition: 0.3s;
  }
  // animation
  // 更多
  .homeList_more_view {
    cursor: pointer;
    top: 60px;
    position: absolute;
    right: calc((100% - 1200px) / 2);
    .homeList_more_text {
    }
  }
}
// 首页展示
</style>
<style lang="scss">
.home_box {
  width: 100%;
  margin: 0px auto;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
}
.home_box .appendBox1 {
  width: 100%;
  height: 299px;
  background: url(http://localhost:8080/universityBidding/file/708c7343aeeb4d728265133426b664a4.jpg)
    no-repeat center top / 100% 100%;
  order: 5;
}
/* 总盒子 */
.recomList_view {
  width: 100%;
  margin: 0;
  padding: 20px 0 50px;
  background: url() fixed no-repeat center top / cover, #fff;
  overflow: hidden;
  position: relative;
  order: 1;
  display: block;
}
/* 标题 */
.recomList_view .recomList_title {
  width: 1200px;
  margin: 30px auto;
  background: none;
  text-align: center;
  padding: 0 0 20px;
  font-size: 22px;
  color: #333;
}
/* 分类 */
.recomList_view .categoryList {
  display: none;
  flex-wrap: wrap;
}
.recomList_view .categoryList .item {
}

/* 样式七 总盒子 */
.recomList_view .recommendList {
  width: 1200px;
  margin: 0 auto;
  display: flex;
  flex-wrap: wrap;
  justify-content: space-between;
  margin: 0px auto;
}
.recomList_view .recommendList .item {
  width: 250px;
  margin: 0px 10px 20px;
  background: none;
  cursor: pointer;
  height: 250px;
  overflow: hidden;
  position: relative;
}
.recomList_view .recommendList .item .img-box {
  width: 100%;
  height: 100%;
  overflow: hidden;
  margin: 0px auto 5px;
  text-align: center;
}
.recomList_view .recommendList .item .img-box img {
  width: 100%;
  height: 100%;
  border-radius: 100%;
  object-fit: cover;
  margin: 0 auto;
}
.recomList_view .recommendList .item .content-box {
  cursor: pointer;
  overflow: hidden;
  transition: 0.3s;
  position: absolute;
  left: 50%;
  top: 50%;
  width: 0;
  height: 0;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: center;
  flex-direction: column;
  background: none;
}
.recomList_view .recommendList .item:hover .content-box {
  padding: 0px;
  left: 0;
  top: 0;
  width: 100%;
  height: 100%;
  border-radius: 100%;
  background: rgba(0, 0, 0, 0.3);
}

.recomList_view .recommendList .item .content-box .title {
  width: 100%;
  line-height: 24px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
  text-align: center;
}
.recomList_view .recommendList .item:hover .content-box .title {
  color: #fff;
}
.recomList_view .recommendList .item .content-box .price {
  width: 100%;
  text-align: center;
  color: #f00;
  font-size: 16px;
}
.recomList_view .recommendList .item:hover .content-box .price {
}
.recomList_view .recommendList .item .content-box .statistic {
  width: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 10px 0 0;
}
.recomList_view .recommendList .item:hover .content-box .statistic {
  color: #ccc;
}
.recomList_view .recommendList .item .content-box .statistic .iconfont {
  color: inherit;
  margin: 0px 4px 0px 0px;
}
.recomList_view .recommendList .item .content-box .statistic .num {
  color: inherit;
}
.recomList_view .recommendList .item .content-box .statistic .like {
  display: flex;
  align-items: center;
  color: inherit;
  font-size: 16px;
  margin: 0px 10px 0px 0px;
}
.recomList_view .recommendList .item .content-box .statistic .collect {
  display: flex;
  align-items: center;
  color: inherit;
  font-size: 16px;
  margin: 0px 10px 0px 0px;
}
.recomList_view .recommendList .item .content-box .statistic .clickNum {
  display: flex;
  align-items: center;
  color: inherit;
  font-size: 16px;
  margin: 0px 10px 0px 0px;
}
/* 总盒子 */
.newsList_view {
  width: 100%;
  margin: 0;
  padding: 30px 0 0 0;
  background: #fff;
  overflow: hidden;
  position: relative;
  order: 5;
  display: block;
}
/* 自定义 start*/
.newsList_view .ntitle {
  width: 1200px;
  margin: 0 auto;
  text-align: center;
  padding: 0 0 20px;
  display: flex;
  flex-wrap: wrap;
  flex-direction: column;
}
.newsList_view .ntitle .n1 {
  display: block;
  font-size: 22px;
  color: #333;
  font-weight: 500;
}
.newsList_view .ntitle .n2 {
  display: block;
  font-size: 18px;
  line-height: 30px;
  color: #888;
  margin-left: 5px;
  order: 2;
}
.newsList_view .nlist {
  width: 1200px;
  margin: 30px auto 0;
  padding: 0 500px 0 0;
  position: relative;
}
.newsList_view .nlist ul {
  margin: 0;
  padding: 0;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: space-between;
}
.newsList_view .nlist ul li {
  width: 100%;
  text-align: left;
  background: none;
  border: 0px dashed #aaa;
  cursor: pointer;
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: space-between;
  margin: 0 0 20px;
  border-bottom: 1px dashed #dbd4cd;
}
.newsList_view .nlist ul li:last-child {
  border-bottom: none;
}
.newsList_view .nlist ul li .tim {
  display: flex;
  flex-wrap: wrap;
  width: 80px;
}
.newsList_view .nlist ul li .tim .t1 {
  width: 100%;
  text-align: center;
  font-size: 32px;
  line-height: 1;
}
.newsList_view .nlist ul li:hover .tim .t1 {
}
.newsList_view .nlist ul li .tim .t2 {
  width: 100%;
  text-align: center;
  line-height: 30px;
}
.newsList_view .nlist ul li:hover .tim .t2 {
}
.newsList_view .nlist ul li .infobox {
  width: calc(100% - 110px);
  flex: 1;
  padding: 0 20px 20px;
}
.newsList_view .nlist ul li:hover .infobox {
}
.newsList_view .nlist ul li .infobox .nam {
  font-size: 16px;
  font-weight: 600;
}
.newsList_view .nlist ul li:hover .infobox .nam {
  color: #333;
}
.newsList_view .nlist ul li:hover .infobox .nam {
  color: #2dc6cc;
}
.newsList_view .nlist ul li .infobox .info {
  font-size: 15px;
  color: #888;
  line-height: 24px;
  height: 48px;
  overflow: hidden;
  margin-top: 5px;
}

.newsList_view .nlist ul li .imgbox {
  position: absolute;
  right: 0;
  top: 0;
  width: 480px;
  height: 480px;
}
.newsList_view .nlist ul li .imgbox img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.newsList_view .nmore {
  position: absolute;
  top: 60px;
  right: calc((100% - 1180px) / 2);
}
/* 自定义 end*/
</style>
