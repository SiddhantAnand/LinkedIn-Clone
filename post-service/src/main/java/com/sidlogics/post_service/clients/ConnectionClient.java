package com.sidlogics.post_service.clients;

import com.sidlogics.post_service.dto.PersonDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "connection-service", path = "/connections")
public interface ConnectionClient {
    @GetMapping("/core/first-degree")
    List<PersonDto> getFirstConnection();
}
