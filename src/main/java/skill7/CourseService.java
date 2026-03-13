package skill7;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private List<Course> courses = new ArrayList<>();

    public List<Course> getAllCourses(){
        return courses;
    }

    public Course addCourse(Course c){
        courses.add(c);
        return c;
    }

    public Course updateCourse(int id, Course updated){

        for(Course c : courses){
            if(c.getCourseId()==id){
                c.setTitle(updated.getTitle());
                c.setDuration(updated.getDuration());
                c.setFee(updated.getFee());
                return c;
            }
        }

        return null;
    }

    public boolean deleteCourse(int id){

        return courses.removeIf(c -> c.getCourseId()==id);
    }

    public List<Course> searchByTitle(String title){

        List<Course> result = new ArrayList<>();

        for(Course c : courses){
            if(c.getTitle().toLowerCase().contains(title.toLowerCase())){
                result.add(c);
            }
        }

        return result;
    }
}