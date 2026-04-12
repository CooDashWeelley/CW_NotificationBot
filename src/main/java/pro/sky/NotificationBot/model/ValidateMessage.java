package pro.sky.NotificationBot.model;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class ValidateMessage {
//    private final String regexDate = "^(0[1-9]|[12][0-9]|3[01])\\.(0[1-9]|1[0-2])\\.(\\d{4})\\b";
//    private final String regexTime = "\\b([01][0-9]|2[0-3])(:|\\.)([0-5][0-9])\\b";
    private final Pattern pattern;
    private Matcher matcher;


    public ValidateMessage() {
        String regex = "^(((0[1-9]|[12][0-9]|3[01])\\.(0[1-9]|1[0-2])\\.(\\d{4}))\\s(([01][0-9]|2[0-3])([:.])([0-5][0-9])))\\s(.*)$";
        this.pattern = Pattern.compile(regex);
    }

    public boolean isValidate() {
        return matcher.matches();
    }

    public void getValidate(String text) {
        this.matcher = pattern.matcher(text);
    }

    public String getDateTime() {
        if (matcher.matches()) {
            return matcher.group(1);
        } else {
            return null;
        }
    }

    public String getDate() {
        if (matcher.matches()) {
            return matcher.group(2);
        } else {
            return null;
        }
    }

    public String getTime() {
        if (matcher.matches()) {
            return matcher.group(6);
        } else {
            return null;
        }
    }

    public String getDescription() {
        if (matcher.matches()) {
            return matcher.group(10);
        } else {
            return null;
        }
    }


}

