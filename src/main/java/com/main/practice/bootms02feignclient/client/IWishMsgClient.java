package com.main.practice.bootms02feignclient.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="BootMS01-DiscoveryClientProducer")
public interface IWishMsgClient {

    @GetMapping("/wish-api/display")
    public ResponseEntity<String> display();
}
