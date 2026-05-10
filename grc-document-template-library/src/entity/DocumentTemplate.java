public class DocumentTemplate {
    @ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "user_id", nullable = false)
private User user;

    
}
//DocumentTemplate template = DocumentTemplate.builder()
//        .templateName(request.getTemplateName())
  //      .description(request.getDescription())
    //    .content(request.getContent())
      //  .build();

