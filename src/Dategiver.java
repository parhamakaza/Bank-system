import java.text.SimpleDateFormat;
import java.util.Date;

public class Dategiver {
    public static String date() {
        Date currDate = new Date();
        SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");

        return dateFormater.format(currDate).toString();

    }
}
