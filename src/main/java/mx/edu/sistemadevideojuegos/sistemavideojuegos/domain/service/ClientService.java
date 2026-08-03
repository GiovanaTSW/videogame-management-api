package mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Client;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Purchase;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.PurchaseDetail;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.ClientRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.PurchaseDetailRepository;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.repository.PurchaseRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientService {
    private final ClientRepository clientRepository;
    private final PurchaseRepository purchaseRepository;
    private final PurchaseDetailRepository purchaseDetailRepository;
    private final PasswordEncoder passwordEncoder;

    public ClientService(ClientRepository clientRepository,
                         PurchaseRepository purchaseRepository,
                         PurchaseDetailRepository purchaseDetailRepository,
                         PasswordEncoder passwordEncoder) {
        this.clientRepository = clientRepository;
        this.purchaseRepository = purchaseRepository;
        this.purchaseDetailRepository = purchaseDetailRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Client> getAll() {
        return clientRepository.getAll();
    }

    public Optional<Client> getClientById(Integer id) {
        return clientRepository.getClientById(id);
    }

    public Optional<Client> getByEmail(String email) {
        return clientRepository.getByEmail(email);
    }

    public List<Client> getClientByName(String name) {
        return clientRepository.getClientByName(name);
    }

    public List<Client> getClientByLastName(String lastName) {
        return clientRepository.getClientByLastName(lastName);
    }

    public Client save(Client client) {
        if (client.getPassword() == null || client.getPassword().isBlank()) {
            throw new IllegalArgumentException("El cliente debe incluir un password");
        }
        client.setPassword(passwordEncoder.encode(client.getPassword()));

        String role = client.getRole();
        if (role == null || role.isBlank()) {
            role = "ROLE_USER";
        } else if (!role.startsWith("ROLE_")) {
            role = "ROLE_" + role.toUpperCase();
        }
        client.setRole(role);

        return clientRepository.save(client);
    }

    public void delete(Integer id) {
        Optional<List<Purchase>> purchasesOpt = purchaseRepository.getByClient(id);

        if (purchasesOpt.isPresent()) {
            for (Purchase purchase : purchasesOpt.get()) {
                List<PurchaseDetail> details = purchaseDetailRepository.getByPurchase(purchase.getPurchaseId());
                for (PurchaseDetail detail : details) {
                    purchaseDetailRepository.delete(detail.getPurchaseDetailId());
                }
                purchaseRepository.delete(purchase.getPurchaseId());
            }
        }

        clientRepository.delete(id);
    }
}