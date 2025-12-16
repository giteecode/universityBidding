<template>
	<div class="edit_view" :style='{}'>
        <div class="breadcrumb-wrapper" style="width: 100%;">
            <div class="bread_view">
                <el-breadcrumb separator="/" class="breadcrumb">
                    <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
                    <el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
                </el-breadcrumb>
            </div>
        </div>
		<el-form ref="formRef" :model="form" class="add_form" label-width="120px" :rules="rules">
			<el-row>
				<el-col :span="24">
					<el-form-item label="项目名称" prop="xiangmumingcheng">
						<el-input class="list_inp"
                                  v-model="form.xiangmumingcheng"
                                  placeholder="项目名称"
                                  type="text"
							      :readonly="!isAdd||disabledForm.xiangmumingcheng?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="招标项目" prop="zhaobiaoxiangmu">
						<el-input class="list_inp"
                                  v-model="form.zhaobiaoxiangmu"
                                  placeholder="招标项目"
                                  type="text"
							      :readonly="!isAdd||disabledForm.zhaobiaoxiangmu?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="招标编号" prop="zhaobiaobianhao">
						<el-input class="list_inp"
                                  v-model="form.zhaobiaobianhao"
                                  placeholder="招标编号"
                                  type="text"
							      :readonly="!isAdd||disabledForm.zhaobiaobianhao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="招标人账号" prop="zhaobiaorenzhanghao">
						<el-input class="list_inp"
                                  v-model="form.zhaobiaorenzhanghao"
                                  placeholder="招标人账号"
                                  type="text"
							      :readonly="!isAdd||disabledForm.zhaobiaorenzhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="招标人姓名" prop="zhaobiaorenxingming">
						<el-input class="list_inp"
                                  v-model="form.zhaobiaorenxingming"
                                  placeholder="招标人姓名"
                                  type="text"
							      :readonly="!isAdd||disabledForm.zhaobiaorenxingming?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="招标时间" prop="zhaobiaoshijian">
						<el-date-picker
							class="list_date"
							v-model="form.zhaobiaoshijian"
							format="YYYY-MM-DD HH:mm:ss"
							value-format="YYYY-MM-DD HH:mm:ss"
							type="datetime"
							style="width:100%;"
							:readonly="!isAdd||disabledForm.zhaobiaoshijian?true:false"
							placeholder="请选择招标时间" />
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="评标时间" prop="pingbiaoshijian">
						<el-date-picker
							class="list_date"
							v-model="form.pingbiaoshijian"
							format="YYYY-MM-DD HH:mm:ss"
							value-format="YYYY-MM-DD HH:mm:ss"
							type="datetime"
							style="width:100%;"
							:readonly="!isAdd||disabledForm.pingbiaoshijian?true:false"
							placeholder="请选择评标时间" />
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="中标时间" prop="zhongbiaoshijian">
						<el-date-picker
							class="list_date"
							v-model="form.zhongbiaoshijian"
							format="YYYY-MM-DD HH:mm:ss"
							value-format="YYYY-MM-DD HH:mm:ss"
							type="datetime"
							style="width:100%;"
							:readonly="!isAdd||disabledForm.zhongbiaoshijian?true:false"
							placeholder="请选择中标时间" />
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="推荐时间" prop="tuijianshijian">
						<el-date-picker
							class="list_date"
							v-model="form.tuijianshijian"
							format="YYYY-MM-DD HH:mm:ss"
							value-format="YYYY-MM-DD HH:mm:ss"
							type="datetime"
							style="width:100%;"
							:readonly="!isAdd||disabledForm.tuijianshijian?true:false"
							placeholder="请选择推荐时间" />
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="投标人账号" prop="toubiaorenzhanghao">
						<el-input class="list_inp"
                                  v-model="form.toubiaorenzhanghao"
                                  placeholder="投标人账号"
                                  type="text"
							      :readonly="!isAdd||disabledForm.toubiaorenzhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="投标人姓名" prop="toubiaorenxingming">
						<el-input class="list_inp"
                                  v-model="form.toubiaorenxingming"
                                  placeholder="投标人姓名"
                                  type="text"
							      :readonly="!isAdd||disabledForm.toubiaorenxingming?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="招标内容" prop="zhaobiaoneirong">
						<el-input v-model="form.zhaobiaoneirong" placeholder="招标内容" type="textarea"
						:readonly="!isAdd||disabledForm.zhaobiaoneirong?true:false"
						/>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="评标意见" prop="pingbiaoyijian">
						<el-input v-model="form.pingbiaoyijian" placeholder="评标意见" type="textarea"
						:readonly="!isAdd||disabledForm.pingbiaoyijian?true:false"
						/>
					</el-form-item>
				</el-col>
			</el-row>
			<div class="formModel_btn_box">
				<el-button class="formModel_cancel" @click="backClick">取消</el-button>
				<el-button class="formModel_confirm"
                           @click="save"
                           type="success"
				>
					保存
				</el-button>
			</div>
		</el-form>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		watch,
		onUnmounted,
		onMounted,
		nextTick,
		computed
	} from 'vue';
	import {
		useRoute,
		useRouter
	} from 'vue-router';
    import moment from "moment";
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const route = useRoute()
	const router = useRouter()
	//基础信息
	const tableName = 'zhongbiaotuijian'
	const formName = '中标推荐'
	//基础信息
	const breadList = ref([{
		name: formName
	}])
	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//form表单
	const form = ref({
		xiangmumingcheng: '',
		zhaobiaoxiangmu: '',
		zhaobiaobianhao: '',
		zhaobiaoneirong: '',
		zhaobiaorenzhanghao: '',
		zhaobiaorenxingming: '',
		zhaobiaoshijian: '',
		pingbiaoshijian: '',
		pingbiaoyijian: '',
		zhongbiaoshijian: '',
		tuijianshijian: '',
		toubiaorenzhanghao: '',
		toubiaorenxingming: '',
	})
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	const disabledForm = ref({
		xiangmumingcheng : false,
		zhaobiaoxiangmu : false,
		zhaobiaobianhao : false,
		zhaobiaoneirong : false,
		zhaobiaorenzhanghao : false,
		zhaobiaorenxingming : false,
		zhaobiaoshijian : false,
		pingbiaoshijian : false,
		pingbiaoyijian : false,
		zhongbiaoshijian : false,
		tuijianshijian : false,
		toubiaorenzhanghao : false,
		toubiaorenxingming : false,
	})
	const isAdd = ref(false)
	//表单验证
	const rules = ref({
		xiangmumingcheng: [
		],
		zhaobiaoxiangmu: [
		],
		zhaobiaobianhao: [
		],
		zhaobiaoneirong: [
		],
		zhaobiaorenzhanghao: [
		],
		zhaobiaorenxingming: [
		],
		zhaobiaoshijian: [
		],
		pingbiaoshijian: [
		],
		pingbiaoyijian: [
		],
		zhongbiaoshijian: [
		],
		tuijianshijian: [
		],
		toubiaorenzhanghao: [
		],
		toubiaorenxingming: [
		],
	})
	//methods

	//methods
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init = (formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null) => {
			form.value.zhaobiaoshijian = context?.$toolUtil.getCurDateTime()
			form.value.zhongbiaoshijian = context?.$toolUtil.getCurDateTime()
			form.value.tuijianshijian = context?.$toolUtil.getCurDateTime()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			// getInfo()
			for(let x in row){
				if(x=='xiangmumingcheng'){
					form.value.xiangmumingcheng = row[x];
					disabledForm.value.xiangmumingcheng = true;
					continue;
				}
				if(x=='zhaobiaoxiangmu'){
					form.value.zhaobiaoxiangmu = row[x];
					disabledForm.value.zhaobiaoxiangmu = true;
					continue;
				}
				if(x=='zhaobiaobianhao'){
					form.value.zhaobiaobianhao = row[x];
					disabledForm.value.zhaobiaobianhao = true;
					continue;
				}
				if(x=='zhaobiaoneirong'){
					form.value.zhaobiaoneirong = row[x];
					disabledForm.value.zhaobiaoneirong = true;
					continue;
				}
				if(x=='zhaobiaorenzhanghao'){
					form.value.zhaobiaorenzhanghao = row[x];
					disabledForm.value.zhaobiaorenzhanghao = true;
					continue;
				}
				if(x=='zhaobiaorenxingming'){
					form.value.zhaobiaorenxingming = row[x];
					disabledForm.value.zhaobiaorenxingming = true;
					continue;
				}
				if(x=='zhaobiaoshijian'){
					form.value.zhaobiaoshijian = row[x];
					disabledForm.value.zhaobiaoshijian = true;
					continue;
				}
				if(x=='pingbiaoshijian'){
					form.value.pingbiaoshijian = row[x];
					disabledForm.value.pingbiaoshijian = true;
					continue;
				}
				if(x=='pingbiaoyijian'){
					form.value.pingbiaoyijian = row[x];
					disabledForm.value.pingbiaoyijian = true;
					continue;
				}
				if(x=='zhongbiaoshijian'){
					form.value.zhongbiaoshijian = row[x];
					disabledForm.value.zhongbiaoshijian = true;
					continue;
				}
				if(x=='tuijianshijian'){
					form.value.tuijianshijian = row[x];
					disabledForm.value.tuijianshijian = true;
					continue;
				}
				if(x=='toubiaorenzhanghao'){
					form.value.toubiaorenzhanghao = row[x];
					disabledForm.value.toubiaorenzhanghao = true;
					continue;
				}
				if(x=='toubiaorenxingming'){
					form.value.toubiaorenxingming = row[x];
					disabledForm.value.toubiaorenxingming = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
		}
		context?.$http({
			url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('zhaobiaorenzhanghao') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.zhaobiaorenzhanghao = json.zhaobiaorenzhanghao
				disabledForm.value.zhaobiaorenzhanghao = true;
			}
			if(json.hasOwnProperty('zhaobiaorenxingming') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.zhaobiaorenxingming = json.zhaobiaorenxingming
				disabledForm.value.zhaobiaorenxingming = true;
			}
			if(json.hasOwnProperty('toubiaorenzhanghao') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.toubiaorenzhanghao = json.toubiaorenzhanghao
				disabledForm.value.toubiaorenzhanghao = true;
			}
			if(json.hasOwnProperty('toubiaorenxingming') && context?.$toolUtil.storageGet("frontRole")!="管理员"){
				form.value.toubiaorenxingming = json.toubiaorenxingming
				disabledForm.value.toubiaorenxingming = true;
			}
            if (localStorage.getItem('autoSave')) {
                localStorage.removeItem('autoSave')
                save()
            }
		})
	}
	//初始化
	//取消
	const backClick = () => {
		history.back()
	}
	//提交
	const save=()=>{
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = context?.$toolUtil.storageGet('userid')
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(res=>{
                                context?.$toolUtil.message(`操作成功`,'success')
                                history.back()
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(res=>{
                        context?.$toolUtil.message(`操作成功`,'success')
                        history.back()
					})
				}
			}
		})
	}
	//修改跨表数据
	const changeCrossData=(row)=>{
        if(type.value == 'cross'){
            context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
	onMounted(()=>{
		type.value = route.query.type?route.query.type:'add'
		let row = null
		let table = null
		let statusColumnName = null
		let tips = null
		let statusColumnValue = null
		if(type.value == 'cross'){
			row = context?.$toolUtil.storageGet('crossObj')?JSON.parse(context?.$toolUtil.storageGet('crossObj')):{}
			table = context?.$toolUtil.storageGet('crossTable')
			statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
			tips = context?.$toolUtil.storageGet('crossTips')
			statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
		}
		init(route.query.id?route.query.id:null, type.value,'', row, table, statusColumnName, tips, statusColumnValue)
	})
    onUnmounted(()=>{
        Object.keys(localStorage).map(item=>{
            if(item.startsWith('cross')){
                localStorage.removeItem(item)
            }
        })
    })
</script>
<style lang="scss" scoped>
	// 面包屑盒子
	.bread_view {
		:deep(.breadcrumb) {
			.el-breadcrumb__separator {
			}
			.first_breadcrumb {
				.el-breadcrumb__inner {
				}
			}
			.second_breadcrumb {
				.el-breadcrumb__inner {
				}
			}
		}
	}
	// 表单
	.add_form{
		// form item
		:deep(.el-form-item) {
			//label
			.el-form-item__label {
			}
			// 内容盒子
			.el-form-item__content {
				// 输入框
				.list_inp {

				}
				//日期选择器
				.list_date {
				}
				// 长文本
				.el-textarea__inner {
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		.formModel_cancel {
		}
		.formModel_cancel:hover {
		}
		
		.formModel_confirm {
		}
		.formModel_confirm:hover {
		}
	}
</style>
<style lang="scss">
.edit_view {
    width: 1200px;
    margin: 20px auto;
    padding: 0px ;
    background: #fff;
    overflow: hidden;
    font-size: 16px;
    color:#666;
}
.edit_view .add_form{
    width: 100%;
    padding: 30px;
    border:0px solid #eee
}
.edit_view .add_form .el-form-item{
    margin: 0px 0px 20px;
    display: flex;
}
.edit_view .add_form .el-form-item .el-form-item__label{
    width: 150px;
    background: none;
    text-align: right;
    display: block;
    font-size: 16px;
    color: rgb(51, 51, 51);
    font-weight: 500;
}
.edit_view .add_form .el-form-item .el-form-item__content{
    display: flex;
    justify-content: flex-start;
    align-items: center;
    flex-wrap: wrap;
    width: calc(100% - 120px);
}
.edit_view .add_form .el-form-item .el-form-item__content .list_inp{
    height: 36px;
    line-height: 36px;
    border: 1px solid rgb(221, 221, 221);
    padding: 0px 10px;
    width: 100%;
    box-sizing: border-box;
    background: rgb(255, 255, 255);
    font-size: 16px;
}


.edit_view .add_form .el-form-item .el-form-item__content .list_date{
    line-height: 36px;
    border: 1px solid rgb(221, 221, 221);
    box-sizing: border-box;
    width: 100%;
    border-radius: 0px;
    background: rgb(255, 255, 255);
    font-size: 16px;
}




.edit_view .add_form .el-form-item .el-form-item__content .el-textarea{
}
.edit_view .add_form .el-form-item .el-form-item__content .el-textarea .el-textarea__inner{
    width: 100%;
    min-height: 150px;
    padding: 12px;
    border: 1px solid rgb(221, 221, 221);
    border-radius: 0px;
    color: #666;
    font-size: 16px;
}




</style>