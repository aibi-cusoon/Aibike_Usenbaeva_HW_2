import java.util.Random;

public class Aibike_Usenbaeva_HW_2 {
    public static void main(String[] args) {
        System.out.println(permission(generateRandomAge(), 29));
        System.out.println(permission(generateRandomAge(), 30));
        System.out.println(permission(generateRandomAge(), 5));
        System.out.println(permission(generateRandomAge(), 18));
        System.out.println(permission(generateRandomAge(), 4));

    }

    public static String permission(int ageOfPerson, int temperature) {
        if ((ageOfPerson > 20 && ageOfPerson < 45) && (temperature > -20 && temperature < 30))
            return Go();
        else if (ageOfPerson < 20 && (temperature > 0 && temperature < 28))
            return Go();
        else if (ageOfPerson > 45 && (temperature > -10 && temperature < 25))
            return Go();
        else
            return Stay();


    }

    public static String Go() {
        return "Можно идти гулять.";
    }

    public static String Stay() {
        return "Оставайтесь дома.";

    }

    public static int generateRandomAge() {
        Random random = new Random();
        int generateRandomAge = random.nextInt(46);
        return generateRandomAge;
    }
}


