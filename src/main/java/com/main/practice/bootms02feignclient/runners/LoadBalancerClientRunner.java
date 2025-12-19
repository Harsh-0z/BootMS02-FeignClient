package com.main.practice.bootms02feignclient.runners;

import com.main.practice.bootms02feignclient.client.IWishMsgClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoadBalancerClientRunner implements CommandLineRunner {

    // Inject the Interface, not a manually written Consumer class
    private final IWishMsgClient wishMsgClient;

    @Override
    public void run(String... args) throws Exception {
        // No manual URL building or instance picking needed!
        ResponseEntity<String> output = wishMsgClient.display();
        System.out.println("Message from Producer: " + output.getBody());
    }
}