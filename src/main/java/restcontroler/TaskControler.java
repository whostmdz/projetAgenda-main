package restcontroler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import agenda.TaskDAO;

@RestController
@RequestMapping("/tasks")
public class TaskControler {

    @GetMapping("/test")
    public String test() {
        return "test";
    }
    
    private TaskDAO taskDAO = TaskDAOMysql.getInstance();
    
}