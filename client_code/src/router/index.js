import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import zhaobiaorenList from '@/views/pages/zhaobiaoren/list'
import zhaobiaorenDetail from '@/views/pages/zhaobiaoren/formModel'
import zhaobiaorenAdd from '@/views/pages/zhaobiaoren/formAdd'
import zhaobiaoxiangmuList from '@/views/pages/zhaobiaoxiangmu/list'
import zhaobiaoxiangmuDetail from '@/views/pages/zhaobiaoxiangmu/formModel'
import zhaobiaoxiangmuAdd from '@/views/pages/zhaobiaoxiangmu/formAdd'
import zhaobiaoxinxiList from '@/views/pages/zhaobiaoxinxi/list'
import zhaobiaoxinxiDetail from '@/views/pages/zhaobiaoxinxi/formModel'
import zhaobiaoxinxiAdd from '@/views/pages/zhaobiaoxinxi/formAdd'
import storeupList from '@/views/pages/storeup/list'
import kaibiaohuiyiList from '@/views/pages/kaibiaohuiyi/list'
import kaibiaohuiyiDetail from '@/views/pages/kaibiaohuiyi/formModel'
import kaibiaohuiyiAdd from '@/views/pages/kaibiaohuiyi/formAdd'
import pingbiaozhuanjiaList from '@/views/pages/pingbiaozhuanjia/list'
import pingbiaozhuanjiaDetail from '@/views/pages/pingbiaozhuanjia/formModel'
import pingbiaozhuanjiaAdd from '@/views/pages/pingbiaozhuanjia/formAdd'
import zhaobiaopingbiaoList from '@/views/pages/zhaobiaopingbiao/list'
import zhaobiaopingbiaoDetail from '@/views/pages/zhaobiaopingbiao/formModel'
import zhaobiaopingbiaoAdd from '@/views/pages/zhaobiaopingbiao/formAdd'
import zhongbiaotuijianList from '@/views/pages/zhongbiaotuijian/list'
import zhongbiaotuijianDetail from '@/views/pages/zhongbiaotuijian/formModel'
import zhongbiaotuijianAdd from '@/views/pages/zhongbiaotuijian/formAdd'
import toubiaowenjiantijiaoList from '@/views/pages/toubiaowenjiantijiao/list'
import toubiaowenjiantijiaoDetail from '@/views/pages/toubiaowenjiantijiao/formModel'
import toubiaowenjiantijiaoAdd from '@/views/pages/toubiaowenjiantijiao/formAdd'
import hetongxinxiList from '@/views/pages/hetongxinxi/list'
import hetongxinxiDetail from '@/views/pages/hetongxinxi/formModel'
import hetongxinxiAdd from '@/views/pages/hetongxinxi/formAdd'
import zhaobiaorenqiandingList from '@/views/pages/zhaobiaorenqianding/list'
import zhaobiaorenqiandingDetail from '@/views/pages/zhaobiaorenqianding/formModel'
import zhaobiaorenqiandingAdd from '@/views/pages/zhaobiaorenqianding/formAdd'
import toubiaorenqiandingList from '@/views/pages/toubiaorenqianding/list'
import toubiaorenqiandingDetail from '@/views/pages/toubiaorenqianding/formModel'
import toubiaorenqiandingAdd from '@/views/pages/toubiaorenqianding/formAdd'
import toubiaorenList from '@/views/pages/toubiaoren/list'
import toubiaorenDetail from '@/views/pages/toubiaoren/formModel'
import toubiaorenAdd from '@/views/pages/toubiaoren/formAdd'
import toubiaorenRegister from '@/views/pages/toubiaoren/register'
import toubiaorenCenter from '@/views/pages/toubiaoren/center'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'zhaobiaorenList',
			component: zhaobiaorenList
		}, {
			path: 'zhaobiaorenDetail',
			component: zhaobiaorenDetail
		}, {
			path: 'zhaobiaorenAdd',
			component: zhaobiaorenAdd
		}
		, {
			path: 'zhaobiaoxiangmuList',
			component: zhaobiaoxiangmuList
		}, {
			path: 'zhaobiaoxiangmuDetail',
			component: zhaobiaoxiangmuDetail
		}, {
			path: 'zhaobiaoxiangmuAdd',
			component: zhaobiaoxiangmuAdd
		}
		, {
			path: 'zhaobiaoxinxiList',
			component: zhaobiaoxinxiList
		}, {
			path: 'zhaobiaoxinxiDetail',
			component: zhaobiaoxinxiDetail
		}, {
			path: 'zhaobiaoxinxiAdd',
			component: zhaobiaoxinxiAdd
		}
        , {
            path: 'storeupList',
            component: storeupList
        }
		, {
			path: 'kaibiaohuiyiList',
			component: kaibiaohuiyiList
		}, {
			path: 'kaibiaohuiyiDetail',
			component: kaibiaohuiyiDetail
		}, {
			path: 'kaibiaohuiyiAdd',
			component: kaibiaohuiyiAdd
		}
		, {
			path: 'pingbiaozhuanjiaList',
			component: pingbiaozhuanjiaList
		}, {
			path: 'pingbiaozhuanjiaDetail',
			component: pingbiaozhuanjiaDetail
		}, {
			path: 'pingbiaozhuanjiaAdd',
			component: pingbiaozhuanjiaAdd
		}
		, {
			path: 'zhaobiaopingbiaoList',
			component: zhaobiaopingbiaoList
		}, {
			path: 'zhaobiaopingbiaoDetail',
			component: zhaobiaopingbiaoDetail
		}, {
			path: 'zhaobiaopingbiaoAdd',
			component: zhaobiaopingbiaoAdd
		}
		, {
			path: 'zhongbiaotuijianList',
			component: zhongbiaotuijianList
		}, {
			path: 'zhongbiaotuijianDetail',
			component: zhongbiaotuijianDetail
		}, {
			path: 'zhongbiaotuijianAdd',
			component: zhongbiaotuijianAdd
		}
		, {
			path: 'toubiaowenjiantijiaoList',
			component: toubiaowenjiantijiaoList
		}, {
			path: 'toubiaowenjiantijiaoDetail',
			component: toubiaowenjiantijiaoDetail
		}, {
			path: 'toubiaowenjiantijiaoAdd',
			component: toubiaowenjiantijiaoAdd
		}
		, {
			path: 'hetongxinxiList',
			component: hetongxinxiList
		}, {
			path: 'hetongxinxiDetail',
			component: hetongxinxiDetail
		}, {
			path: 'hetongxinxiAdd',
			component: hetongxinxiAdd
		}
		, {
			path: 'zhaobiaorenqiandingList',
			component: zhaobiaorenqiandingList
		}, {
			path: 'zhaobiaorenqiandingDetail',
			component: zhaobiaorenqiandingDetail
		}, {
			path: 'zhaobiaorenqiandingAdd',
			component: zhaobiaorenqiandingAdd
		}
		, {
			path: 'toubiaorenqiandingList',
			component: toubiaorenqiandingList
		}, {
			path: 'toubiaorenqiandingDetail',
			component: toubiaorenqiandingDetail
		}, {
			path: 'toubiaorenqiandingAdd',
			component: toubiaorenqiandingAdd
		}
		, {
			path: 'toubiaorenList',
			component: toubiaorenList
		}, {
			path: 'toubiaorenDetail',
			component: toubiaorenDetail
		}, {
			path: 'toubiaorenAdd',
			component: toubiaorenAdd
		}
		, {
			path: 'toubiaorenCenter',
			component: toubiaorenCenter
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/toubiaorenRegister',
		component: toubiaorenRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
