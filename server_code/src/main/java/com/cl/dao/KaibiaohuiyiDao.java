package com.cl.dao;

import com.cl.entity.KaibiaohuiyiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaibiaohuiyiView;


/**
 * 开标会议
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface KaibiaohuiyiDao extends BaseMapper<KaibiaohuiyiEntity> {
	
	List<KaibiaohuiyiView> selectListView(@Param("ew") Wrapper<KaibiaohuiyiEntity> wrapper);

	List<KaibiaohuiyiView> selectListView(Pagination page,@Param("ew") Wrapper<KaibiaohuiyiEntity> wrapper);
	
	KaibiaohuiyiView selectView(@Param("ew") Wrapper<KaibiaohuiyiEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KaibiaohuiyiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KaibiaohuiyiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<KaibiaohuiyiEntity> wrapper);



}
