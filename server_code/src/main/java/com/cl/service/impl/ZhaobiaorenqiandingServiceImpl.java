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


import com.cl.dao.ZhaobiaorenqiandingDao;
import com.cl.entity.ZhaobiaorenqiandingEntity;
import com.cl.service.ZhaobiaorenqiandingService;
import com.cl.entity.view.ZhaobiaorenqiandingView;

@Service("zhaobiaorenqiandingService")
public class ZhaobiaorenqiandingServiceImpl extends ServiceImpl<ZhaobiaorenqiandingDao, ZhaobiaorenqiandingEntity> implements ZhaobiaorenqiandingService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhaobiaorenqiandingEntity> page = this.selectPage(
                new Query<ZhaobiaorenqiandingEntity>(params).getPage(),
                new EntityWrapper<ZhaobiaorenqiandingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhaobiaorenqiandingEntity> wrapper) {
		  Page<ZhaobiaorenqiandingView> page =new Query<ZhaobiaorenqiandingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZhaobiaorenqiandingView> selectListView(Wrapper<ZhaobiaorenqiandingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhaobiaorenqiandingView selectView(Wrapper<ZhaobiaorenqiandingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
