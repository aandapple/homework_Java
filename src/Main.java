public class Main {
    public static void main(String[] args) {
        Garage garage = new Garage();
        Car first = new Car("A111AA", "Toyota", 2022, 30000, true);
        garage.add(first);
        garage.add(new Car("B222BB", "Kia", 2024, 10000, true));
        garage.add(new Car("C333CC", "Toyota", 2018, 80000, true));
        garage.add(new Car("D444DD", "Lada", 2023, 15000, false));
        garage.add(new Car("E555EE", "Kia", 2021, 20000, true));

        System.out.println("Все автомобили: " + garage.getAll());
        System.out.println("Поиск: " + garage.findByPlate("A111AA"));
        System.out.println("Свободные после 2020 года: " + garage.availablePlatesNewerThan(2020));
        System.out.println("Группировка: " + garage.groupByModel());
        try {
            new Car("F666FF", "Lada", 1980, 1000, true);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            garage.add(first);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Удаление: " + garage.remove("C333CC"));
        System.out.println("После удаления: " + garage.getAll());
    }
}
