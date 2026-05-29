package Session5;

public class Task5 {
    public static boolean pswLength(String psw){
        if(psw.length() == 8)
            return true;
        else
            return false;
    }

    public static boolean capitalLetter(String psw){
        int count = 0;
        for (int i = 0; i < psw.length(); i++){
            if (Character.isUpperCase(psw.charAt(i))){
                count++;
            }
        }
        if(count >= 1)
            return true;
        else
            return false;
    }

    public static boolean digits(String psw){
        int count = 0;
        for (int i = 0; i < psw.length(); i++){
            if (Character.isDigit(psw.charAt(i))){
                count++;
            }
        }
        if (count >= 1)
            return true;
        else
            return false;
    }

    public static boolean specialChar(String psw){
        int count = 0;
        for (int i = 0; i < psw.length(); i++){
            if (Character.isDigit(psw.charAt(i))){
                count++;
            }
        }
        if (count >= 1)
            return true;
        else
            return false;
    }

    public static boolean checkPsw(String psw){
        return pswLength(psw) && capitalLetter(psw) && digits(psw) && specialChar(psw);
    }


    public static void main(String[] args){
        String password= "Abc!def2";
        if (checkPsw(password)){
            System.out.println(password + " is valid");
        } else{
            System.out.println(password + " is invalid");
        }
    }
}
