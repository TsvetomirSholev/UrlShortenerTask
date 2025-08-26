package org.example.controller;

import org.example.domain.CreateShortUrlRequest;
import org.example.domain.CreateShortUrlResponse;
import org.example.entity.UrlMappingEntity;
import org.example.service.UrlResponseMapper;
import org.example.service.UrlShortenerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class UrlShortenerController {

    private final UrlShortenerService urlShortenerService;

    private final UrlResponseMapper urlResponseMapper;

    public UrlShortenerController(UrlShortenerService urlShortenerService, UrlResponseMapper urlResponseMapper) {
        this.urlShortenerService = urlShortenerService;
        this.urlResponseMapper = urlResponseMapper;
    }

    @PostMapping("/api/shorten")
    public ResponseEntity<CreateShortUrlResponse> createShortUrl(@RequestBody CreateShortUrlRequest createShortUrlRequest) {

        UrlMappingEntity urlMappingEntity = urlShortenerService.createShortUrlMapping(createShortUrlRequest);
        CreateShortUrlResponse createShortUrlResponse = urlResponseMapper.toCreatedShortUrlResponse(urlMappingEntity);

        return ResponseEntity.status(HttpStatus.CREATED).body(createShortUrlResponse);
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> resolveShortUrl(@PathVariable String code) {
        return ResponseEntity.status(HttpStatus.MOVED_PERMANENTLY)
                .location(URI.create(urlShortenerService.retrieveOriginalUrlByCode(code))).build();
    }
}