@RestController
@RequestMapping("/api/templates")
@RequiredArgsConstructor
public class DocumentTemplateController {

    private final DocumentTemplateService service;

    @PostMapping
    public ResponseEntity<DocumentTemplate> create(
            @RequestBody DocumentTemplate dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    @GetMapping
    public List<DocumentTemplate> getAll() {
        return service.getAll();
    }

    @GetMapping("/name/{name}")
    public List<DocumentTemplate> getByName(@PathVariable String name) {
        return service.getByTitle(name);
    }

    @GetMapping("/{id}")
    public DocumentTemplate getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public DocumentTemplate update(
            @PathVariable Long id,
            @RequestBody DocumentTemplate dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}