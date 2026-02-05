package br.com.alura;

import java.io.IOException;

import br.com.alura.client.ClientHTTP;
import br.com.alura.service.AbrigoService;

public class ListarAbrigosCommand implements Command {
    @Override
    public void execute() {
        try {
            ClientHTTP client = new ClientHTTP();
            AbrigoService abrigoService = new AbrigoService(client);
            abrigoService.listarAbrigos();    
        } catch (IOException|InterruptedException e) {
            System.out.println(e.getMessage());
        }
        
    }
}
