// A condition which must be true before the method runs, subclass must not make it stricter.


class User{
    // Precondition: Password must be at least 8 character long
    public void setPassword(String password){
        if(password.length()<8){
            throw new IllegalArgumentException("The length of password must be at least 8 character long");
        }
        System.out.println("Password set successfully");
    }
}

class AdminUser extends User{
    // Below code is weakening the precondition, LSP followed 
    @Override
    public void setPassword(String password){
        if(password.length()<6){
            throw new IllegalArgumentException("The length of password must be at least 6 character long");
        }
        System.out.println("Password set successfully");
    
}
public class PreCondition {
    public static void main(String[] args){
        User user = new AdminUser();
        user.setPassword("Admin123"); //length>=6 and length>=8, lsp wont break
        // client is familiar with User constraint, passing a password of length >=8 wont b
    }
}
