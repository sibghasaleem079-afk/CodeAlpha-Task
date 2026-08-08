public class User {


    private String userId;
    private String fullname;
    private String username;
    private String email;
    private String password;
    private double balance;



    public User(String userId, String fullname, String username,
                String email, String password, double balance) {


        this.userId = userId;
        this.fullname = fullname;
        this.username = username;
        this.email = email;
        this.password = password;
        this.balance = balance;

    }



    public String getUserId() {

        return userId;

    }


    public String getFullName() {

        return fullname;

    }


    public String getUsername() {

        return username;

    }


    public String getEmail() {

        return email;

    }


    public String getPassword() {

        return password;

    }


    public double getBalance() {

        return balance;

    }

}