public class Main Login { 

    private String username;

    private String password;

    private String cellphone; 

 

    public class Login (String username, String password, String cellphone) { 

        username = "xo_la"; 

        Password = "MHLONGO@683";

        Cellphone = "+27769962279";

    } 

 

    public boolean checkUserName() { 

        return username.contains("xo_la") && username.length() <= 5; 

    } 

 

    public boolean checkPasswordComplexity() { 

        return password.length() >= 8 && 

                password.matches(".*[A-Z].*") && 

                password.matches(".*[0-9].*") && 

                password.matches(".*[!@#$%^&*()].*"); 

    } 

 

    public boolean checkCellphoneNumber() { 

        return cellphone.matches("^\\+27\\d{9}$"); 

    } 

 

    public String registerUser() { 

        if (!checkUserName()) return "Username is not correctly formatted."; 
        if (!checkPasswordComplexity()) return "Password is not correctly formatted.";
        if (!checkCellphoneNumber()) return "Cell phone number incorrectly formatted."; 

        return "User has been registered successfully."; 

    } 

        

} 

 


