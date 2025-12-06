package bank;

class Account {
    public String name;
    protected String email;
    private String password;

    //getters & setters
    public String getPassword() {
        return this.password;
    }

    public String setPassword(String pass) {
        return this.password = pass;
    }
}
public class Bank {

    public static void main(String[] args) {
        Account account1 = new Account();
        account1.name = "Subhadip";
        account1.email = "subhadip106@gmail.com";
        account1.setPassword("ABCD");
        System.out.println(account1.getPassword());
    }
    
}
