package mx.edu.sistemadevideojuegos.sistemavideojuegos.web.controller;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Videogame;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service.VideogameService;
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
@RequestMapping("/videogames")
@Tag(name = "Videogame", description = "Manage videogames in the store catalog")
public class VideogameController {

    private final VideogameService videogameService;

    public VideogameController(VideogameService videogameService) {
        this.videogameService = videogameService;
    }

    @GetMapping
    @Operation(summary = "Get all videogames", description = "Returns a list of all registered videogames")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of videogames")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Videogame>> getAll() {
        return new ResponseEntity<>(videogameService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get videogame by ID", description = "Returns a videogame by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Videogame found successfully")
    @ApiResponse(responseCode = "404", description = "Videogame not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Videogame> getById(
            @PathVariable @Parameter(description = "ID of the videogame to retrieve", example = "1", required = true) int id) {
        return videogameService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    @Operation(summary = "Get videogame by name", description = "Returns a videogame by its name if it exists")
    @ApiResponse(responseCode = "200", description = "Videogame found successfully")
    @ApiResponse(responseCode = "404", description = "Videogame not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Videogame> getByName(
            @PathVariable @Parameter(description = "Name of the videogame to retrieve", example = "Super Mario Odyssey", required = true) String name) {
        return videogameService.getByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/developer/{developerId}")
    @Operation(summary = "Get videogames by developer", description = "Returns all videogames created by a specific developer")
    @ApiResponse(responseCode = "200", description = "Videogames found successfully")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Videogame>> getByDeveloper(
            @PathVariable @Parameter(description = "ID of the developer", example = "1", required = true) int developerId) {
        return new ResponseEntity<>(videogameService.getByDeveloper(developerId), HttpStatus.OK);
    }

    @GetMapping("/genre/{genreId}")
    @Operation(summary = "Get videogames by genre", description = "Returns all videogames belonging to a specific genre")
    @ApiResponse(responseCode = "200", description = "Videogames found successfully")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Videogame>> getByGenre(
            @PathVariable @Parameter(description = "ID of the genre", example = "1", required = true) int genreId) {
        return new ResponseEntity<>(videogameService.getByGenre(genreId), HttpStatus.OK);
    }

    @GetMapping("/console/{consoleId}")
    @Operation(summary = "Get videogames by console", description = "Returns all videogames available for a specific console")
    @ApiResponse(responseCode = "200", description = "Videogames found successfully")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Videogame>> getByConsole(
            @PathVariable @Parameter(description = "ID of the console", example = "1", required = true) int consoleId) {
        return new ResponseEntity<>(videogameService.getByConsole(consoleId), HttpStatus.OK);
    }

    @PostMapping
    @Operation(summary = "Create a new videogame", description = "Registers a new videogame and returns the created videogame",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Videogame",
                                    value = """
                                        {
                                          "name": "Super Mario Odyssey",
                                          "releaseYear": 2017,
                                          "developerId": 2,
                                          "genreId": 2,
                                          "consoleId": 2
                                        }
                                        """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Videogame created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid videogame data")
    @ApiResponse(responseCode = "404", description = "Developer, genre or console not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Videogame> create(@RequestBody Videogame videogame) {
        return new ResponseEntity<>(videogameService.save(videogame), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a videogame", description = "Deletes a videogame by its ID")
    @ApiResponse(responseCode = "204", description = "Videogame deleted successfully")
    @ApiResponse(responseCode = "404", description = "Videogame not found")
    @ApiResponse(responseCode = "409", description = "Videogame has purchase details associated and cannot be deleted")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @PathVariable @Parameter(description = "ID of the videogame to delete", example = "1", required = true) int id) {
        if (videogameService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        videogameService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
