package com.example.movie_demo.movie_app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SearchResultDto {
    @JsonProperty("Search")
    private List<MovieDto> search;
}
