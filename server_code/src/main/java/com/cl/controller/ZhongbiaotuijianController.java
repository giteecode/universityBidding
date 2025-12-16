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

import com.cl.entity.ZhongbiaotuijianEntity;
import com.cl.entity.view.ZhongbiaotuijianView;

import com.cl.service.ZhongbiaotuijianService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 中标推荐
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
@RestController
@RequestMapping("/zhongbiaotuijian")
public class ZhongbiaotuijianController {
    @Autowired
    private ZhongbiaotuijianService zhongbiaotuijianService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhongbiaotuijianEntity zhongbiaotuijian,
                                                                                                                                                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                            if(tableName.equals("zhaobiaoren")) {
                    zhongbiaotuijian.setZhaobiaorenzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                                        if(tableName.equals("toubiaoren")) {
                    zhongbiaotuijian.setToubiaorenzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<ZhongbiaotuijianEntity> ew = new EntityWrapper<ZhongbiaotuijianEntity>();
                                                                                                                                                                                                                                                                                                                                    
        
        
        PageUtils page = zhongbiaotuijianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhongbiaotuijian), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhongbiaotuijianEntity zhongbiaotuijian,
		HttpServletRequest request){
        EntityWrapper<ZhongbiaotuijianEntity> ew = new EntityWrapper<ZhongbiaotuijianEntity>();

		PageUtils page = zhongbiaotuijianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhongbiaotuijian), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhongbiaotuijianEntity zhongbiaotuijian){
       	EntityWrapper<ZhongbiaotuijianEntity> ew = new EntityWrapper<ZhongbiaotuijianEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhongbiaotuijian, "zhongbiaotuijian")); 
        return R.ok().put("data", zhongbiaotuijianService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhongbiaotuijianEntity zhongbiaotuijian){
        EntityWrapper< ZhongbiaotuijianEntity> ew = new EntityWrapper< ZhongbiaotuijianEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhongbiaotuijian, "zhongbiaotuijian")); 
		ZhongbiaotuijianView zhongbiaotuijianView =  zhongbiaotuijianService.selectView(ew);
		return R.ok("查询中标推荐成功").put("data", zhongbiaotuijianView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhongbiaotuijianEntity zhongbiaotuijian = zhongbiaotuijianService.selectById(id);
		zhongbiaotuijian = zhongbiaotuijianService.selectView(new EntityWrapper<ZhongbiaotuijianEntity>().eq("id", id));
        return R.ok().put("data", zhongbiaotuijian);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhongbiaotuijianEntity zhongbiaotuijian = zhongbiaotuijianService.selectById(id);
		zhongbiaotuijian = zhongbiaotuijianService.selectView(new EntityWrapper<ZhongbiaotuijianEntity>().eq("id", id));
        return R.ok().put("data", zhongbiaotuijian);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhongbiaotuijianEntity zhongbiaotuijian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhongbiaotuijian);
        zhongbiaotuijianService.insert(zhongbiaotuijian);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhongbiaotuijianEntity zhongbiaotuijian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhongbiaotuijian);
        zhongbiaotuijianService.insert(zhongbiaotuijian);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhongbiaotuijianEntity zhongbiaotuijian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhongbiaotuijian);
        zhongbiaotuijianService.updateById(zhongbiaotuijian);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhongbiaotuijianService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
