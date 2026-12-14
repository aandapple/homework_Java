import java.util.*;
import java.util.stream.Collectors;

public class Garage {
    private final Map<String, Car> cars = new HashMap<>();

    public void add(Car x) {
        if (cars.containsKey(x.getPlate())) {
            throw new IllegalArgumentException("Автомобиль с таким номером уже существует");
        }
        cars.put(x.getPlate(), x);
    }

    public Optional<Car> findByPlate(String plate) {
        return Optional.ofNullable(cars.get(plate));
    }

    public boolean remove(String plate) {
        return cars.remove(plate) != null;
    }

    public List<Car> getAll() {
        return new ArrayList<>(cars.values());
    }

    public List<String> availablePlatesNewerThan(int year) {
        return cars.values().stream()
                .filter(c -> c.isAvailable() && c.getYear() > year)
                .sorted(Comparator.comparingInt(c -> c.getMileageKm()))
                .map(c -> c.getPlate())
                .collect(Collectors.toList());
    }

    public Map<String, List<Car>> groupByModel() {
        return cars.values().stream()
                .collect(Collectors.groupingBy(c -> c.getModel()));
    }
}
