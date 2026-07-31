package mx.edu.sistemadevideojuegos.sistemavideojuegos.web.controller;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Console;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service.ConsoleService;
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
@RequestMapping("/consoles")
@Tag(name = "Console", description = "Manage gaming consoles in the videogame store")
public class ConsoleController {

    private final ConsoleService consoleService;

    public ConsoleController(ConsoleService consoleService) {
        this.consoleService = consoleService;
    }

    @GetMapping
    @Operation(summary = "Get all consoles", description = "Returns a list of all registered consoles")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of consoles")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Console>> getAll() {
        return new ResponseEntity<>(consoleService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get console by ID", description = "Returns a console by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Console found successfully")
    @ApiResponse(responseCode = "404", description = "Console not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Console> getById(
            @PathVariable @Parameter(description = "ID of the console to retrieve", example = "1", required = true) Integer id) {
        return consoleService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/model/{model}")
    @Operation(summary = "Get console by model", description = "Returns a console by its model name if it exists")
    @ApiResponse(responseCode = "200", description = "Console found successfully")
    @ApiResponse(responseCode = "404", description = "Console not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Console> getByModel(
            @PathVariable @Parameter(description = "Model name of the console", example = "PlayStation 5", required = true) String model) {
        return consoleService.getByModel(model)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new console", description = "Registers a new console and returns the created console",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Console",
                                    value = """
                                        {
                                          "model": "PlayStation 5"
                                        }
                                        """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Console created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid console data")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Console> create(@RequestBody Console console) {
        return new ResponseEntity<>(consoleService.save(console), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a console", description = "Deletes a console by its ID")
    @ApiResponse(responseCode = "204", description = "Console deleted successfully")
    @ApiResponse(responseCode = "404", description = "Console not found")
    @ApiResponse(responseCode = "409", description = "Console has videogames associated and cannot be deleted")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @PathVariable @Parameter(description = "ID of the console to delete", example = "1", required = true) Integer id) {
        if (consoleService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        consoleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
