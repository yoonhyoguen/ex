package com.study.ex.service;

import com.study.ex.dto.request.ArticleCreateRequest;
import com.study.ex.dto.request.ArticleUpdateRequest;
import com.study.ex.dto.response.ArticleResponse;
import com.study.ex.entity.Article;
import com.study.ex.exception.ArticleNotFoundException;
import com.study.ex.repository.BlogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BlogServiceImpl implements BlogService {

    private final BlogRepository blogRepository;

    @Override
    public ArticleResponse create(ArticleCreateRequest request){
        Article article = Article.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .build();
        Article savedArticle = blogRepository.save(article);
        return ArticleResponse.from(savedArticle);
    }

    @Override
    public ArticleResponse get(Long id) {
        Article article = blogRepository
                .findById(id).orElseThrow(() -> new ArticleNotFoundException());
        return ArticleResponse.from(article);
    }

    @Override
    public List<ArticleResponse> getList() {
        return blogRepository.findAll().stream()
                .map(ArticleResponse::from)
                .toList();
    }

    @Transactional
    @Override
    public ArticleResponse update(Long id, ArticleUpdateRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new ArticleNotFoundException());
        article.update(request.getTitle(), request.getContent());
        // updatedAt은 flush 시점에 갱신되므로 응답 생성 전에 flush
        blogRepository.flush();
        return ArticleResponse.from(article);
    }

    @Transactional
    @Override
    public void delete(Long id){
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new ArticleNotFoundException());
        blogRepository.delete(article);
    }
}
