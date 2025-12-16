package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ToubiaowenjiantijiaoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ToubiaowenjiantijiaoView;


/**
 * 投标文件提交
 *
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ToubiaowenjiantijiaoService extends IService<ToubiaowenjiantijiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ToubiaowenjiantijiaoView> selectListView(Wrapper<ToubiaowenjiantijiaoEntity> wrapper);
   	
   	ToubiaowenjiantijiaoView selectView(@Param("ew") Wrapper<ToubiaowenjiantijiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ToubiaowenjiantijiaoEntity> wrapper);
   	
   
}

