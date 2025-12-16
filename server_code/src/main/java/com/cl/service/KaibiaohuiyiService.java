package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.KaibiaohuiyiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.KaibiaohuiyiView;


/**
 * 开标会议
 *
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface KaibiaohuiyiService extends IService<KaibiaohuiyiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<KaibiaohuiyiView> selectListView(Wrapper<KaibiaohuiyiEntity> wrapper);
   	
   	KaibiaohuiyiView selectView(@Param("ew") Wrapper<KaibiaohuiyiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<KaibiaohuiyiEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<KaibiaohuiyiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<KaibiaohuiyiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<KaibiaohuiyiEntity> wrapper);



}

