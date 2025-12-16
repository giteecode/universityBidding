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


import com.cl.dao.ToubiaorenqiandingDao;
import com.cl.entity.ToubiaorenqiandingEntity;
import com.cl.service.ToubiaorenqiandingService;
import com.cl.entity.view.ToubiaorenqiandingView;

@Service("toubiaorenqiandingService")
public class ToubiaorenqiandingServiceImpl extends ServiceImpl<ToubiaorenqiandingDao, ToubiaorenqiandingEntity> implements ToubiaorenqiandingService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ToubiaorenqiandingEntity> page = this.selectPage(
                new Query<ToubiaorenqiandingEntity>(params).getPage(),
                new EntityWrapper<ToubiaorenqiandingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ToubiaorenqiandingEntity> wrapper) {
		  Page<ToubiaorenqiandingView> page =new Query<ToubiaorenqiandingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ToubiaorenqiandingView> selectListView(Wrapper<ToubiaorenqiandingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ToubiaorenqiandingView selectView(Wrapper<ToubiaorenqiandingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
