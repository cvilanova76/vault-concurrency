package com.example.java_vault;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Slf4j
@Service
public class VaultCommunicationService {

    private final BlockingQueue<String> dataStream = new LinkedBlockingQueue<>(10);

    @Async
    public void pipBoySender() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                String msg = "☢️ Nível de Radiação: " + new Random().nextInt(100) + " RADs";
                dataStream.put(msg); 
                log.info("📱 [Pip-Boy] Sinal enviado para a fila.");
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("🚨 Conexão com Pip-Boy interrompida!");
        } catch (Exception e) {
            log.error("❌ Erro no sensor: {}", e.getMessage());
        }
    }

    @Async
    public void terminalReceiver() {
        try {
            while (true) {
                String msg = dataStream.take(); 
                log.info("🖥️ [Terminal Log]: {}", msg);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}