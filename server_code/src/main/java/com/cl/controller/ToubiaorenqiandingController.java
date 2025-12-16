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

import com.cl.entity.ToubiaorenqiandingEntity;
import com.cl.entity.view.ToubiaorenqiandingView;

import com.cl.service.ToubiaorenqiandingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 投标人签订
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
@RestController
@RequestMapping("/toubiaorenqianding")
public class ToubiaorenqiandingController {
    @Autowired
    private ToubiaorenqiandingService toubiaorenqiandingService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ToubiaorenqiandingEntity toubiaorenqianding,
                                                                                                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                            if(tableName.equals("zhaobiaoren")) {
                    toubiaorenqianding.setZhaobiaorenzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                                                                                                if(tableName.equals("toubiaoren")) {
                    toubiaorenqianding.setToubiaorenzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                        EntityWrapper<ToubiaorenqiandingEntity> ew = new EntityWrapper<ToubiaorenqiandingEntity>();
                                                                                                                                                                                                                                                                                                                                                                                                
        
        
        PageUtils page = toubiaorenqiandingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, toubiaorenqianding), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ToubiaorenqiandingEntity toubiaorenqianding,
		HttpServletRequest request){
        EntityWrapper<ToubiaorenqiandingEntity> ew = new EntityWrapper<ToubiaorenqiandingEntity>();

		PageUtils page = toubiaorenqiandingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, toubiaorenqianding), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ToubiaorenqiandingEntity toubiaorenqianding){
       	EntityWrapper<ToubiaorenqiandingEntity> ew = new EntityWrapper<ToubiaorenqiandingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( toubiaorenqianding, "toubiaorenqianding")); 
        return R.ok().put("data", toubiaorenqiandingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ToubiaorenqiandingEntity toubiaorenqianding){
        EntityWrapper< ToubiaorenqiandingEntity> ew = new EntityWrapper< ToubiaorenqiandingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( toubiaorenqianding, "toubiaorenqianding")); 
		ToubiaorenqiandingView toubiaorenqiandingView =  toubiaorenqiandingService.selectView(ew);
		return R.ok("查询投标人签订成功").put("data", toubiaorenqiandingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ToubiaorenqiandingEntity toubiaorenqianding = toubiaorenqiandingService.selectById(id);
		toubiaorenqianding = toubiaorenqiandingService.selectView(new EntityWrapper<ToubiaorenqiandingEntity>().eq("id", id));
        return R.ok().put("data", toubiaorenqianding);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ToubiaorenqiandingEntity toubiaorenqianding = toubiaorenqiandingService.selectById(id);
		toubiaorenqianding = toubiaorenqiandingService.selectView(new EntityWrapper<ToubiaorenqiandingEntity>().eq("id", id));
        return R.ok().put("data", toubiaorenqianding);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ToubiaorenqiandingEntity toubiaorenqianding, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(toubiaorenqianding);
        toubiaorenqiandingService.insert(toubiaorenqianding);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ToubiaorenqiandingEntity toubiaorenqianding, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(toubiaorenqianding);
        toubiaorenqiandingService.insert(toubiaorenqianding);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ToubiaorenqiandingEntity toubiaorenqianding, HttpServletRequest request){
        //ValidatorUtils.validateEntity(toubiaorenqianding);
        toubiaorenqiandingService.updateById(toubiaorenqianding);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        toubiaorenqiandingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
