package inhatc.cse.java.chap11.ex1_tostring;

public  enum WeekDay {
    MONDAY(1, "월요일"),
    TUESDAY(2, "화요일"),
    WEDNESDAY(3, "수요일"),
    THURSDAY(4, "목요일"),
    FRIDAY(5, "금요일"),
    SATURDAY(6, "토요일"),
    SUNDAY(7, "일요일");

    private final int dayNum;
    private final String krName;

    WeekDay(int dayNum, String krName) {
        this.dayNum = dayNum;
        this.krName = krName;
    }

    @Override
    public String toString() {
        return this.name() + "(" + dayNum + ", \"" + krName + "\")";
    }
}

