public class PrisonTest {
    public static void main(String[] args) {
        Prisoner bubba = new Prisoner();
        Prisoner twitch = new Prisoner();
        bubba.name = "Bubba";
        bubba.height = 2.08;
        bubba.sentence = 4;
        twitch.name = "Twitch";
        twitch.height = 1.73;
        twitch.sentence = 3;
        System.out.println(bubba);
        System.out.println(twitch);
        System.out.println(bubba == twitch);
        twitch.name = "Bubba";
        twitch.height = 2.08;
        twitch.sentence = 4;
        System.out.println(bubba == twitch);
        bubba.think();
        twitch.think();
        
    }
}
