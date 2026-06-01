package com.re.service.impl;

import com.re.exception.ResourceNotFoundException;
import com.re.service.ElearningService;
import org.springframework.stereotype.Service;

@Service
public class ElearningServiceImpl implements ElearningService {

    @Override
    public String getResource(String id) {
        if ("123".equals(id)) {
            return "Java Web Service Lesson";
        }
        throw new ResourceNotFoundException("Không tìm thấy");
    }
}
