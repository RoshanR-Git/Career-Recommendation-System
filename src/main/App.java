package main;
import model.User;
import dao.UserDAO;
import dao.CareerDAO;
import model.Career;
import java.util.List;

public class App {
    public static void main(String[] args) {
        UserDAO userDAO = new UserDAO();
        CareerDAO careerDAO = new CareerDAO();

        User user = new User("Roshan", 20, "coding");
        userDAO.addUser(user);
        
        User latestUser = userDAO.getLastInsertedUser();
        System.out.println("Latest user: " + latestUser);

        List<Career> careers = careerDAO.getCareerByInterest(latestUser.getInterest());
        System.out.println("\n🎯 Recommended Careers:");
        for (Career c : careers) {
            System.out.println(c.getName() + " - " + c.getDescription());
        }
    }
}
