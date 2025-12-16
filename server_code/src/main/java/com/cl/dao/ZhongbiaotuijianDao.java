package com.cl.dao;

import com.cl.entity.ZhongbiaotuijianEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhongbiaotuijianView;


/**
 * 中标推荐
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ZhongbiaotuijianDao extends BaseMapper<ZhongbiaotuijianEntity> {
	
	List<ZhongbiaotuijianView> selectListView(@Param("ew") Wrapper<ZhongbiaotuijianEntity> wrapper);

	List<ZhongbiaotuijianView> selectListView(Pagination page,@Param("ew") Wrapper<ZhongbiaotuijianEntity> wrapper);
	
	ZhongbiaotuijianView selectView(@Param("ew") Wrapper<ZhongbiaotuijianEntity> wrapper);


}
