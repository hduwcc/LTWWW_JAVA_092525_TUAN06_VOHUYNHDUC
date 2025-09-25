package iuh.fit.se;

import iuh.fit.se.autowiring.Department;
import iuh.fit.se.configuration.Group;
import iuh.fit.se.configuration.User;
import iuh.fit.se.configuration.UserService;
import iuh.fit.se.xmlbased.Person;
import iuh.fit.se.xmlbased.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    private static ApplicationContext context;

    public static void main(String[] args) {
        context = new ClassPathXmlApplicationContext("beans.xml");
        Student student1 = context.getBean("student1", Student.class);

        Student student2 = context.getBean("student2", Student.class);

        Student student3 = context.getBean("student3", Student.class);

        Person person = context.getBean("person", Person.class);

        Department department1 = context.getBean("dept1", Department.class);

        Department department2 = context.getBean("dept2", Department.class);

        Department department3 = context.getBean("dept3", Department.class);

        Department department4 = context.getBean("dept4", Department.class);

        System.out.println(department4);

        ApplicationContext context = new AnnotationConfigApplicationContext(UserService.class);

        User user = context.getBean(User.class);
        System.out.println(user);
        Group group = context.getBean(Group.class);
        System.out.println(group);
    }
}
