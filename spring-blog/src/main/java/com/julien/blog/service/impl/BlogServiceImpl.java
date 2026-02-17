package com.julien.blog.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.julien.blog.common.constants.Constants;
import com.julien.blog.common.exception.BlogException;
import com.julien.blog.entity.dataobject.BlogInfo;
import com.julien.blog.entity.request.BlogInfoRequest;
import com.julien.blog.entity.response.BlogInfoResponse;
import com.julien.blog.mapper.BlogInfoMapper;
import com.julien.blog.service.BlogService;
import com.julien.blog.common.utils.BeanTransfer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;
@Slf4j
@Service
public class BlogServiceImpl implements BlogService {
    @Autowired
    private BlogInfoMapper blogInfoMapper;
    @Override
    public List<BlogInfoResponse> getList(List<BlogInfo> blogInfos) {
        // 非空判断
        if (blogInfos == null || blogInfos.isEmpty()) return null;

        // 获得blogInfos流 重新写入
        Stream<BlogInfoResponse> stream = blogInfos.stream().map(blogInfo -> {
            // 将BlogInfo类转换成BlogInfoResponse类 提取部分博客的信息显示返回前端
            return BeanTransfer.transfer(blogInfo);
        });
        // 再把流转换成List
//        return stream.collect(Collectors.toList()); // 返回的列表可修改
        return stream.toList(); // 返回的列表不可修改，安全性更高
    }

    @Override
    public BlogInfoResponse getBlogDetail(Integer blogId) {
        BlogInfo blogInfo = getBlogInfo(blogId);
        return BeanTransfer.transfer(blogInfo);
    }

    @Override
    public Boolean addBlog(BlogInfoRequest blogInfoRequest) {
        if (blogInfoRequest == null) return false;
        // 将 blogInfoRequest 转为 BlogInfo,插入数据库
        BlogInfo blogInfo = BeanTransfer.transfer(blogInfoRequest);
        try {
            int result = blogInfoMapper.insert(blogInfo);
            if (result == 1) return true;
        } catch (Exception e) {
            throw new BlogException("添加博客失败");
        }
        return false;
    }

    @Override
    public Boolean updateBlog(BlogInfoRequest blogInfoRequest) {
        if (blogInfoRequest == null || blogInfoRequest.getUserId() < 0) return false;
        BlogInfo blogInfo = BeanTransfer.transfer(blogInfoRequest);
        try {
            int result = blogInfoMapper.updateById(blogInfo);
            if (result == 1) return true;
        }catch (Exception e) {
            throw new BlogException("博客更新失败");
        }
        return false;
    }

    @Override
    public Boolean deleteBlog(Integer id) {
        BlogInfo blogInfo = new BlogInfo();
        blogInfo.setId(id);
        try {
            int result = blogInfoMapper.update(new LambdaUpdateWrapper<BlogInfo>()
                    .set(BlogInfo::getDeleteFlag, Constants.DELETED)
                    .eq(BlogInfo::getId, blogInfo.getId()));
            if (result == 1) return true;
        }catch (Exception e) {
            throw new BlogException("博客删除失败");
        }
        return false;
    }


    // 公共功能部分
    public BlogInfo getBlogInfo(Integer blogId) {
        BlogInfo blogInfo = blogInfoMapper.selectOne(new QueryWrapper<BlogInfo>().lambda()
                .eq(BlogInfo::getId,blogId)
                .eq(BlogInfo::getDeleteFlag, Constants.UN_DELETED));
        log.info("blogInfo:{}",blogInfo);
        if (blogInfo == null || blogInfo.getId() < 0)
            throw new BlogException("博客不存在");
        return blogInfo;
    }
}
