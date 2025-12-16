package com.cl.dao;

import com.cl.entity.PingbiaozhuanjiaEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.PingbiaozhuanjiaView;


/**
 * 评标专家
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface PingbiaozhuanjiaDao extends BaseMapper<PingbiaozhuanjiaEntity> {
	
	List<PingbiaozhuanjiaView> selectListView(@Param("ew") Wrapper<PingbiaozhuanjiaEntity> wrapper);

	List<PingbiaozhuanjiaView> selectListView(Pagination page,@Param("ew") Wrapper<PingbiaozhuanjiaEntity> wrapper);
	
	PingbiaozhuanjiaView selectView(@Param("ew") Wrapper<PingbiaozhuanjiaEntity> wrapper);


}
