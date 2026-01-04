package com.example.commande.Controller;

import com.example.commande.dto.CommandeRequest;
import com.example.commande.dto.CommandeResponse;
import com.example.commande.entity.Command;
import com.example.commande.service.CommandeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/commandes")
public class CommandeController {

    private final CommandeService service;

    public CommandeController(CommandeService service) {
        this.service = service;
    }

    @PostMapping
    public CommandeResponse create(@RequestBody CommandeRequest request) {
        return service.createCommande(request);
    }

    @GetMapping("/client/{clientId}")
    public List<CommandeResponse> getByClient(@PathVariable String clientId) {
        return service.getCommandesByClient(clientId);
    }



}
