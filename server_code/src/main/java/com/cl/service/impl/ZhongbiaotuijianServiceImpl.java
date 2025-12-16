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


import com.cl.dao.ZhongbiaotuijianDao;
import com.cl.entity.ZhongbiaotuijianEntity;
import com.cl.service.ZhongbiaotuijianService;
import com.cl.entity.view.ZhongbiaotuijianView;

@Service("zhongbiaotuijianService")
public class ZhongbiaotuijianServiceImpl extends ServiceImpl<ZhongbiaotuijianDao, ZhongbiaotuijianEntity> implements ZhongbiaotuijianService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhongbiaotuijianEntity> page = this.selectPage(
                new Query<ZhongbiaotuijianEntity>(params).getPage(),
                new EntityWrapper<ZhongbiaotuijianEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhongbiaotuijianEntity> wrapper) {
		  Page<ZhongbiaotuijianView> page =new Query<ZhongbiaotuijianView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZhongbiaotuijianView> selectListView(Wrapper<ZhongbiaotuijianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhongbiaotuijianView selectView(Wrapper<ZhongbiaotuijianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
