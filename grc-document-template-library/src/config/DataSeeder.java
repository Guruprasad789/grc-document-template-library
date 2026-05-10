@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final DocumentTemplateRepository repository;

    @Override
    public void run(String... args) {

        if(repository.count() == 0){

            for(int i=1;i<=30;i++){

                repository.save(
                    DocumentTemplate.builder()
                        .title("Template " + i)
                        .description("Sample Description " + i)
                        .category("Business")
                        .status("ACTIVE")
                        .build()
                );
            }
        }
    }
}