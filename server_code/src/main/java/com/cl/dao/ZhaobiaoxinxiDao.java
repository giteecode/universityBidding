package com.cl.dao;

import com.cl.entity.ZhaobiaoxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhaobiaoxinxiView;


/**
 * 招标信息
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ZhaobiaoxinxiDao extends BaseMapper<ZhaobiaoxinxiEntity> {
	
	List<ZhaobiaoxinxiView> selectListView(@Param("ew") Wrapper<ZhaobiaoxinxiEntity> wrapper);

	List<ZhaobiaoxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<ZhaobiaoxinxiEntity> wrapper);
	
	ZhaobiaoxinxiView selectView(@Param("ew") Wrapper<ZhaobiaoxinxiEntity> wrapper);


}
