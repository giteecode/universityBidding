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


import com.cl.dao.ToubiaowenjiantijiaoDao;
import com.cl.entity.ToubiaowenjiantijiaoEntity;
import com.cl.service.ToubiaowenjiantijiaoService;
import com.cl.entity.view.ToubiaowenjiantijiaoView;

@Service("toubiaowenjiantijiaoService")
public class ToubiaowenjiantijiaoServiceImpl extends ServiceImpl<ToubiaowenjiantijiaoDao, ToubiaowenjiantijiaoEntity> implements ToubiaowenjiantijiaoService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ToubiaowenjiantijiaoEntity> page = this.selectPage(
                new Query<ToubiaowenjiantijiaoEntity>(params).getPage(),
                new EntityWrapper<ToubiaowenjiantijiaoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ToubiaowenjiantijiaoEntity> wrapper) {
		  Page<ToubiaowenjiantijiaoView> page =new Query<ToubiaowenjiantijiaoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ToubiaowenjiantijiaoView> selectListView(Wrapper<ToubiaowenjiantijiaoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ToubiaowenjiantijiaoView selectView(Wrapper<ToubiaowenjiantijiaoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
