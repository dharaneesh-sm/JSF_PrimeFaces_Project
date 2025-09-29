package com.example;

import com.example.model.User;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("userBean")
@Data
@SessionScoped
public class UserBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private User user;
    private List<User> users; // list of users
    private User selectedUser; // selected user from the table

    @PostConstruct
    public void init() {
        user = new User();
        users = new ArrayList<>();

        users.add(new User("Tony Stark", "ironman@avengers.com", 30, "New York"));
        users.add(new User("Steve Rogers", "captainamerica@avengers.com", 75, "Los Angeles"));
        users.add(new User("Thor Odinson", "thor@avengers.com", 35, "Chicago"));
        users.add(new User("Bruce Banner", "hulk@avengers.com", 35, "Chicago"));
        users.add(new User("Wanda Maximoff", "scarletwitch@avengers.com", 35, "Chicago"));
        users.add(new User("T'Challa", "blackpanther@avengers.com", 35, "Chicago"));
        users.add(new User("Natasha Romanoff", "blackwidow@avengers.com", 35, "Chicago"));
    }

    public void saveUser() {
        try {
            if (user.getName() != null && !user.getName().trim().isEmpty()) {
                users.add(new User(user.getName(), user.getEmail(), user.getAge(), user.getCity()));

                FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Success",
                        "User '" + user.getName() + "' has been added successfully!");
                FacesContext.getCurrentInstance().addMessage(null, msg);

                // Reset form
                user = new User();
            }
            else {
                FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                        "Please enter a valid name!");
                FacesContext.getCurrentInstance().addMessage(null, msg);
            }
        }
        catch (Exception e) {
            FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                    "An error occurred while saving the user: " + e.getMessage());
            FacesContext.getCurrentInstance().addMessage(null, msg);
        }
    }

    public void deleteUser() {
        if (selectedUser != null) {
            users.remove(selectedUser);
            FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Success",
                    "User has been deleted successfully!");
            FacesContext.getCurrentInstance().addMessage(null, msg);
            selectedUser = null;
        }
    }

    public int getUserCount() {
        return users.size();
    }
}
