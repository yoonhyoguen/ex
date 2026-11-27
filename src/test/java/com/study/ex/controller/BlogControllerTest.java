package com.study.ex.controller;

import com.study.ex.dto.request.ArticleCreateRequest;
import com.study.ex.dto.request.ArticleUpdateRequest;
import com.study.ex.entity.Article;
import com.study.ex.repository.BlogRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class BlogControllerTest {

    @Autowired
    private MockMvc mock;

    @Autowired
    private BlogRepository blogRepository;

    @Autowired
    private JsonMapper jsonMapper;

    @Test
    void createArticle() throws Exception {
        // given
        ArticleCreateRequest request = new ArticleCreateRequest();
        request.setTitle("제목");
        request.setContent("내용");

        // when
        ResultActions result = mock.perform(post("/api/articles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonMapper.writeValueAsString(request)));

        // then
        result.andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("제목"))
                .andExpect(jsonPath("$.content").value("내용"));
    }

    @Test
    void getArticle() throws Exception {
        // given
        Article article = Article.builder()
                .title("제목")
                .content("내용")
                .build();
        Article savedArticle = blogRepository.save(article);

        // when
        ResultActions result = mock.perform(get("/api/articles/{id}", savedArticle.getId()));

        // then
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedArticle.getId()))
                .andExpect(jsonPath("$.title").value("제목"))
                .andExpect(jsonPath("$.content").value("내용"));
    }

    @Test
    void getArticleList() throws Exception {
        // given
        Article article = Article.builder()
                .title("제목")
                .content("내용")
                .build();
        Article savedArticle = blogRepository.save(article);

        // when
        ResultActions result = mock.perform(get("/api/articles"));

        // then
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$[-1].id").value(savedArticle.getId()))
                .andExpect(jsonPath("$[-1].title").value(savedArticle.getTitle()))
                .andExpect(jsonPath("$[-1].content").value(savedArticle.getContent()));
    }

    @Test
    void updateArticle() throws Exception {
        // given
        Article article = Article.builder()
                .title("제목")
                .content("내용")
                .build();
        Article savedArticle = blogRepository.save(article);
        ArticleUpdateRequest request = new ArticleUpdateRequest();
        request.setTitle("수정된 제목");
        request.setContent("수정된 내용");

        // when
        ResultActions result = mock.perform(put("/api/articles/{id}", savedArticle.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonMapper.writeValueAsString(request)));

        // then
        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("수정된 제목"))
                .andExpect(jsonPath("$.content").value("수정된 내용"));
    }

    @Test
    void deleteArticle() throws Exception {
        // given
        Article article = Article.builder()
                .title("제목")
                .content("내용")
                .build();
        Article savedArticle = blogRepository.save(article);

        // when
        ResultActions result = mock.perform(delete("/api/articles/{id}", savedArticle.getId()));

        // then
        result.andExpect(status().isNoContent());
        assertThat(blogRepository.existsById(savedArticle.getId())).isFalse();
    }
}
