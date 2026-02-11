package com.julien.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.julien.blog.entity.dataobject.BlogInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BlogInfoMapper extends BaseMapper<BlogInfo> {
}
