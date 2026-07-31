package mx.edu.sistemadevideojuegos.sistemavideojuegos.web.controller;

import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.Genre;
import mx.edu.sistemadevideojuegos.sistemavideojuegos.domain.service.GenreService;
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
@RequestMapping("/genres")
@Tag(name = "Genre", description = "Manage videogame genres")
public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    @Operation(summary = "Get all genres", description = "Returns a list of all registered genres")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of genres")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Genre>> getAll() {
        return new ResponseEntity<>(genreService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get genre by ID", description = "Returns a genre by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Genre found successfully")
    @ApiResponse(responseCode = "404", description = "Genre not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Genre> getById(
            @PathVariable @Parameter(description = "ID of the genre to retrieve", example = "1", required = true) int id) {
        return genreService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    @Operation(summary = "Get genre by name", description = "Returns a genre by its name if it exists")
    @ApiResponse(responseCode = "200", description = "Genre found successfully")
    @ApiResponse(responseCode = "404", description = "Genre not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Genre> getByName(
            @PathVariable @Parameter(description = "Name of the genre to retrieve", example = "Accion", required = true) String name) {
        return genreService.getByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Create a new genre", description = "Registers a new genre and returns the created genre",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Genre",
                                    value = """
                                        {
                                          "genreName": "Accion"
                                        }
                                        """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Genre created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid genre data")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Genre> create(@RequestBody Genre genre) {
        return new ResponseEntity<>(genreService.save(genre), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a genre", description = "Deletes a genre by its ID")
    @ApiResponse(responseCode = "204", description = "Genre deleted successfully")
    @ApiResponse(responseCode = "404", description = "Genre not found")
    @ApiResponse(responseCode = "409", description = "Genre has videogames associated and cannot be deleted")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @PathVariable @Parameter(description = "ID of the genre to delete", example = "1", required = true) int id) {
        if (genreService.getById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        genreService.delete(id);
        return ResponseEntity.noContent().build();
    }
}