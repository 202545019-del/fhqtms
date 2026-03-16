package inhatc.cse.java.chap11.ex5_enum;

public class GameLevelTest {
    public static void main(String[] args) {
        GameLevel[] values = GameLevel.values();
        for (GameLevel value : values) {
            System.out.println(value);
            System.out.println(value.getLevel());
            System.out.println(value.getHint());

        }
        GameLevel gameLevel = GameLevel.valueOf("BEGINNER_LEVEL");
        System.out.println("레벨:"+gameLevel.getLevel());
        System.out.println("설명:"+gameLevel.getHint());
    }
}
