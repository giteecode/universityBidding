package com.cl.dao;

import com.cl.entity.ZhaobiaorenEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhaobiaorenView;


/**
 * 招标人
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ZhaobiaorenDao extends BaseMapper<ZhaobiaorenEntity> {
	
	List<ZhaobiaorenView> selectListView(@Param("ew") Wrapper<ZhaobiaorenEntity> wrapper);

	List<ZhaobiaorenView> selectListView(Pagination page,@Param("ew") Wrapper<ZhaobiaorenEntity> wrapper);
	
	ZhaobiaorenView selectView(@Param("ew") Wrapper<ZhaobiaorenEntity> wrapper);


}
