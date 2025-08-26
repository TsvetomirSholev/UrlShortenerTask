package org.example.service;

import org.example.domain.CreateShortUrlRequest;
import org.example.entity.UrlMappingEntity;
import org.example.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class UrlShortenerService {

    private static final String BASE_URL = "http://localhost:5000/";

    private static final int BASE_LENGTH = 7;

    private static final int REGENERATION_ATTEMPTS = 5;

    private static final String SYMBOLS = "aRSy01GHZBC89sLPQ2crAz6b7xJKfgYlmnMITUdVWXuvwDEFethijk5opq34NO";

    private final SecureRandom secureRandom = new SecureRandom();

    private final UrlMappingRepository urlMappingRepository;

    public UrlShortenerService(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }

    public UrlMappingEntity createShortUrlMapping(CreateShortUrlRequest createShortUrlRequest) {
        // Add handling for empty code;
        String code = generateUniqueCode();

        UrlMappingEntity created = new UrlMappingEntity();

        created.setCode(code);
        created.setShortUrl(BASE_URL + code);
        created.setOriginalUrl(createShortUrlRequest.getUrl());
        created.setCreationDate(LocalDateTime.now());
        created.setExpirationDate(LocalDateTime.now().plusYears(10L));

        urlMappingRepository.save(created);

        return created;
    }

    public String retrieveOriginalUrlByCode(String code){
        return urlMappingRepository.findByCode(code)
                .orElseThrow(()-> new RuntimeException("Url not found in database!")).getOriginalUrl();
    }

    private String generateUniqueCode() {
        String candidate = "";
        for (int i = 0; i < REGENERATION_ATTEMPTS; i++) {
            candidate = generateCode(BASE_LENGTH + i);
            if (!urlMappingRepository.existsByCode(candidate)){
                return candidate;
            }
        }
        return candidate;
    }

    private String generateCode(int codeLength) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < codeLength; i++) {
            stringBuilder.append(SYMBOLS.charAt(secureRandom.nextInt(SYMBOLS.length())));
        }
        return stringBuilder.toString();
    }
}
