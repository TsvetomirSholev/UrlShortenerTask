package org.example.service;

import org.example.domain.CreateShortUrlResponse;
import org.example.entity.UrlMappingEntity;
import org.springframework.stereotype.Service;

@Service
public class UrlResponseMapper {
    public CreateShortUrlResponse toCreatedShortUrlResponse(UrlMappingEntity urlMappingEntity) {

        CreateShortUrlResponse createShortUrlResponse = new CreateShortUrlResponse();

        createShortUrlResponse.setCode(urlMappingEntity.getCode());
        createShortUrlResponse.setShortUrl(urlMappingEntity.getShortUrl());
        createShortUrlResponse.setOriginalUrl(urlMappingEntity.getOriginalUrl());

        return createShortUrlResponse;
    }
}
