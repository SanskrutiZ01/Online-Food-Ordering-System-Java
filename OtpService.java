import java.util.Random;

/**
 * OtpService.java
 * ----------------
 * Responsible for generating and verifying OTP (One-Time Password).
 * Simulates SMS OTP — prints to console and shows a popup dialog.
 */
public class OtpService {

    private String generatedOtp = null;   // Stores the last generated OTP
    private final Random random = new Random();

    /**
     * Generates a random 4-digit OTP.
     * Stores it internally and returns it as a String.
     */
    public String generateOtp() {
        int otp = 1000 + random.nextInt(9000);  // Range: 1000–9999
        generatedOtp = String.valueOf(otp);
        System.out.println("===================================");
        System.out.println("  [OTP SIMULATION] Your OTP is: " + generatedOtp);
        System.out.println("===================================");
        return generatedOtp;
    }

    /**
     * Verifies the entered OTP against the generated one.
     * @param enteredOtp The OTP string typed by the user.
     * @return true if correct, false otherwise.
     */
    public boolean verifyOtp(String enteredOtp) {
        if (generatedOtp == null) return false;
        return generatedOtp.equals(enteredOtp.trim());
    }

    /**
     * Resets the stored OTP (e.g., after a failed attempt or logout).
     */
    public void resetOtp() {
        generatedOtp = null;
    }
}
