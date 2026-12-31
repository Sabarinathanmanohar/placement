import java.util.Random;
class main{
    public static void main(String[] args) {
        Random rand = new Random(100); // Seed value for reproducibility
        int randomNum = rand.nextInt(100); // Generates a random number between 0 and 99
        System.out.println("Random Number: " + randomNum);
    }
}