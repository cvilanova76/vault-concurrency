package main

import (
	"errors"
	"fmt"
	"log/slog"
	"math/rand"
	"time"
)

const terminalErrorMsg = "❌ [Terminal] Erro fatal de hardware"

func main() {
	slog.Info("☢️ Sistema de Monitoramento do Vault iniciado...")
	VaultMonitor()
}

func VaultMonitor() {
	// Canal de dados para comunicação entre o Pip-Boy e o Terminal
	dataStream := make(chan string)

	// Goroutine do Pip-Boy (Emissor)
	go func() {
		defer close(dataStream)
		for i := 0; i < 10; i++ {
			msg, err := lerSensorPipBoy()

			if err != nil {
				// Tratamento de erro explícito com log estruturado
				slog.Warn("⚠️ [Pip-Boy] Falha na leitura", "erro", err)
				time.Sleep(500 * time.Millisecond)
				continue
			}

			slog.Info("📱 [Pip-Boy] Sinal enviado")
			dataStream <- msg
			time.Sleep(time.Second)
		}
	}()

	// Loop principal (Receptor/Terminal)
	for msg := range dataStream {
		err := processarNoTerminal(msg)
		if err != nil {
			slog.Error(terminalErrorMsg, "erro", err)
			return
		}
		slog.Info("🖥️ [Terminal Log]", "status", msg)
	}

	slog.Info("✅ Monitoramento finalizado com sucesso.")
}

func lerSensorPipBoy() (string, error) {
	// Simula 20% de chance de erro de leitura
	if rand.Float32() < 0.2 {
		return "", errors.New("sensor obstruído por poeira atômica")
	}
	slog.Error(terminalErrorMsg, "erro", errors.New("sensor obstruído por poeira atômica"))
	return fmt.Sprintf("%d RADs", rand.Intn(100)), nil
}

func processarNoTerminal(msg string) error {
	// Simula uma falha rara no hardware do terminal
	if rand.Float32() < 0.05 {
		return errors.New("curto-circuito no painel principal")
	}
	slog.Error(terminalErrorMsg, "erro", errors.New("curto-circuito no painel principal"))
	return nil
}
