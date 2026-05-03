
   public interface DocumentTemplateService {

    DocumentTemplate create(DocumentTemplate dto);

    List<DocumentTemplate> getAll();

    DocumentTemplate getById(Long id);

    DocumentTemplate update(Long id, DocumentTemplate dto);

    void delete(Long id);
}
    

