package com.cl.dao;

import com.cl.entity.ToubiaowenjiantijiaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ToubiaowenjiantijiaoView;


/**
 * 投标文件提交
 * 
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ToubiaowenjiantijiaoDao extends BaseMapper<ToubiaowenjiantijiaoEntity> {
	
	List<ToubiaowenjiantijiaoView> selectListView(@Param("ew") Wrapper<ToubiaowenjiantijiaoEntity> wrapper);

	List<ToubiaowenjiantijiaoView> selectListView(Pagination page,@Param("ew") Wrapper<ToubiaowenjiantijiaoEntity> wrapper);
	
	ToubiaowenjiantijiaoView selectView(@Param("ew") Wrapper<ToubiaowenjiantijiaoEntity> wrapper);


}
