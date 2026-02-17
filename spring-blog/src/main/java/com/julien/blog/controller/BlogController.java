package com.julien.blog.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.julien.blog.common.constants.Constants;
import com.julien.blog.entity.dataobject.BlogInfo;
import com.julien.blog.entity.request.BlogInfoRequest;
import com.julien.blog.entity.response.BlogInfoResponse;
import com.julien.blog.entity.response.Result;
import com.julien.blog.mapper.BlogInfoMapper;
import com.julien.blog.service.BlogService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/blog")
public class BlogController {
    @Autowired
    private BlogInfoMapper blogInfoMapper;
    @Autowired
    private BlogService blogService;

    @GetMapping("/getList")
    public Object getList() {
        List<BlogInfo> blogInfos = blogInfoMapper.selectList(new QueryWrapper<BlogInfo>()
                .lambda().eq(BlogInfo::getDeleteFlag, Constants.UN_DELETED)
                .orderByDesc(BlogInfo::getId));
        List<BlogInfoResponse> list = blogService.getList(blogInfos);
        return list == null ? Result.fail("图书为空") : list;
    }

    @GetMapping("/getBlogDetail")
    public BlogInfoResponse getBlogDetail(@NotNull(message = "博客id不能为空") Integer blogId) {
//        if (blogId == null || blogId <= 0) return null;
        return blogService.getBlogDetail(blogId);
    }

    @PostMapping("/addBlog")
    public Boolean addBlog(@RequestBody @Valid BlogInfoRequest blogInfoRequest) {
        log.info("添加博客");
        return blogService.addBlog(blogInfoRequest);
    }

    @PostMapping("/update")
    public Boolean updateBlog(@RequestBody @Valid BlogInfoRequest blogInfoRequest) {
        log.info("更新博客");
        return blogService.updateBlog(blogInfoRequest);
    }

    @PostMapping("/delete")
    public Boolean deleteBlog(Integer id) {
        log.info("删除博客，博客id为：{}",id);
        return blogService.deleteBlog(id);
    }
}
