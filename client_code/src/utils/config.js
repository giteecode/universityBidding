const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '合同信息管理',
					icon: '',
					child:[

						{
							name:'合同信息',
                            url:'/index/hetongxinxiList'

						},
					]
				},
				{
					name: '招标信息管理',
					icon: '',
					child:[

						{
							name:'招标信息',
                            url:'/index/zhaobiaoxinxiList'

						},
					]
				},
				{
					name: '中标推荐管理',
					icon: '',
					child:[

						{
							name:'中标推荐',
                            url:'/index/zhongbiaotuijianList'

						},
					]
				},
				{
					name: '招标资讯管理',
					icon: '',
					child:[

						{
							name:'招标资讯',
                            url:'/index/newsList'

						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: `基于java web的高校招标管理系统的设计与实现`
        } 
    }
}
export default config
