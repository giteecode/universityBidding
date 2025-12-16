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


import com.cl.dao.KaibiaohuiyiDao;
import com.cl.entity.KaibiaohuiyiEntity;
import com.cl.service.KaibiaohuiyiService;
import com.cl.entity.view.KaibiaohuiyiView;

@Service("kaibiaohuiyiService")
public class KaibiaohuiyiServiceImpl extends ServiceImpl<KaibiaohuiyiDao, KaibiaohuiyiEntity> implements KaibiaohuiyiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<KaibiaohuiyiEntity> page = this.selectPage(
                new Query<KaibiaohuiyiEntity>(params).getPage(),
                new EntityWrapper<KaibiaohuiyiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<KaibiaohuiyiEntity> wrapper) {
		  Page<KaibiaohuiyiView> page =new Query<KaibiaohuiyiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<KaibiaohuiyiView> selectListView(Wrapper<KaibiaohuiyiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public KaibiaohuiyiView selectView(Wrapper<KaibiaohuiyiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<KaibiaohuiyiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<KaibiaohuiyiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<KaibiaohuiyiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
