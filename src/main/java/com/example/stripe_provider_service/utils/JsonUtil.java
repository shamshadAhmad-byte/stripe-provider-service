package com.example.stripe_provider_service.utils;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import com.example.stripe_provider_service.constant.ErrorCodeEnum;
import com.example.stripe_provider_service.exception.ValidationException;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
@Component 
public class JsonUtil {
    private final ObjectMapper objectMapper;

    public JsonUtil(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public String convertObjectToJson(Object value) {
        try {
            String json = objectMapper.writeValueAsString(value);
            JsonNode jsonNode = objectMapper.readTree(json);
            return objectMapper.writeValueAsString(jsonNode);
        } catch (Exception e) {
            ErrorCodeEnum error = ErrorCodeEnum.INVALID_JSON_FORMAT;
            throw new ValidationException(error.getErrorCode(), error.getErrorMessage(),400);
        }
    }

    public  <T> T convertJsonToObject(String json, Class<T> targetClass) {
        try {
            return objectMapper.readValue(json, targetClass);
        } catch (Exception e) {
            ErrorCodeEnum error = ErrorCodeEnum.INVALID_JSON_FORMAT;
            throw new ValidationException(error.getErrorCode(), error.getErrorMessage(), 400);
        }
    }
}
