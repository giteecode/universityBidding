package com.cl.dao;

import com.cl.entity.ToubiaorenEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ToubiaorenView;


/**
 * 投标人
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ToubiaorenDao extends BaseMapper<ToubiaorenEntity> {
	
	List<ToubiaorenView> selectListView(@Param("ew") Wrapper<ToubiaorenEntity> wrapper);

	List<ToubiaorenView> selectListView(Pagination page,@Param("ew") Wrapper<ToubiaorenEntity> wrapper);
	
	ToubiaorenView selectView(@Param("ew") Wrapper<ToubiaorenEntity> wrapper);


}
