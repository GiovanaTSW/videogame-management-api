package mx.edu.sistemadevideojuegos.sistemavideojuegos.web.controller;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Developer;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service.DeveloperService;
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
@RequestMapping("/developers")
@Tag(name = "Developer", description = "Manage videogame developers")
public class DeveloperController {

    private final DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    @GetMapping
    @Operation(summary = "Get all developers", description = "Returns a list of all registered developers")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of developers")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Developer>> getAll() {
        return new ResponseEntity<>(developerService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get developer by ID", description = "Returns a developer by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Developer found successfully")
    @ApiResponse(responseCode = "404", description = "Developer not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Developer> getById(
            @PathVariable @Parameter(description = "ID of the developer to retrieve", example = "1", required = true) int id) {
        return developerService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    @Operation(summary = "Get developer by name", description = "Returns a developer by its name if it exists")
    @ApiResponse(responseCode = "200", description = "Developer found successfully")
    @ApiResponse(responseCode = "404", description = "Developer not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Developer> getByName(
            @PathVariable @Parameter(description = "Name of the developer to retrieve", example = "Nintendo", required = true) String name) {
        return developerService.getByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/foundation-year/{year}")
    @Operation(summary = "Get developers by foundation year", description = "Returns all developers founded in a specific year")
    @ApiResponse(responseCode = "200", description = "Developers found successfully")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Developer>> getByFoundationYear(
            @PathVariable @Parameter(description = "Foundation year", example = "1889", required = true) int year) {
        return new ResponseEntity<>(developerService.getByFoundationYear(year), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create a new developer", description = "Registers a new developer and returns the created developer",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Developer",
                                    value = """
                                        {
                                          "name": "Nintendo",
                                          "foundationYear": 1889
                                        }
                                        """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Developer created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid developer data")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Developer> create(@RequestBody Developer developer) {
        return new ResponseEntity<>(developerService.save(developer), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a developer", description = "Deletes a developer by its ID")
    @ApiResponse(responseCode = "204", description = "Developer deleted successfully")
    @ApiResponse(responseCode = "404", description = "Developer not found")
    @ApiResponse(responseCode = "409", description = "Developer has videogames associated and cannot be deleted")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @PathVariable @Parameter(description = "ID of the developer to delete", example = "1", required = true) int id) {
        if (developerService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        developerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
