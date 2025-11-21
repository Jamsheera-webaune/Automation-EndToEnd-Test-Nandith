package utili;

public class DataGenerator {
	
	public static String getRandomEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }

    public static String getRandomName() {
        return "User" + System.currentTimeMillis();
    }

}
