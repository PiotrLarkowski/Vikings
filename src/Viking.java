import java.util.Map;

public class Viking {
    private String name;
    private int health, maxHealth;

    private Item headItem;  // np. skórzana czapka, metalowy chełm, brak
    private Item chestItem;   // np. Kolczuga, Zbroja skórzana, brak
    private Item handsItem;   // np. Skórzane rękawice, metalowe rękawice, brak
    private Item legsItem;    // np. Skórzane buty, metalowe buty, brak

    private Item rightHand;    // np. Miecz jednoręczny, meicz dwuręczny (założenie uniemozliwia zalozenie do drugiej reki), łuk, kilof, łopata, topór, brak
    private Item leftHand;    // np. tarcza, brak

    private int baseSpeed = 5;
    private int defense = 0;

    private String activeDuty; //Walczy, Zbiera drewno, gotuje, buduje, kuje,
    private int activePosition = 2; //Lezy, Kuca, Stoi

    private Map<Skill, Double> skills; // WALKA, ŚCINKA, GÓRNICTWO, KOWALSTWO, GOTOWANIE
}