package com.study.ex.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter @Setter
public class ArticleCreateRequest {
    private String title;
    private String content;
}
