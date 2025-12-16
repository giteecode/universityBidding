package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ToubiaorenEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ToubiaorenView;


/**
 * 投标人
 *
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ToubiaorenService extends IService<ToubiaorenEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ToubiaorenView> selectListView(Wrapper<ToubiaorenEntity> wrapper);
   	
   	ToubiaorenView selectView(@Param("ew") Wrapper<ToubiaorenEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ToubiaorenEntity> wrapper);
   	
   
}

