package com.example.java_vault;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.beans.factory.annotation.Autowired;

@SpringBootApplication
@EnableAsync // Habilita o suporte a processamento assíncrono
public class JavaVaultApplication {

    @Autowired
    private VaultCommunicationService vaultService;

    public static void main(String[] args) {
        SpringApplication.run(JavaVaultApplication.class, args);
    }

    // Este método dispara a simulação assim que o Spring terminar de subir
    @EventListener(ApplicationReadyEvent.class)
    public void startup() {
        vaultService.pipBoySender();
        vaultService.terminalReceiver();
    }
}