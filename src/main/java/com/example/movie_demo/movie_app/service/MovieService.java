package com.example.movie_demo.movie_app.service;

import com.example.movie_demo.movie_app.dto.MovieDto;
import com.example.movie_demo.movie_app.dto.SearchResultDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class MovieService {
    private final String baseUrl;
    private final String apiKey;
    private final WebClient webClient;

    @Autowired
    public MovieService(@Value("${movies.api.url}") String baseUrl, @Value("${movies.api.key}") String apikey){
        this.baseUrl = baseUrl;
        this.apiKey = apikey;
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public Mono<MovieDto> getMovieDetails(String imdbId){
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("i", imdbId)
                        .queryParam("apikey", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(MovieDto.class);
    }

    public Mono<SearchResultDto> searchMovies(String title){
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("s", title)
                        .queryParam("apikey", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(SearchResultDto.class);
    }
}
