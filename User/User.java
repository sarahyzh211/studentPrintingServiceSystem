public abstract class User {
    // private, exactly as in the class diagram
    private String userId;
    private String fullName;
    private String email;

    // Empty constructor: subclasses fill the data using this.setXxx(...)
    public User() { }

    // Getters (public)
    public String getUserId()   { return this.userId; }
    public String getFullName() { return this.fullName; }
    public String getEmail()    { return this.email; }

    // Setters (protected): only Student / PrintingStaff can call them
    protected void setUserId(String userId)     { this.userId = userId; }
    protected void setFullName(String fullName) { this.fullName = fullName; }
    protected void setEmail(String email)       { this.email = email; }

    public void viewProfile() {
        System.out.println("ID    : " + this.userId);
        System.out.println("Name  : " + this.fullName);
        System.out.println("Email : " + this.email);
    }
}
