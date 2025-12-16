package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.PingbiaozhuanjiaEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.PingbiaozhuanjiaView;


/**
 * 评标专家
 *
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface PingbiaozhuanjiaService extends IService<PingbiaozhuanjiaEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<PingbiaozhuanjiaView> selectListView(Wrapper<PingbiaozhuanjiaEntity> wrapper);
   	
   	PingbiaozhuanjiaView selectView(@Param("ew") Wrapper<PingbiaozhuanjiaEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<PingbiaozhuanjiaEntity> wrapper);
   	
   
}

