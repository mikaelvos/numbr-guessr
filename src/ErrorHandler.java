public class ErrorHandler {

    public boolean checkIfNumber(String line,String numberRange) {
        if (line.matches(numberRange)) {
            return true;
        }
        System.out.println("Not a number.");
        return false;
    }
}
