package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.ZhaobiaopingbiaoDao;
import com.cl.entity.ZhaobiaopingbiaoEntity;
import com.cl.service.ZhaobiaopingbiaoService;
import com.cl.entity.view.ZhaobiaopingbiaoView;

@Service("zhaobiaopingbiaoService")
public class ZhaobiaopingbiaoServiceImpl extends ServiceImpl<ZhaobiaopingbiaoDao, ZhaobiaopingbiaoEntity> implements ZhaobiaopingbiaoService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhaobiaopingbiaoEntity> page = this.selectPage(
                new Query<ZhaobiaopingbiaoEntity>(params).getPage(),
                new EntityWrapper<ZhaobiaopingbiaoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhaobiaopingbiaoEntity> wrapper) {
		  Page<ZhaobiaopingbiaoView> page =new Query<ZhaobiaopingbiaoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZhaobiaopingbiaoView> selectListView(Wrapper<ZhaobiaopingbiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhaobiaopingbiaoView selectView(Wrapper<ZhaobiaopingbiaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ZhaobiaopingbiaoEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ZhaobiaopingbiaoEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ZhaobiaopingbiaoEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
