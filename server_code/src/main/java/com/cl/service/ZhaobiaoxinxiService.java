package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhaobiaoxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhaobiaoxinxiView;


/**
 * 招标信息
 *
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ZhaobiaoxinxiService extends IService<ZhaobiaoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhaobiaoxinxiView> selectListView(Wrapper<ZhaobiaoxinxiEntity> wrapper);
   	
   	ZhaobiaoxinxiView selectView(@Param("ew") Wrapper<ZhaobiaoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhaobiaoxinxiEntity> wrapper);
   	
   
}

