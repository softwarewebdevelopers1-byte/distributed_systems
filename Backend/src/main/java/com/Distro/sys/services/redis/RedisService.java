package com.Distro.sys.services.redis;

import java.time.Duration;
import java.util.Optional;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import tools.jackson.databind.ObjectMapper;

@Service
public class RedisService {
    private StringRedisTemplate redisTemplate;
    private ObjectMapper objectMapper;

    public RedisService(StringRedisTemplate stringRedisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = stringRedisTemplate;
        this.objectMapper = objectMapper;
    }

    public void saveKeyValueWithTtl(String key, String value, Duration Ttl) {
        redisTemplate.opsForValue().set(key, value, Ttl);
    }

    public Optional<String> getRedisKeyValue(String key) {
        return Optional.ofNullable(redisTemplate.opsForValue().get(key));
    }

    public <T> void saveKeyObjectWithTtl(String key, T value, Duration Ttl) {
        String json = objectMapper.writeValueAsString(value);
        redisTemplate.opsForValue().set(key, json, Ttl);
    }

    public <T> Optional<T> getObjectKeyValue(String key, Class<T> classType) {
        try {

            String json = redisTemplate.opsForValue().get(key);
            if (json == null) {
                return Optional.empty();
            }
            return Optional.of(objectMapper.readValue(json, classType));

        } catch (Exception e) {
            redisTemplate.delete(key);
            return Optional.empty();
        }
    }

    public void DeleteRedisKey() {
    }
}
