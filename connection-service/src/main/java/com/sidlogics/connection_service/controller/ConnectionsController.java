package com.sidlogics.connection_service.controller;

import com.sidlogics.connection_service.auth.UserContextHolder;
import com.sidlogics.connection_service.entity.Person;
import com.sidlogics.connection_service.service.ConnectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/core")
@RequiredArgsConstructor
public class ConnectionsController {

    private final ConnectionService connectionService;

    @GetMapping("/first-degree")
    public ResponseEntity<List<Person>> getFirstConnections() {
        return ResponseEntity.ok(connectionService.getFirstDegreeConnections());
    }
}
