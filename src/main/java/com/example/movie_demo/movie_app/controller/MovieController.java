package com.example.movie_demo.movie_app.controller;

import com.example.movie_demo.movie_app.dto.MovieDto;
import com.example.movie_demo.movie_app.dto.SearchResultDto;
import com.example.movie_demo.movie_app.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MovieController {
    private final MovieService movieService;

    @Autowired
    public MovieController(final MovieService movieService){
        this.movieService = movieService;
    }

    @GetMapping("/search")
    public Mono<SearchResultDto> search(@RequestParam String q){
        return movieService.searchMovies(q);
    }

    @GetMapping("/{id}")
    public Mono<MovieDto> getDetails(@PathVariable String id){
        return movieService.getMovieDetails(id);
    }
}
