package ra.edu.business.model.Account;

/**
 * Represents a user account in the system.
 * Contains credentials, status, and role information.
 */
public class Account {
    private int id;
    private String email;
    private String password;
    private StdStatus status;
    private Role role;

    /**
     * Default constructor. Sets status to ACTIVE.
     */
    public Account() {
        status = StdStatus.ACTIVE;
    }

    /**
     * Parameterized constructor for Account.
     * @param id Account ID
     * @param email User email
     * @param password User password
     * @param status Account status
     * @param role User role
     */
    public Account(int id, String email, String password, StdStatus status, Role role) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.status = status;
        this.role = role;
    }

    /**
     * Gets the account ID.
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the account ID.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the email address.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the password.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Gets the account status.
     */
    public StdStatus getStatus() {
        return status;
    }

    /**
     * Sets the account status.
     */
    public void setStatus(StdStatus status) {
        this.status = status;
    }

    /**
     * Gets the user role.
     */
    public Role getRole() {
        return role;
    }

    /**
     * Sets the user role.
     */
    public void setRole(Role role) {
        this.role = role;
    }
}
