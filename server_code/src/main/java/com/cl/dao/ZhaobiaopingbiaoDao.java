package com.cl.dao;

import com.cl.entity.ZhaobiaopingbiaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhaobiaopingbiaoView;


/**
 * 招标评标
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ZhaobiaopingbiaoDao extends BaseMapper<ZhaobiaopingbiaoEntity> {
	
	List<ZhaobiaopingbiaoView> selectListView(@Param("ew") Wrapper<ZhaobiaopingbiaoEntity> wrapper);

	List<ZhaobiaopingbiaoView> selectListView(Pagination page,@Param("ew") Wrapper<ZhaobiaopingbiaoEntity> wrapper);
	
	ZhaobiaopingbiaoView selectView(@Param("ew") Wrapper<ZhaobiaopingbiaoEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhaobiaopingbiaoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhaobiaopingbiaoEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<ZhaobiaopingbiaoEntity> wrapper);



}
