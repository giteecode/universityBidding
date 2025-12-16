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

import com.cl.entity.ToubiaowenjiantijiaoEntity;
import com.cl.entity.view.ToubiaowenjiantijiaoView;

import com.cl.service.ToubiaowenjiantijiaoService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 投标文件提交
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
@RestController
@RequestMapping("/toubiaowenjiantijiao")
public class ToubiaowenjiantijiaoController {
    @Autowired
    private ToubiaowenjiantijiaoService toubiaowenjiantijiaoService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ToubiaowenjiantijiaoEntity toubiaowenjiantijiao,
                                                                                                                                                                            HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                                                                                                            if(tableName.equals("toubiaoren")) {
                    toubiaowenjiantijiao.setToubiaorenzhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                                            EntityWrapper<ToubiaowenjiantijiaoEntity> ew = new EntityWrapper<ToubiaowenjiantijiaoEntity>();
                                                                                                                                                                                                                                                                        
        
        
        PageUtils page = toubiaowenjiantijiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, toubiaowenjiantijiao), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ToubiaowenjiantijiaoEntity toubiaowenjiantijiao,
		HttpServletRequest request){
        EntityWrapper<ToubiaowenjiantijiaoEntity> ew = new EntityWrapper<ToubiaowenjiantijiaoEntity>();

		PageUtils page = toubiaowenjiantijiaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, toubiaowenjiantijiao), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ToubiaowenjiantijiaoEntity toubiaowenjiantijiao){
       	EntityWrapper<ToubiaowenjiantijiaoEntity> ew = new EntityWrapper<ToubiaowenjiantijiaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( toubiaowenjiantijiao, "toubiaowenjiantijiao")); 
        return R.ok().put("data", toubiaowenjiantijiaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ToubiaowenjiantijiaoEntity toubiaowenjiantijiao){
        EntityWrapper< ToubiaowenjiantijiaoEntity> ew = new EntityWrapper< ToubiaowenjiantijiaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( toubiaowenjiantijiao, "toubiaowenjiantijiao")); 
		ToubiaowenjiantijiaoView toubiaowenjiantijiaoView =  toubiaowenjiantijiaoService.selectView(ew);
		return R.ok("查询投标文件提交成功").put("data", toubiaowenjiantijiaoView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ToubiaowenjiantijiaoEntity toubiaowenjiantijiao = toubiaowenjiantijiaoService.selectById(id);
		toubiaowenjiantijiao = toubiaowenjiantijiaoService.selectView(new EntityWrapper<ToubiaowenjiantijiaoEntity>().eq("id", id));
        return R.ok().put("data", toubiaowenjiantijiao);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ToubiaowenjiantijiaoEntity toubiaowenjiantijiao = toubiaowenjiantijiaoService.selectById(id);
		toubiaowenjiantijiao = toubiaowenjiantijiaoService.selectView(new EntityWrapper<ToubiaowenjiantijiaoEntity>().eq("id", id));
        return R.ok().put("data", toubiaowenjiantijiao);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ToubiaowenjiantijiaoEntity toubiaowenjiantijiao, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(toubiaowenjiantijiao);
        toubiaowenjiantijiaoService.insert(toubiaowenjiantijiao);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ToubiaowenjiantijiaoEntity toubiaowenjiantijiao, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(toubiaowenjiantijiao);
        toubiaowenjiantijiaoService.insert(toubiaowenjiantijiao);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ToubiaowenjiantijiaoEntity toubiaowenjiantijiao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(toubiaowenjiantijiao);
        toubiaowenjiantijiaoService.updateById(toubiaowenjiantijiao);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        toubiaowenjiantijiaoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
