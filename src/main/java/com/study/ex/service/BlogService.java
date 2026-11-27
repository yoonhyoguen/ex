package com.study.ex.service;

import com.study.ex.dto.request.ArticleCreateRequest;
import com.study.ex.dto.request.ArticleUpdateRequest;
import com.study.ex.dto.response.ArticleResponse;

import java.util.List;

public interface BlogService {
    ArticleResponse create(ArticleCreateRequest request);

    ArticleResponse get(Long id);

    List<ArticleResponse> getList();

    ArticleResponse update(Long id, ArticleUpdateRequest request);

    void delete(Long id);
}
