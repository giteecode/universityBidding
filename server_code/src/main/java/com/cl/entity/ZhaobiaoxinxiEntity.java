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
 * 招标信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
@TableName("zhaobiaoxinxi")
public class ZhaobiaoxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZhaobiaoxinxiEntity() {
		
	}
	
	public ZhaobiaoxinxiEntity(T t) {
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
	 * 图片
	 */
					
	private String tupian;
	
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
	 * 收藏数
	 */
					
	private Integer storeupNumber;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date reversetime;
	
	/**
	 * 招标文件
	 */
					
	private String zhaobiaowenjian;
	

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
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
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
	 * 设置：收藏数
	 */
	public void setStoreupNumber(Integer storeupNumber) {
		this.storeupNumber = storeupNumber;
	}
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupNumber() {
		return storeupNumber;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setReversetime(Date reversetime) {
		this.reversetime = reversetime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getReversetime() {
		return reversetime;
	}
	/**
	 * 设置：招标文件
	 */
	public void setZhaobiaowenjian(String zhaobiaowenjian) {
		this.zhaobiaowenjian = zhaobiaowenjian;
	}
	/**
	 * 获取：招标文件
	 */
	public String getZhaobiaowenjian() {
		return zhaobiaowenjian;
	}

}
