class InvalidPhoneNumberException extends Exception {
    public InvalidPhoneNumberException(String message) {
        super(message);
    }
}
class Mobile {
    private String type;
    private long phone_no;

    public Mobile(String type, long phone_no) throws InvalidPhoneNumberException {
        String phoneStr = String.valueOf(phone_no);

        if (phoneStr.length() != 10) {
            throw new InvalidPhoneNumberException("Invalid Phone Number");
        }
        this.type = type;
        this.phone_no = phone_no;
        System.out.println("Mobile object created successfully for type: " + this.type);
    }

    public long getPhoneNo() {
        return this.phone_no;
    }
}
public class MobileImplement {
    public static void main(String[] args) {
        System.out.println("Dipu Dangol (28669/078)");
        System.out.println("Valid phone number:");
        try {
            Mobile myMobile = new Mobile("Smartphone", 9876543210L);
            System.out.println("Valid number handled. Phone number: " + myMobile.getPhoneNo());
        } catch (InvalidPhoneNumberException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }

        try {
            Mobile invalidMobile = new Mobile("Feature Phone", 12345L);
            System.out.println("Invalid number handled. This line will not be reached.");
        } catch (InvalidPhoneNumberException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }
}