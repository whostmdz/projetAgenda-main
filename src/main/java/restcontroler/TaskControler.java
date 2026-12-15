package restcontroler;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;

import agenda.Task;
import agenda.TaskDAO;
import agenda.TaskDAOMysql;

@RestController
@RequestMapping("/tasks")
public class TaskControler {

    @GetMapping
    public List<Task> avoirToutesLesTaches() {
        TaskDAO taskDAO = TaskDAOMysql.getInstance();
        return taskDAO.obtenirToutesLesTaches();
    }

    @GetMapping("/{id}")
    public Task avoirTaches(@PathVariable int id) {
        TaskDAO taskDAO = TaskDAOMysql.getInstance();
        return taskDAO.obtenirTache(id);
    }

    @DeleteMapping("/{id}")
    public void supprimerTaches(@PathVariable int id) {
        TaskDAO taskDAO = TaskDAOMysql.getInstance();
        taskDAO.supprimerTache(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task ajouterTaches(@RequestBody Task task) {
        TaskDAO taskDAO = TaskDAOMysql.getInstance();
        taskDAO.ajouterTache(task);
        return task;
    }

    @PutMapping("/{id}")
    public Task modifierTaches(@PathVariable int id,
                               @RequestBody Task task) {
        TaskDAO taskDAO = TaskDAOMysql.getInstance();
        task.setId(id);
        taskDAO.mettreAJourTache(task);
        return task;
    }

    @PatchMapping("/{id}")
    public Task modifierPartiellementTaches(@PathVariable int id,
                                           @RequestBody Task task) {
        TaskDAO taskDAO = TaskDAOMysql.getInstance();
        Task ancienneTache = taskDAO.obtenirTache(id);

        if (ancienneTache == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                HttpStatus.NOT_FOUND);
        }

        if (task.getNom() != null) {
            ancienneTache.setNom(task.getNom());
        }

        if (task.getDescription() != null) {
            ancienneTache.setDescription(task.getDescription());
        }

        if (task.getDateEcheance() != null) {
            ancienneTache.setDateEcheance(task.getDateEcheance());
        }

        taskDAO.mettreAJourTache(ancienneTache);
        return ancienneTache;
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.HEAD)
    public ResponseEntity<Void> verifierTaches(@PathVariable int id) {
        TaskDAO taskDAO = TaskDAOMysql.getInstance();

        if (taskDAO.obtenirTache(id) != null) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }

    @RequestMapping(method = RequestMethod.OPTIONS)
    public ResponseEntity<Void> optionsTaches() {
        return ResponseEntity.ok()
            .allow(HttpMethod.GET, HttpMethod.POST,
                   HttpMethod.HEAD, HttpMethod.OPTIONS)
            .build();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.OPTIONS)
    public ResponseEntity<Void> optionsTache() {
        return ResponseEntity.ok()
            .allow(HttpMethod.GET, HttpMethod.PUT,
                   HttpMethod.PATCH, HttpMethod.DELETE,
                   HttpMethod.HEAD, HttpMethod.OPTIONS)
            .build();
    }
}