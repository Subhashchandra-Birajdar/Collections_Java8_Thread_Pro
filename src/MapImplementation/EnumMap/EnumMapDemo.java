package MapImplementation.EnumMap;

import java.util.EnumMap;
import java.util.Map;

public class EnumMapDemo {

    /* Enum Information
    No Hashing
    ordinal/index is used
    faster than hashmap
    memory efficient
     */

    public static void main(String[] args) {
        Map<Day, String> map = new EnumMap<>(Day.class);
        map.put(Day.SATURDAY, "Sleep");
        map.put(Day.MONDAY, "Walk");
        System.out.println(map.get(Day.MONDAY));
    }


    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURDAY, FRIDAY, SATURDAY, SUNDAY;

    }
}
