<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="50%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row >
					<el-col :span="24">
						<el-form-item label="项目名称" prop="xiangmumingcheng">
							<el-input class="list_inp" v-model="form.xiangmumingcheng" placeholder="项目名称"
                                type="text"
								:readonly="!isAdd||disabledForm.xiangmumingcheng?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="招标项目" prop="zhaobiaoxiangmu">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.zhaobiaoxiangmu?true:false"
								v-model="form.zhaobiaoxiangmu" 
								placeholder="请选择招标项目"
								>
								<el-option v-for="(item,index) in zhaobiaoxiangmuLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="招标编号" prop="zhaobiaobianhao">
							<el-input class="list_inp" v-model="form.zhaobiaobianhao" :readonly="true" placeholder="招标编号" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item prop="tupian"
									  label="图片"
						>
							<uploads
								:disabled="!isAdd||disabledForm.tupian?true:false"
								action="file/upload"
								tip="请上传图片"
								style="width: 100%;text-align: left;"
								:fileUrls="form.tupian?form.tupian:''" 
								@change="tupianUploadSuccess">
							</uploads>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="招标人账号" prop="zhaobiaorenzhanghao">
							<el-input class="list_inp" v-model="form.zhaobiaorenzhanghao" placeholder="招标人账号"
                                type="text"
								:readonly="!isAdd||disabledForm.zhaobiaorenzhanghao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="招标人姓名" prop="zhaobiaorenxingming">
							<el-input class="list_inp" v-model="form.zhaobiaorenxingming" placeholder="招标人姓名"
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
								:readonly="!isAdd||disabledForm.zhaobiaoshijian?true:false"
								placeholder="请选择招标时间" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="最近点击时间" prop="reversetime">
							<el-date-picker
								class="list_date"
								v-model="form.reversetime"
								format="YYYY-MM-DD HH:mm:ss"
								value-format="YYYY-MM-DD HH:mm:ss"
								type="datetime"
								:readonly="!isAdd||disabledForm.reversetime?true:false"
								placeholder="请选择最近点击时间" />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="招标文件" prop="zhaobiaowenjian">
							<uploads
								:disabled="!isAdd||disabledForm.zhaobiaowenjian?true:false"
								type="file"
								action="file/upload" 
								tip="请上传招标文件" 
								:limit="1" 
								style="width: 100%;text-align: left;"
								:fileUrls="form.zhaobiaowenjian?form.zhaobiaowenjian:''" 
								@change="zhaobiaowenjianUploadSuccess">
							</uploads>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="招标内容" prop="zhaobiaoneirong">
							<el-input v-model="form.zhaobiaoneirong" placeholder="招标内容" type="textarea"
							:readonly="!isAdd||disabledForm.zhaobiaoneirong?true:false"
							/>
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
						>
						提交
					</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		computed,
		defineEmits
	} from 'vue'
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'zhaobiaoxinxi'
	const formName = '招标信息'
	//基础信息
	//form表单
	const form = ref({})
	const disabledForm = ref({
        xiangmumingcheng : false,
        zhaobiaoxiangmu : false,
        zhaobiaobianhao : false,
        tupian : false,
        zhaobiaoneirong : false,
        zhaobiaorenzhanghao : false,
        zhaobiaorenxingming : false,
        zhaobiaoshijian : false,
        storeupNumber : false,
        clicktime : false,
        reversetime : false,
        zhaobiaowenjian : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
	const rules = ref({
		xiangmumingcheng: [
		],
		zhaobiaoxiangmu: [
		],
		zhaobiaobianhao: [
		],
		tupian: [
		],
		zhaobiaoneirong: [
		],
		zhaobiaorenzhanghao: [
		],
		zhaobiaorenxingming: [
		],
		zhaobiaoshijian: [
		],
		storeupNumber: [
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		clicktime: [
		],
		reversetime: [
		],
		zhaobiaowenjian: [
		],
	})
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	//招标项目列表
	const zhaobiaoxiangmuLists = ref([])
	//图片上传回调
	const tupianUploadSuccess=(e)=>{
		form.value.tupian = e
	}
	//招标文件上传回调
	const zhaobiaowenjianUploadSuccess=(e)=>{
		form.value.zhaobiaowenjian = e
	}

	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
			xiangmumingcheng: '',
			zhaobiaoxiangmu: '',
			zhaobiaobianhao: getUUID(),
			tupian: '',
			zhaobiaoneirong: '',
			zhaobiaorenzhanghao: '',
			zhaobiaorenxingming: '',
			zhaobiaoshijian: '',
			clicktime: '',
			reversetime: '',
			zhaobiaowenjian: '',
		}
	}
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
			formVisible.value = true
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
			form.value.zhaobiaoshijian = context?.$toolUtil.getCurDateTime()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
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
				if(x=='tupian'){
					form.value.tupian = row[x];
					disabledForm.value.tupian = true;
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
				if(x=='storeupNumber'){
					form.value.storeupNumber = row[x];
					disabledForm.value.storeupNumber = true;
					continue;
				}
				if(x=='clicktime'){
					form.value.clicktime = row[x];
					disabledForm.value.clicktime = true;
					continue;
				}
				if(x=='reversetime'){
					form.value.reversetime = row[x];
					disabledForm.value.reversetime = true;
					continue;
				}
				if(x=='zhaobiaowenjian'){
					form.value.zhaobiaowenjian = row[x];
					disabledForm.value.zhaobiaowenjian = true;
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
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
			if(json.hasOwnProperty('zhaobiaorenzhanghao')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.zhaobiaorenzhanghao = json.zhaobiaorenzhanghao
				disabledForm.value.zhaobiaorenzhanghao = true;
			}
			if(json.hasOwnProperty('zhaobiaorenxingming')&& context?.$toolUtil.storageGet("role")!="管理员"){
				form.value.zhaobiaorenxingming = json.zhaobiaorenxingming
				disabledForm.value.zhaobiaorenxingming = true;
			}
		})
		context?.$http({
			url: `option/zhaobiaoxiangmu/zhaobiaoxiangmu`,
			method: 'get'
		}).then(res=>{
			zhaobiaoxiangmuLists.value = res.data.data
		})
	}
	//初始化
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	//提交
	const save= async ()=>{
		if(form.value.tupian!=null) {
			form.value.tupian = form.value.tupian.replace(new RegExp(context?.$config.url,"g"),"");
		}
		if(form.value.zhaobiaowenjian!=null) {
			form.value.zhaobiaowenjian = form.value.zhaobiaowenjian.replace(new RegExp(context?.$config.url,"g"),"");
		}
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
					crossUserId = user.value.id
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
							}).then(async res=>{
								emit('formModelChange')
								context?.$toolUtil.message(`操作成功`,'success')
                                formVisible.value = false
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
						emit('formModelChange')
						context?.$toolUtil.message(`操作成功`,'success')
                        formVisible.value = false
					})
				}
			}else{
                context.$message.error('请完善信息')
            }
		})
	}
	//修改跨表数据
	const changeCrossData = async (row)=>{
        if(type.value == 'cross'){
            await context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
	}
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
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
				// 下拉框
				.list_sel {
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
						}
					}
				}
				// 长文本
				.el-textarea__inner {
				}
				//图片上传样式
				.el-upload-list  {
					//提示语
					.el-upload__tip {
					}
					//外部盒子
					.el-upload--picture-card {
						//图标
						.el-icon{
						}
					}
					.el-upload-list__item {
					}
				}
				//文件上传样式
				.upload-demo {
					width: 100%;
					//外部盒子
					.el-upload-dragger {
					}
					//图标
					.el-icon--upload {
					}
					//提示文字
					.el-upload__text {
						em {
						}
					}
					//提示文字
					.el-upload__tip {
					}
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		.cancel_btn {
		}
		.cancel_btn:hover {
		}
		
		.confirm_btn {
		}
		.confirm_btn:hover {
		}
	}
</style>
