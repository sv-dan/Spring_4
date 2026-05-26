package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;
@Slf4j
public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      userService.add(new User("User1", "Lastname1", "user1@mail.ru",
              (new Car("bmw", 333))));
      userService.add(new User("User2", "Lastname2", "user2@mail.ru",
              (new Car("audi", 999))));
      userService.add(new User("User3", "Lastname3", "user3@mail.ru",
              (new Car("merc", 777))));
      userService.add(new User("User4", "Lastname4", "user4@mail.ru",
              (new Car("hyundai", 666))));

      List<User> users = userService.listUsers();
      for (User user : users) {
         log.info("Id = "+user.getId());
         log.info("First Name = "+user.getFirstName());
         log.info("Last Name = "+user.getLastName());
         log.info("Email = "+user.getEmail());
         log.info("Car: model = " + user.getCar().getModel() + "; series = " + user.getCar().getSeries());
      }
      User user = userService.getUserByCar("audi", 999);
      log.info("Пользователь с машиной: {} {}; {}",
              user.getCar().getModel(),
              user.getCar().getSeries(),
              user);

      context.close();
   }
}
