public class Customer {
    private String userId;
    private String name;
    private String email;
    private String password; 

    public Customer(String userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    public boolean verifyPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    public String getDetails() {
        return "ID: " + userId + ", Name: " + name + ", Email: " + email;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
