package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhaobiaopingbiaoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhaobiaopingbiaoView;


/**
 * 招标评标
 *
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ZhaobiaopingbiaoService extends IService<ZhaobiaopingbiaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhaobiaopingbiaoView> selectListView(Wrapper<ZhaobiaopingbiaoEntity> wrapper);
   	
   	ZhaobiaopingbiaoView selectView(@Param("ew") Wrapper<ZhaobiaopingbiaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhaobiaopingbiaoEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ZhaobiaopingbiaoEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ZhaobiaopingbiaoEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ZhaobiaopingbiaoEntity> wrapper);



}

