package ra.edu.ss2cau2.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Task {
    private Integer id;
    private String title;
    private String description;
    private String priority;
    private Integer assignedTo;
}
