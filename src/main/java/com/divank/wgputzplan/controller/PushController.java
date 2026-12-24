package com.divank.wgputzplan.controller;

import com.divank.wgputzplan.dto.PushSubscriptionRequestDto;
import com.divank.wgputzplan.service.PushService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/push")
public class PushController {

    private final PushService pushService;
    public PushController(PushService pushService){
        this.pushService=pushService;
    }

    @PostMapping("/subscribe")
    public ResponseEntity<Void> subscribe(@Valid @RequestBody PushSubscriptionRequestDto dto){
        pushService.subscribe(dto);
        return ResponseEntity.noContent().build();
    }
}
