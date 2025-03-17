import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
public class Password {

    
    public static String hashpassword(String password){
        try {
            byte[] salt = {1};
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt , 1000, 256);
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = skf.generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException("Error hashing password", e);
        }

    }
    public static void main(String[] args) {
        System.out.println(hashpassword("salam"));
    }

}
