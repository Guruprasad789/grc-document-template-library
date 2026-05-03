@Repository
public interface DocumentTemplateRepository
        extends JpaRepository<DocumentTemplate, Long> {

    List<DocumentTemplate> findByCategory(String category);

    List<DocumentTemplate> findByTitleContainingIgnoreCase(String title);
}