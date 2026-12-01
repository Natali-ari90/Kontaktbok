
public class Contact {

    // Kontaktens uppgifter
    private String name;
    private String email;
    private String phone;

    // Konstruktor som skapar en ny kontakt
    public Contact(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters - hämtar kontaktens uppgifter

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // Setters - ändrar kontaktens uppgifter

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
