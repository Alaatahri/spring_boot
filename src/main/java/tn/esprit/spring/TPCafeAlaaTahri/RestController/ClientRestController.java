package tn.esprit.spring.TPCafeAlaaTahri.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.TPCafeAlaaTahri.entities.Client;
import tn.esprit.spring.TPCafeAlaaTahri.services.IClientService;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientRestController {
    @Autowired
    private IClientService clientService;

    @GetMapping
    public List<Client> GETallClient() {
        return clientService.selectAllClients();
    }

    @PostMapping
    public Client PostClient(@RequestBody Client client) {
        return clientService.addClient(client);
    }

    @PostMapping("/addlist")
    public List<Client> PutallClient(@RequestBody List<Client> clients) {
        return clientService.saveClients(clients);
    }

    @GetMapping("/{id}")
    public Client GetClientById(@PathVariable long id) {
        return clientService.selectClientById(id);
    }

    @GetMapping("/selectedId")
    public Client GetSelectedClientById(@RequestParam long id) {
        return clientService.selectClientById(id);
    }

    @DeleteMapping("/{id}")
    public void DeleteClientById(@PathVariable long id) {
        clientService.deleteClientById(id);
    }

    @DeleteMapping("/all")
    public void DeleteAllClient() {
        clientService.deleteAllClients();
    }

    @DeleteMapping("/del")
    public void DeleteAllClientById(@RequestBody Client client) {
        clientService.deleteClient(client);
    }

    @GetMapping("/count")
    public long GetAllClientCount() {
        return clientService.countingClients();
    }
}