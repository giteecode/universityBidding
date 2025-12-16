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


import com.cl.dao.PingbiaozhuanjiaDao;
import com.cl.entity.PingbiaozhuanjiaEntity;
import com.cl.service.PingbiaozhuanjiaService;
import com.cl.entity.view.PingbiaozhuanjiaView;

@Service("pingbiaozhuanjiaService")
public class PingbiaozhuanjiaServiceImpl extends ServiceImpl<PingbiaozhuanjiaDao, PingbiaozhuanjiaEntity> implements PingbiaozhuanjiaService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<PingbiaozhuanjiaEntity> page = this.selectPage(
                new Query<PingbiaozhuanjiaEntity>(params).getPage(),
                new EntityWrapper<PingbiaozhuanjiaEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<PingbiaozhuanjiaEntity> wrapper) {
		  Page<PingbiaozhuanjiaView> page =new Query<PingbiaozhuanjiaView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<PingbiaozhuanjiaView> selectListView(Wrapper<PingbiaozhuanjiaEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PingbiaozhuanjiaView selectView(Wrapper<PingbiaozhuanjiaEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
