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

import com.cl.entity.ZhaobiaoxinxiEntity;
import com.cl.entity.view.ZhaobiaoxinxiView;

import com.cl.service.ZhaobiaoxinxiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 招标信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
@RestController
@RequestMapping("/zhaobiaoxinxi")
public class ZhaobiaoxinxiController {
    @Autowired
    private ZhaobiaoxinxiService zhaobiaoxinxiService;

    @Autowired
    private StoreupService storeupService;








    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhaobiaoxinxiEntity zhaobiaoxinxi,
                                                                                                                                                                                                    HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                        if(tableName.equals("zhaobiaoren")) {
                    zhaobiaoxinxi.setZhaobiaorenzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                                                                        EntityWrapper<ZhaobiaoxinxiEntity> ew = new EntityWrapper<ZhaobiaoxinxiEntity>();
                                                                                                                                                                                                                                                                                                                
        
        
        PageUtils page = zhaobiaoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhaobiaoxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhaobiaoxinxiEntity zhaobiaoxinxi,
		HttpServletRequest request){
        EntityWrapper<ZhaobiaoxinxiEntity> ew = new EntityWrapper<ZhaobiaoxinxiEntity>();

		PageUtils page = zhaobiaoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhaobiaoxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhaobiaoxinxiEntity zhaobiaoxinxi){
       	EntityWrapper<ZhaobiaoxinxiEntity> ew = new EntityWrapper<ZhaobiaoxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhaobiaoxinxi, "zhaobiaoxinxi")); 
        return R.ok().put("data", zhaobiaoxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhaobiaoxinxiEntity zhaobiaoxinxi){
        EntityWrapper< ZhaobiaoxinxiEntity> ew = new EntityWrapper< ZhaobiaoxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhaobiaoxinxi, "zhaobiaoxinxi")); 
		ZhaobiaoxinxiView zhaobiaoxinxiView =  zhaobiaoxinxiService.selectView(ew);
		return R.ok("查询招标信息成功").put("data", zhaobiaoxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhaobiaoxinxiEntity zhaobiaoxinxi = zhaobiaoxinxiService.selectById(id);
		zhaobiaoxinxi.setClicktime(new Date());
		zhaobiaoxinxiService.updateById(zhaobiaoxinxi);
		zhaobiaoxinxi = zhaobiaoxinxiService.selectView(new EntityWrapper<ZhaobiaoxinxiEntity>().eq("id", id));
        return R.ok().put("data", zhaobiaoxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhaobiaoxinxiEntity zhaobiaoxinxi = zhaobiaoxinxiService.selectById(id);
		zhaobiaoxinxi.setClicktime(new Date());
		zhaobiaoxinxiService.updateById(zhaobiaoxinxi);
		zhaobiaoxinxi = zhaobiaoxinxiService.selectView(new EntityWrapper<ZhaobiaoxinxiEntity>().eq("id", id));
        return R.ok().put("data", zhaobiaoxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhaobiaoxinxiEntity zhaobiaoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhaobiaoxinxi);
        zhaobiaoxinxiService.insert(zhaobiaoxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhaobiaoxinxiEntity zhaobiaoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhaobiaoxinxi);
        zhaobiaoxinxiService.insert(zhaobiaoxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhaobiaoxinxiEntity zhaobiaoxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhaobiaoxinxi);
        zhaobiaoxinxiService.updateById(zhaobiaoxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhaobiaoxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	
	/**
     * 前端智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,ZhaobiaoxinxiEntity zhaobiaoxinxi, HttpServletRequest request,String pre){
        EntityWrapper<ZhaobiaoxinxiEntity> ew = new EntityWrapper<ZhaobiaoxinxiEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");
		PageUtils page = zhaobiaoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhaobiaoxinxi), params), params));
        return R.ok().put("data", page);
    }









}
