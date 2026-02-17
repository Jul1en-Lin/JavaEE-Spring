package com.julien.blog.service;

import com.julien.blog.entity.dataobject.BlogInfo;
import com.julien.blog.entity.request.BlogInfoRequest;
import com.julien.blog.entity.response.BlogInfoResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface BlogService {
    List<BlogInfoResponse> getList(List<BlogInfo> blogInfos);

    BlogInfoResponse getBlogDetail(Integer blogId);

    Boolean addBlog(BlogInfoRequest blogInfoRequest);

    Boolean updateBlog(@Valid BlogInfoRequest blogInfoRequest);

    Boolean deleteBlog(Integer id);
}
