package project.crud.todo.domain.dto;

import project.crud.todo.domain.entity.Task;

/**
 * record 객체로 변경 추천
 */
public class TaskDTO {
    private Long id;
    private String content;
    private Integer year;
    private Integer month;
    private Integer day;

    public TaskDTO(Long id, String content, Integer year, Integer month, Integer day) {
        this.id = id;
        this.content = content;
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public static TaskDTO from(Task task) {
        return new TaskDTO( // 이것도 FROM 쓸 수 있을듯
                task.getId()
                , task.getContent()
                , task.getYear()
                , task.getMonth()
                , task.getDay()
        );
    }

    public Long getId() {
        return id;
    }
    public String getContent() {
        return content;
    }
    public Integer getYear() {
        return year;
    }
    public Integer getMonth() {
        return month;
    }
    public Integer getDay() {
        return day;
    }
}