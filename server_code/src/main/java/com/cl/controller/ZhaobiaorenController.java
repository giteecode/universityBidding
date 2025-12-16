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

import com.cl.entity.ZhaobiaorenEntity;
import com.cl.entity.view.ZhaobiaorenView;

import com.cl.service.ZhaobiaorenService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 招标人
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
@RestController
@RequestMapping("/zhaobiaoren")
public class ZhaobiaorenController {
    @Autowired
    private ZhaobiaorenService zhaobiaorenService;



	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		ZhaobiaorenEntity u = zhaobiaorenService.selectOne(new EntityWrapper<ZhaobiaorenEntity>().eq("zhaobiaorenzhanghao", username));
        if(u==null || !u.getMima().equals(password)) {
            return R.error("账号或密码不正确");
        }
		String token = tokenService.generateToken(u.getId(), username,"zhaobiaoren",  "招标人" );
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody ZhaobiaorenEntity zhaobiaoren){
    	//ValidatorUtils.validateEntity(zhaobiaoren);
                                                                ZhaobiaorenEntity u = zhaobiaorenService.selectOne(new EntityWrapper<ZhaobiaorenEntity>().eq("zhaobiaorenzhanghao", zhaobiaoren.getZhaobiaorenzhanghao()));
                                    		if(u!=null) {
			return R.error("注册用户已存在");
		}
		Long uId = new Date().getTime();
		zhaobiaoren.setId(uId);
        zhaobiaorenService.insert(zhaobiaoren);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        return R.ok().put("data", zhaobiaorenService.selectView(new EntityWrapper<ZhaobiaorenEntity>().eq("id", id)));
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	ZhaobiaorenEntity u = zhaobiaorenService.selectOne(new EntityWrapper<ZhaobiaorenEntity>().eq("zhaobiaorenzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        u.setMima("123456");
        zhaobiaorenService.updateById(u);
        return R.ok("密码已重置为：123456");
    }






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhaobiaorenEntity zhaobiaoren,
                                                                                                                            HttpServletRequest request){
                                    EntityWrapper<ZhaobiaorenEntity> ew = new EntityWrapper<ZhaobiaorenEntity>();
                                                                                                                                                                                        
        
        
        PageUtils page = zhaobiaorenService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhaobiaoren), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhaobiaorenEntity zhaobiaoren,
		HttpServletRequest request){
        EntityWrapper<ZhaobiaorenEntity> ew = new EntityWrapper<ZhaobiaorenEntity>();

		PageUtils page = zhaobiaorenService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhaobiaoren), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhaobiaorenEntity zhaobiaoren){
       	EntityWrapper<ZhaobiaorenEntity> ew = new EntityWrapper<ZhaobiaorenEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhaobiaoren, "zhaobiaoren")); 
        return R.ok().put("data", zhaobiaorenService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhaobiaorenEntity zhaobiaoren){
        EntityWrapper< ZhaobiaorenEntity> ew = new EntityWrapper< ZhaobiaorenEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhaobiaoren, "zhaobiaoren")); 
		ZhaobiaorenView zhaobiaorenView =  zhaobiaorenService.selectView(ew);
		return R.ok("查询招标人成功").put("data", zhaobiaorenView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhaobiaorenEntity zhaobiaoren = zhaobiaorenService.selectById(id);
		zhaobiaoren = zhaobiaorenService.selectView(new EntityWrapper<ZhaobiaorenEntity>().eq("id", id));
        return R.ok().put("data", zhaobiaoren);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhaobiaorenEntity zhaobiaoren = zhaobiaorenService.selectById(id);
		zhaobiaoren = zhaobiaorenService.selectView(new EntityWrapper<ZhaobiaorenEntity>().eq("id", id));
        return R.ok().put("data", zhaobiaoren);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhaobiaorenEntity zhaobiaoren, HttpServletRequest request){
        if(zhaobiaorenService.selectCount(new EntityWrapper<ZhaobiaorenEntity>().eq("zhaobiaorenzhanghao", zhaobiaoren.getZhaobiaorenzhanghao()))>0) {
            return R.error("招标人账号已存在");
        }
    	zhaobiaoren.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(zhaobiaoren);
        ZhaobiaorenEntity u = zhaobiaorenService.selectOne(new EntityWrapper<ZhaobiaorenEntity>().eq("zhaobiaorenzhanghao", zhaobiaoren.getZhaobiaorenzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		zhaobiaoren.setId(new Date().getTime());
        zhaobiaorenService.insert(zhaobiaoren);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhaobiaorenEntity zhaobiaoren, HttpServletRequest request){
        if(zhaobiaorenService.selectCount(new EntityWrapper<ZhaobiaorenEntity>().eq("zhaobiaorenzhanghao", zhaobiaoren.getZhaobiaorenzhanghao()))>0) {
            return R.error("招标人账号已存在");
        }
    	zhaobiaoren.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(zhaobiaoren);
        ZhaobiaorenEntity u = zhaobiaorenService.selectOne(new EntityWrapper<ZhaobiaorenEntity>().eq("zhaobiaorenzhanghao", zhaobiaoren.getZhaobiaorenzhanghao()));
		if(u!=null) {
			return R.error("用户已存在");
		}
		zhaobiaoren.setId(new Date().getTime());
        zhaobiaorenService.insert(zhaobiaoren);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhaobiaorenEntity zhaobiaoren, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhaobiaoren);
        zhaobiaorenService.updateById(zhaobiaoren);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhaobiaorenService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
