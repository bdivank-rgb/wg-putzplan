package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.PushSubscriptionRequestDto;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.entity.PushSubscription;
import com.divank.wgputzplan.exception.ResourceNotFoundException;
import com.divank.wgputzplan.repository.FlatmateRepository;
import com.divank.wgputzplan.repository.PushSubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PushService {

    private final PushSubscriptionRepository pushSubscriptionRepository;
    private final FlatmateRepository flatmateRepository;

    public PushService(PushSubscriptionRepository pushSubscriptionRepository,FlatmateRepository flatmateRepository){
        this.pushSubscriptionRepository=pushSubscriptionRepository;
        this.flatmateRepository=flatmateRepository;
    }

    public void subscribe(PushSubscriptionRequestDto pushSubscriptionRequestDto){
        Flatmate flatmate=flatmateRepository.findById(pushSubscriptionRequestDto.getFlatmateId())
                .orElseThrow(()-> new ResourceNotFoundException("Flatmate not found: " + pushSubscriptionRequestDto.getFlatmateId()));

        Optional<PushSubscription> existing=pushSubscriptionRepository.findByEndpoint(pushSubscriptionRequestDto.getEndpoint());

        PushSubscription subscription;
        if(existing.isPresent()){
            subscription= existing.get();
        }
        else{
            subscription=new PushSubscription();
            subscription.setEndpoint(pushSubscriptionRequestDto.getEndpoint());
            subscription.setCreatedAt(LocalDateTime.now());
        }

        subscription.setFlatmate(flatmate);
        subscription.setP256dh(pushSubscriptionRequestDto.getKeys().getP256dh());
        subscription.setAuth(pushSubscriptionRequestDto.getKeys().getAuth());

        pushSubscriptionRepository.save(subscription);

    }
}
