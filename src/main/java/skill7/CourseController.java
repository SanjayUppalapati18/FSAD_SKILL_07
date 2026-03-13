package skill7;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    CourseService service;

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course c){

        service.addCourse(c);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Course Added Successfully");
    }

    @GetMapping
    public ResponseEntity<List<Course>> getCourses(){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(service.getAllCourses());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id,
                                          @RequestBody Course c){

        Course updated = service.updateCourse(id,c);

        if(updated==null){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Course Not Found");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id){

        boolean removed = service.deleteCourse(id);

        if(!removed){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Course Not Found");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Course Deleted");
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> search(@PathVariable String title){

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(service.searchByTitle(title));
    }
}