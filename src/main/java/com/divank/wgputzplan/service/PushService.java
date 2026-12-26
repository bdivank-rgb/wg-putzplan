package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.PushSubscriptionRequestDto;
import com.divank.wgputzplan.entity.Flatmate;
import com.divank.wgputzplan.entity.PushSubscription;
import com.divank.wgputzplan.exception.ResourceNotFoundException;
import com.divank.wgputzplan.repository.FlatmateRepository;
import com.divank.wgputzplan.repository.PushSubscriptionRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PushService {

    private final PushSubscriptionRepository pushSubscriptionRepository;
    private final FlatmateRepository flatmateRepository;
    private final nl.martijndwars.webpush.PushService webPushSender;

    public PushService(PushSubscriptionRepository pushSubscriptionRepository,FlatmateRepository flatmateRepository,
                       @Value("${app.push.public-key}")
                       String publicKey,@Value("${app.push.private-key}")
                       String privateKey,@Value("${app.push.subject}") String subject){
        this.pushSubscriptionRepository=pushSubscriptionRepository;
        this.flatmateRepository=flatmateRepository;

        java.security.Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());

        try {
            this.webPushSender = new nl.martijndwars.webpush.PushService(publicKey, privateKey, subject);
        } catch (java.security.GeneralSecurityException e) {
            throw new IllegalStateException("Invalid VAPID keys", e);
        }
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
    public void sendToFlatmate(Long flatmateId,String message){
        List<PushSubscription> subscriptions=pushSubscriptionRepository.findByFlatmateId(flatmateId);

        for(PushSubscription subs:subscriptions){
            try{
                nl.martijndwars.webpush.Notification notification=new nl.martijndwars.webpush.Notification(subs.getEndpoint(), subs.getP256dh(),subs.getAuth(),message);
                webPushSender.send(notification);
            }
            catch(Exception e){
                System.err.println("Push failed for " + subs.getEndpoint() + ": " + e.getMessage());
            }

        }

    }
}
