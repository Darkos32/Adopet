package br.com.alura;

import java.io.IOException;

import br.com.alura.client.ClientHTTP;
import br.com.alura.service.PetsService;

public class ImportarPetsCommand  implements Command{
    @Override
    public void execute() {
        try {
            ClientHTTP client = new ClientHTTP();
            PetsService petsService = new PetsService(client);
            petsService.importarPets();;
        } catch (IOException|InterruptedException e) {
            System.out.println(e.getMessage());
        }
        
    }
}
