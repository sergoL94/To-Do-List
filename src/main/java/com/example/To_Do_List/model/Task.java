@Entity
@Table(name = "tasks")
@Getter
@Setter
public class Task implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Length(min = 5, max = 30)
    private String title;

    @NotBlank
    @Length(min = 1, max = 100)
    private String content;

    @Min(1)
    @Max(10)
    private Integer priority;

    private boolean done = false;

    public Task() {}

    public Task(String title, String content, Integer priority, boolean done) {
        this.title = title;
        this.content = content;
        this.priority = priority;
        this.done = done;
    }
}