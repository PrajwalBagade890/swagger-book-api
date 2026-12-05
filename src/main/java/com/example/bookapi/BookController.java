package com.example.bookapi;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/api/books")
@Tag(name="Books", description="Manage books")
public class BookController {
 private final Map<Long,Book> books = new ConcurrentHashMap<>();
 private final AtomicLong ids = new AtomicLong(1);
 public BookController(){ books.put(1L,new Book(1L,"Effective Java","Joshua Bloch")); }
 @GetMapping @Operation(summary="List all books")
 public List<Book> list(){ return books.values().stream().sorted(Comparator.comparing(Book::id)).toList(); }
 @GetMapping("/{id}") @Operation(summary="Get a book by ID")
 public Book get(@Parameter(description="Book ID", example="1") @PathVariable("id") long id){ Book b=books.get(id); if(b==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Book not found"); return b; }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) @Operation(summary="Create a book")
 public Book create(@RequestBody Book input){ validate(input); long id=ids.incrementAndGet(); Book b=new Book(id,input.title(),input.author()); books.put(id,b); return b; }
 @PutMapping("/{id}") @Operation(summary="Update a book")
 public Book update(@Parameter(description="Book ID",example="1") @PathVariable("id") long id,@RequestBody Book input){ validate(input); Book b=books.computeIfPresent(id,(k,v)->new Book(k,input.title(),input.author())); if(b==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Book not found"); return b; }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) @Operation(summary="Delete a book")
 public void delete(@Parameter(description="Book ID",example="1") @PathVariable("id") long id){ if(books.remove(id)==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Book not found"); }
 private void validate(Book b){ if(b.title()==null || b.title().isBlank() || b.author()==null || b.author().isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Title and author are required"); }
}
