public class Main {
    public static void main(String[] args) {
        BonusMilesService service = new BonusMilesService();
        int price = 34_895;
        int miles = service.calculate(price); 
        System.out.println(miles);
    }
}