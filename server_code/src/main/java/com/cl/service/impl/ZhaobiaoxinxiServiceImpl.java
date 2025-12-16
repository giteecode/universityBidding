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


import com.cl.dao.ZhaobiaoxinxiDao;
import com.cl.entity.ZhaobiaoxinxiEntity;
import com.cl.service.ZhaobiaoxinxiService;
import com.cl.entity.view.ZhaobiaoxinxiView;

@Service("zhaobiaoxinxiService")
public class ZhaobiaoxinxiServiceImpl extends ServiceImpl<ZhaobiaoxinxiDao, ZhaobiaoxinxiEntity> implements ZhaobiaoxinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhaobiaoxinxiEntity> page = this.selectPage(
                new Query<ZhaobiaoxinxiEntity>(params).getPage(),
                new EntityWrapper<ZhaobiaoxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhaobiaoxinxiEntity> wrapper) {
		  Page<ZhaobiaoxinxiView> page =new Query<ZhaobiaoxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZhaobiaoxinxiView> selectListView(Wrapper<ZhaobiaoxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhaobiaoxinxiView selectView(Wrapper<ZhaobiaoxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
