package com.cl.dao;

import com.cl.entity.ZhaobiaorenqiandingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhaobiaorenqiandingView;


/**
 * 招标人签订
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ZhaobiaorenqiandingDao extends BaseMapper<ZhaobiaorenqiandingEntity> {
	
	List<ZhaobiaorenqiandingView> selectListView(@Param("ew") Wrapper<ZhaobiaorenqiandingEntity> wrapper);

	List<ZhaobiaorenqiandingView> selectListView(Pagination page,@Param("ew") Wrapper<ZhaobiaorenqiandingEntity> wrapper);
	
	ZhaobiaorenqiandingView selectView(@Param("ew") Wrapper<ZhaobiaorenqiandingEntity> wrapper);


}
