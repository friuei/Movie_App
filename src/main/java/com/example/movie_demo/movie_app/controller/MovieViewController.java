package com.example.movie_demo.movie_app.controller;

import com.example.movie_demo.movie_app.service.MovieService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/movies")
public class MovieViewController {
    private final MovieService movieService;

    public MovieViewController(final MovieService movieService){
        this.movieService = movieService;
    }

    @GetMapping
    public String showSearchPage() {
        return "index"; // returns index.html
    }

    @GetMapping("/search")
    public String searchMovies(@RequestParam String q, Model model) {
        var results = movieService.searchMovies(q).block(); // blocking for simplicity
        model.addAttribute("movies", results.getSearch());
        model.addAttribute("query", q);
        return "index";
    }

    @GetMapping("/{id}")
    public String movieDetails(@PathVariable String id, Model model) {
        var movie = movieService.getMovieDetails(id).block();
        model.addAttribute("movie", movie);
        return "details";
    }
}
