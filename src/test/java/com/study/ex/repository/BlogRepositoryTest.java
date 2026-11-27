package com.study.ex.repository;

import com.study.ex.entity.Article;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BlogRepositoryTest {

    @Autowired
    private BlogRepository blogRepository;

    @Test
    void save() {
        // given
        Article article = Article.builder()
                .title("제목")
                .content("내용")
                .build();

        // when
        Article savedArticle = blogRepository.save(article);

        // then
        assertThat(savedArticle).isNotNull();
        assertThat(savedArticle.getTitle()).isEqualTo("제목");
        assertThat(savedArticle.getContent()).isEqualTo("내용");
    }

    @Test
    void findById() {
        // given
        Article article = Article.builder()
                .title("제목")
                .content("내용")
                .build();
        Article savedArticle = blogRepository.save(article);

        // when
        Optional<Article> foundArticle = blogRepository.findById(savedArticle.getId());

        // then
        assertThat(foundArticle).isPresent();
        assertThat(foundArticle.get().getTitle()).isEqualTo("제목");
        assertThat(foundArticle.get().getContent()).isEqualTo("내용");
    }

    @Test
    void findAll() {
        // given
        blogRepository.save(Article.builder()
                .title("제목1")
                .content("내용1")
                .build());
        blogRepository.save(Article.builder()
                .title("제목2")
                .content("내용2")
                .build());

        // when
        List<Article> articles = blogRepository.findAll();

        // then
        assertThat(articles)
                .extracting(Article::getTitle)
                .contains("제목1", "제목2");
    }

    @Test
    void update() {
        // given
        Article article = Article.builder()
                .title("제목")
                .content("내용")
                .build();
        Article savedArticle = blogRepository.save(article);

        // when
        savedArticle.update("수정된 제목", "수정된 내용");
        blogRepository.flush();

        // then
        Article updatedArticle = blogRepository.findById(savedArticle.getId()).orElseThrow();
        assertThat(updatedArticle.getTitle()).isEqualTo("수정된 제목");
        assertThat(updatedArticle.getContent()).isEqualTo("수정된 내용");
    }

    @Test
    void delete() {
        // given
        Article article = Article.builder()
                .title("제목")
                .content("내용")
                .build();
        Article savedArticle = blogRepository.save(article);

        // when
        blogRepository.delete(savedArticle);
        blogRepository.flush();

        // then
        assertThat(blogRepository.findById(savedArticle.getId())).isEmpty();
    }
}
