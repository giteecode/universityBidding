package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhaobiaorenqiandingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhaobiaorenqiandingView;


/**
 * 招标人签订
 *
 * @author 
 * @email 
 * @date 2025-04-28 22:00:09
 */
public interface ZhaobiaorenqiandingService extends IService<ZhaobiaorenqiandingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhaobiaorenqiandingView> selectListView(Wrapper<ZhaobiaorenqiandingEntity> wrapper);
   	
   	ZhaobiaorenqiandingView selectView(@Param("ew") Wrapper<ZhaobiaorenqiandingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhaobiaorenqiandingEntity> wrapper);
   	
   
}

