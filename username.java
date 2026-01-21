;
public class username {
    public static void main(String[]args) {
    String input = "apnacollege@gmail.com";
    String[]username = input.split("@");

    if (username.length > 0) {
        String parts = username[0];
    
    System.out.println("username:" + parts);
    } else {
        System.out.println("invalid email format.'@' not found.");
    }
}

}

