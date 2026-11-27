package com.study.ex.controller;

import com.study.ex.dto.request.ArticleCreateRequest;
import com.study.ex.dto.request.ArticleUpdateRequest;
import com.study.ex.dto.response.ArticleResponse;
import com.study.ex.service.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class BlogController {

    private final BlogService blogService;

    @PostMapping
    public ResponseEntity<ArticleResponse> create(
            @RequestBody ArticleCreateRequest request
            ){
        ArticleResponse response = blogService.create(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponse> get(
            @PathVariable Long id
    ){
        return ResponseEntity.ok(blogService.get(id));
    }

    @GetMapping
    public ResponseEntity<List<ArticleResponse>> getList(){
        return ResponseEntity.ok(blogService.getList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ArticleResponse> update(
            @PathVariable Long id,
            @RequestBody ArticleUpdateRequest request
    ){
        return ResponseEntity.ok(blogService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ){
        blogService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
