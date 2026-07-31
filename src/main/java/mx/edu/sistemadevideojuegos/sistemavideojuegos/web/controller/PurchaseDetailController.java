package mx.edu.sistemadevideojuegos.sistemavideojuegos.web.controller;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.PurchaseDetail;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service.PurchaseDetailService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase-details")
@Tag(name = "PurchaseDetail", description = "Manage purchase detail lines (videogames within a purchase)")
public class PurchaseDetailController {

    private final PurchaseDetailService purchaseDetailService;

    public PurchaseDetailController(PurchaseDetailService purchaseDetailService) {
        this.purchaseDetailService = purchaseDetailService;
    }

    @GetMapping
    @Operation(summary = "Get all purchase details", description = "Returns a list of all registered purchase details")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of purchase details")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<PurchaseDetail>> getAll() {
        return new ResponseEntity<>(purchaseDetailService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get purchase detail by ID", description = "Returns a purchase detail by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Purchase detail found successfully")
    @ApiResponse(responseCode = "404", description = "Purchase detail not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<PurchaseDetail> getById(
            @PathVariable @Parameter(description = "ID of the purchase detail to retrieve", example = "1", required = true) int id) {
        return purchaseDetailService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/purchase/{purchaseId}")
    @Operation(summary = "Get purchase details by purchase", description = "Returns all detail lines for a specific purchase")
    @ApiResponse(responseCode = "200", description = "Purchase details found successfully")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<PurchaseDetail>> getByPurchase(
            @PathVariable @Parameter(description = "ID of the purchase", example = "1", required = true) int purchaseId) {
        return new ResponseEntity<>(purchaseDetailService.getByPurchase(purchaseId), HttpStatus.OK);
    }

    @GetMapping("/videogame/{videogameId}")
    @Operation(summary = "Get purchase details by videogame", description = "Returns all purchase detail lines that include a specific videogame")
    @ApiResponse(responseCode = "200", description = "Purchase details found successfully")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<PurchaseDetail>> getByVideogame(
            @PathVariable @Parameter(description = "ID of the videogame", example = "1", required = true) int videogameId) {
        return new ResponseEntity<>(purchaseDetailService.getByVideogame(videogameId), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create a new purchase detail", description = "Registers a new purchase detail line and returns the created record",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Purchase Detail",
                                    value = """
                                        {
                                          "purchaseId": 1,
                                          "clientId": 1,
                                          "videogameId": 1,
                                          "quantity": 1,
                                          "unitPrice": 999.99
                                        }
                                        """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Purchase detail created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid purchase detail data")
    @ApiResponse(responseCode = "404", description = "Purchase, client or videogame not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<PurchaseDetail> create(@RequestBody PurchaseDetail purchaseDetail) {
        return new ResponseEntity<>(purchaseDetailService.save(purchaseDetail), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a purchase detail", description = "Deletes a purchase detail line by its ID")
    @ApiResponse(responseCode = "204", description = "Purchase detail deleted successfully")
    @ApiResponse(responseCode = "404", description = "Purchase detail not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @PathVariable @Parameter(description = "ID of the purchase detail to delete", example = "1", required = true) int id) {
        if (purchaseDetailService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        purchaseDetailService.delete(id);
        return ResponseEntity.noContent().build();
    }
}