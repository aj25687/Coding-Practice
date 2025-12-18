package schoolstuff;
public class dec4test{

    public static void main(String[] args) {
        System.out.println(dayOfWeek(0, 0, 0));
    }

    public static int dayOfWeek (int month, int day, int year){
        int dayOfWeek = 5;
        int dayOfYear = 6;

        dayOfWeek = dayOfWeek%7;
        dayOfWeek = dayOfWeek + dayOfYear - 1;
        if(dayOfWeek == -1){
            dayOfWeek = 6;
        }
        dayOfWeek %= 7;
        return dayOfWeek;

    }
}