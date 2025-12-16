	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import zhaobiaoxinxi from '@/views/zhaobiaoxinxi/list'
	import zhongbiaotuijian from '@/views/zhongbiaotuijian/list'
	import zhaobiaorenqianding from '@/views/zhaobiaorenqianding/list'
    import menu_manage from '@/views/menu_manage/list'
	import toubiaowenjiantijiao from '@/views/toubiaowenjiantijiao/list'
	import storeup from '@/views/storeup/list'
	import users from '@/views/users/list'
	import kaibiaohuiyi from '@/views/kaibiaohuiyi/list'
	import toubiaorenqianding from '@/views/toubiaorenqianding/list'
	import zhaobiaoren from '@/views/zhaobiaoren/list'
	import zhaobiaoxiangmu from '@/views/zhaobiaoxiangmu/list'
	import chat from '@/views/chat/list'
	import zhaobiaopingbiao from '@/views/zhaobiaopingbiao/list'
	import hetongxinxi from '@/views/hetongxinxi/list'
	import toubiaoren from '@/views/toubiaoren/list'
	import config from '@/views/config/list'
	import pingbiaozhuanjia from '@/views/pingbiaozhuanjia/list'
	import usersCenter from '@/views/users/center'
	import zhaobiaorenRegister from '@/views/zhaobiaoren/register'
	import zhaobiaorenCenter from '@/views/zhaobiaoren/center'
	import pingbiaozhuanjiaRegister from '@/views/pingbiaozhuanjia/register'
	import pingbiaozhuanjiaCenter from '@/views/pingbiaozhuanjia/center'

export const routes = [{
		path: '/login',
		name: 'login',
        meta: { title: '登录' },
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
        meta: { title: '首页' },
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true,
                title: '首页'
			}
		}, {
			path: '/updatepassword',
			name: 'updatepassword',
            meta: { title: '修改密码' },
			component: () => import('../views/updatepassword.vue')
		}

		,{
			path: '/usersCenter',
			name: 'usersCenter',
            meta: { title: '管理员个人中心' },
			component: usersCenter
		}
		,{
			path: '/zhaobiaorenCenter',
			name: 'zhaobiaorenCenter',
            meta: { title: '招标人个人中心' },
			component: zhaobiaorenCenter
		}
		,{
			path: '/pingbiaozhuanjiaCenter',
			name: 'pingbiaozhuanjiaCenter',
            meta: { title: '评标专家个人中心' },
			component: pingbiaozhuanjiaCenter
		}
		,{
			path: '/news',
			name: 'news',
            meta: { title: '招标资讯' },
			component: news
		}
		,{
			path: '/zhaobiaoxinxi',
			name: 'zhaobiaoxinxi',
            meta: { title: '招标信息' },
			component: zhaobiaoxinxi
		}
		,{
			path: '/zhongbiaotuijian',
			name: 'zhongbiaotuijian',
            meta: { title: '中标推荐' },
			component: zhongbiaotuijian
		}
		,{
			path: '/zhaobiaorenqianding',
			name: 'zhaobiaorenqianding',
            meta: { title: '招标人签订' },
			component: zhaobiaorenqianding
		}
        ,{
            path: '/menu',
            name: 'menu',
            meta: { title: '菜单权限管理' },
            component: menu_manage
        }
		,{
			path: '/toubiaowenjiantijiao',
			name: 'toubiaowenjiantijiao',
            meta: { title: '投标文件提交' },
			component: toubiaowenjiantijiao
		}
		,{
			path: '/storeup',
			name: 'storeup',
            meta: { title: '我的收藏' },
			component: storeup
		}
		,{
			path: '/users',
			name: 'users',
            meta: { title: '管理员' },
			component: users
		}
		,{
			path: '/kaibiaohuiyi',
			name: 'kaibiaohuiyi',
            meta: { title: '开标会议' },
			component: kaibiaohuiyi
		}
		,{
			path: '/toubiaorenqianding',
			name: 'toubiaorenqianding',
            meta: { title: '投标人签订' },
			component: toubiaorenqianding
		}
		,{
			path: '/zhaobiaoren',
			name: 'zhaobiaoren',
            meta: { title: '招标人' },
			component: zhaobiaoren
		}
		,{
			path: '/zhaobiaoxiangmu',
			name: 'zhaobiaoxiangmu',
            meta: { title: '招标项目' },
			component: zhaobiaoxiangmu
		}
		,{
			path: '/chat',
			name: 'chat',
            meta: { title: '在线答疑' },
			component: chat
		}
		,{
			path: '/zhaobiaopingbiao',
			name: 'zhaobiaopingbiao',
            meta: { title: '招标评标' },
			component: zhaobiaopingbiao
		}
		,{
			path: '/hetongxinxi',
			name: 'hetongxinxi',
            meta: { title: '合同信息' },
			component: hetongxinxi
		}
		,{
			path: '/toubiaoren',
			name: 'toubiaoren',
            meta: { title: '投标人' },
			component: toubiaoren
		}
		,{
			path: '/config',
			name: 'config',
            meta: { title: '轮播图' },
			component: config
		}
		,{
			path: '/pingbiaozhuanjia',
			name: 'pingbiaozhuanjia',
            meta: { title: '评标专家' },
			component: pingbiaozhuanjia
		}
		]
	},
	{
		path: '/zhaobiaorenRegister',
		name: 'zhaobiaorenRegister',
        meta: { title: '招标人注册' },
		component: zhaobiaorenRegister
	},
	{
		path: '/pingbiaozhuanjiaRegister',
		name: 'pingbiaozhuanjiaRegister',
        meta: { title: '评标专家注册' },
		component: pingbiaozhuanjiaRegister
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
