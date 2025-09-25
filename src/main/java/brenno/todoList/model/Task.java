package brenno.todoList.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    private boolean completed = false;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;


    public Task() {
    }

    public Task( String tittle, String description) {
        this.title = tittle;
        this.description = description;
        this.createAt = LocalDateTime.now();
        this.updateAt = LocalDateTime.now();
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {
        this.title = title;
        this.updateAt = LocalDateTime.now();
    }

    public String getDescription() {return description;}
    public void setDescription(String description) {
        this.description = description;
        this.updateAt = LocalDateTime.now();
    }

    public boolean isCompleted() {return completed;}
    public void setCompleted(boolean completed) {
        this.completed = completed;
        this.updateAt = LocalDateTime.now();
    }

    public LocalDateTime getCreateAt() {return createAt;}
    public void setCreateAt(LocalDateTime createAt) {this.createAt = createAt;}

    public LocalDateTime getUpdateTask() {return updateAt;}
    public void setUpdateTask(LocalDateTime updateTask) {this.updateAt = updateTask;}
}
