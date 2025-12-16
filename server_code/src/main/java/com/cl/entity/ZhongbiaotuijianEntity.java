package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 中标推荐
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
@TableName("zhongbiaotuijian")
public class ZhongbiaotuijianEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZhongbiaotuijianEntity() {
		
	}
	
	public ZhongbiaotuijianEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 项目名称
	 */
					
	private String xiangmumingcheng;
	
	/**
	 * 招标项目
	 */
					
	private String zhaobiaoxiangmu;
	
	/**
	 * 招标编号
	 */
					
	private String zhaobiaobianhao;
	
	/**
	 * 招标内容
	 */
					
	private String zhaobiaoneirong;
	
	/**
	 * 招标人账号
	 */
					
	private String zhaobiaorenzhanghao;
	
	/**
	 * 招标人姓名
	 */
					
	private String zhaobiaorenxingming;
	
	/**
	 * 招标时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date zhaobiaoshijian;
	
	/**
	 * 评标时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date pingbiaoshijian;
	
	/**
	 * 评标意见
	 */
					
	private String pingbiaoyijian;
	
	/**
	 * 中标时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date zhongbiaoshijian;
	
	/**
	 * 推荐时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date tuijianshijian;
	
	/**
	 * 投标人账号
	 */
					
	private String toubiaorenzhanghao;
	
	/**
	 * 投标人姓名
	 */
					
	private String toubiaorenxingming;
	

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：项目名称
	 */
	public void setXiangmumingcheng(String xiangmumingcheng) {
		this.xiangmumingcheng = xiangmumingcheng;
	}
	/**
	 * 获取：项目名称
	 */
	public String getXiangmumingcheng() {
		return xiangmumingcheng;
	}
	/**
	 * 设置：招标项目
	 */
	public void setZhaobiaoxiangmu(String zhaobiaoxiangmu) {
		this.zhaobiaoxiangmu = zhaobiaoxiangmu;
	}
	/**
	 * 获取：招标项目
	 */
	public String getZhaobiaoxiangmu() {
		return zhaobiaoxiangmu;
	}
	/**
	 * 设置：招标编号
	 */
	public void setZhaobiaobianhao(String zhaobiaobianhao) {
		this.zhaobiaobianhao = zhaobiaobianhao;
	}
	/**
	 * 获取：招标编号
	 */
	public String getZhaobiaobianhao() {
		return zhaobiaobianhao;
	}
	/**
	 * 设置：招标内容
	 */
	public void setZhaobiaoneirong(String zhaobiaoneirong) {
		this.zhaobiaoneirong = zhaobiaoneirong;
	}
	/**
	 * 获取：招标内容
	 */
	public String getZhaobiaoneirong() {
		return zhaobiaoneirong;
	}
	/**
	 * 设置：招标人账号
	 */
	public void setZhaobiaorenzhanghao(String zhaobiaorenzhanghao) {
		this.zhaobiaorenzhanghao = zhaobiaorenzhanghao;
	}
	/**
	 * 获取：招标人账号
	 */
	public String getZhaobiaorenzhanghao() {
		return zhaobiaorenzhanghao;
	}
	/**
	 * 设置：招标人姓名
	 */
	public void setZhaobiaorenxingming(String zhaobiaorenxingming) {
		this.zhaobiaorenxingming = zhaobiaorenxingming;
	}
	/**
	 * 获取：招标人姓名
	 */
	public String getZhaobiaorenxingming() {
		return zhaobiaorenxingming;
	}
	/**
	 * 设置：招标时间
	 */
	public void setZhaobiaoshijian(Date zhaobiaoshijian) {
		this.zhaobiaoshijian = zhaobiaoshijian;
	}
	/**
	 * 获取：招标时间
	 */
	public Date getZhaobiaoshijian() {
		return zhaobiaoshijian;
	}
	/**
	 * 设置：评标时间
	 */
	public void setPingbiaoshijian(Date pingbiaoshijian) {
		this.pingbiaoshijian = pingbiaoshijian;
	}
	/**
	 * 获取：评标时间
	 */
	public Date getPingbiaoshijian() {
		return pingbiaoshijian;
	}
	/**
	 * 设置：评标意见
	 */
	public void setPingbiaoyijian(String pingbiaoyijian) {
		this.pingbiaoyijian = pingbiaoyijian;
	}
	/**
	 * 获取：评标意见
	 */
	public String getPingbiaoyijian() {
		return pingbiaoyijian;
	}
	/**
	 * 设置：中标时间
	 */
	public void setZhongbiaoshijian(Date zhongbiaoshijian) {
		this.zhongbiaoshijian = zhongbiaoshijian;
	}
	/**
	 * 获取：中标时间
	 */
	public Date getZhongbiaoshijian() {
		return zhongbiaoshijian;
	}
	/**
	 * 设置：推荐时间
	 */
	public void setTuijianshijian(Date tuijianshijian) {
		this.tuijianshijian = tuijianshijian;
	}
	/**
	 * 获取：推荐时间
	 */
	public Date getTuijianshijian() {
		return tuijianshijian;
	}
	/**
	 * 设置：投标人账号
	 */
	public void setToubiaorenzhanghao(String toubiaorenzhanghao) {
		this.toubiaorenzhanghao = toubiaorenzhanghao;
	}
	/**
	 * 获取：投标人账号
	 */
	public String getToubiaorenzhanghao() {
		return toubiaorenzhanghao;
	}
	/**
	 * 设置：投标人姓名
	 */
	public void setToubiaorenxingming(String toubiaorenxingming) {
		this.toubiaorenxingming = toubiaorenxingming;
	}
	/**
	 * 获取：投标人姓名
	 */
	public String getToubiaorenxingming() {
		return toubiaorenxingming;
	}

}
