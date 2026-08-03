package mx.edu.sistemadevideojuegos.sistemavideojuegos.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Purchase;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service.PurchaseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchases")
@Tag(name = "Purchase", description = "Manage purchases in the videogame store")
public class PurchaseController {

    private final PurchaseService purchaseService;

    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get purchase by ID", description = "Returns a purchase by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Purchase found successfully")
    @ApiResponse(responseCode = "404", description = "Purchase not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Purchase> getById(
            @PathVariable @Parameter(description = "ID of the purchase to retrieve", example = "1", required = true) int id) {
        return purchaseService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/client/{clientId}")
    @Operation(summary = "Get purchases by client ID", description = "Returns all purchases made by a specific client")
    @ApiResponse(responseCode = "200", description = "Purchases found successfully")
    @ApiResponse(responseCode = "404", description = "No purchases found for this client")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Purchase>> getByClient(
            @PathVariable @Parameter(description = "ID of the client whose purchases are retrieved", example = "1", required = true) int clientId) {
        return purchaseService.getByClientId(clientId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/payment-method/{method}")
    @Operation(summary = "Get purchases by payment method", description = "Returns all purchases made with a specific payment method")
    @ApiResponse(responseCode = "200", description = "Purchases found successfully")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Purchase>> getByPaymentMethod(
            @PathVariable @Parameter(description = "Payment method used", example = "Tarjeta de credito", required = true) String method) {
        return new ResponseEntity<>(purchaseService.getByPaymentMethod(method), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create a new purchase", description = "Registers a new purchase together with its detail lines (videogames purchased). " +
            "The purchase details are persisted automatically thanks to a cascade relationship, in a single transaction.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Purchase with details",
                                    value = """
                                        {
                                          "date": "2026-08-04",
                                          "total": 1499.98,
                                          "paymentMethod": "Tarjeta de credito",
                                          "clientId": 1,
                                          "details": [
                                            { "videogameId": 1, "quantity": 2, "unitPrice": 599.99 },
                                            { "videogameId": 3, "quantity": 1, "unitPrice": 300.00 }
                                          ]
                                        }
                                        """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Purchase (and its details) created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid purchase data")
    @ApiResponse(responseCode = "404", description = "Client or videogame not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Purchase> create(@RequestBody Purchase purchase) {
        return new ResponseEntity<>(purchaseService.save(purchase), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a purchase", description = "Deletes a purchase by its ID")
    @ApiResponse(responseCode = "204", description = "Purchase deleted successfully")
    @ApiResponse(responseCode = "404", description = "Purchase not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @PathVariable @Parameter(description = "ID of the purchase to delete", example = "1", required = true) int id) {
        if (purchaseService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        purchaseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}