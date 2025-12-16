package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.ZhaobiaorenqiandingEntity;
import com.cl.entity.view.ZhaobiaorenqiandingView;

import com.cl.service.ZhaobiaorenqiandingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 招标人签订
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
@RestController
@RequestMapping("/zhaobiaorenqianding")
public class ZhaobiaorenqiandingController {
    @Autowired
    private ZhaobiaorenqiandingService zhaobiaorenqiandingService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhaobiaorenqiandingEntity zhaobiaorenqianding,
                                                                                                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                            if(tableName.equals("zhaobiaoren")) {
                    zhaobiaorenqianding.setZhaobiaorenzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                                                                                                if(tableName.equals("toubiaoren")) {
                    zhaobiaorenqianding.setToubiaorenzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        EntityWrapper<ZhaobiaorenqiandingEntity> ew = new EntityWrapper<ZhaobiaorenqiandingEntity>();
                                                                                                                                                                                                                                                                                                                                                                                                
        
        
        PageUtils page = zhaobiaorenqiandingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhaobiaorenqianding), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhaobiaorenqiandingEntity zhaobiaorenqianding,
		HttpServletRequest request){
        EntityWrapper<ZhaobiaorenqiandingEntity> ew = new EntityWrapper<ZhaobiaorenqiandingEntity>();

		PageUtils page = zhaobiaorenqiandingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhaobiaorenqianding), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhaobiaorenqiandingEntity zhaobiaorenqianding){
       	EntityWrapper<ZhaobiaorenqiandingEntity> ew = new EntityWrapper<ZhaobiaorenqiandingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhaobiaorenqianding, "zhaobiaorenqianding")); 
        return R.ok().put("data", zhaobiaorenqiandingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhaobiaorenqiandingEntity zhaobiaorenqianding){
        EntityWrapper< ZhaobiaorenqiandingEntity> ew = new EntityWrapper< ZhaobiaorenqiandingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhaobiaorenqianding, "zhaobiaorenqianding")); 
		ZhaobiaorenqiandingView zhaobiaorenqiandingView =  zhaobiaorenqiandingService.selectView(ew);
		return R.ok("查询招标人签订成功").put("data", zhaobiaorenqiandingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhaobiaorenqiandingEntity zhaobiaorenqianding = zhaobiaorenqiandingService.selectById(id);
		zhaobiaorenqianding = zhaobiaorenqiandingService.selectView(new EntityWrapper<ZhaobiaorenqiandingEntity>().eq("id", id));
        return R.ok().put("data", zhaobiaorenqianding);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhaobiaorenqiandingEntity zhaobiaorenqianding = zhaobiaorenqiandingService.selectById(id);
		zhaobiaorenqianding = zhaobiaorenqiandingService.selectView(new EntityWrapper<ZhaobiaorenqiandingEntity>().eq("id", id));
        return R.ok().put("data", zhaobiaorenqianding);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhaobiaorenqiandingEntity zhaobiaorenqianding, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhaobiaorenqianding);
        zhaobiaorenqiandingService.insert(zhaobiaorenqianding);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhaobiaorenqiandingEntity zhaobiaorenqianding, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhaobiaorenqianding);
        zhaobiaorenqiandingService.insert(zhaobiaorenqianding);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhaobiaorenqiandingEntity zhaobiaorenqianding, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhaobiaorenqianding);
        zhaobiaorenqiandingService.updateById(zhaobiaorenqianding);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhaobiaorenqiandingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
