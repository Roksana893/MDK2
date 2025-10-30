import java.util.*;

//ИНТЕРФЕЙС Animal
interface Animal {
    void makeSound();
    void feed();
}

// АБСТРАКТНЫЙ КЛАСС Vertebrate
abstract class Vertebrate implements Animal {
    protected String name;
    protected int age;
    protected double weight;

    public Vertebrate(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    // Общие методы для всех позвоночных
    public void sleep() {
        System.out.println(name + " спит");
    }

    public void move() {
        System.out.println(name + " двигается");
    }

    // Геттеры (инкапсуляция)
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', age=" + age + ", weight=" + weight + "}";
    }
}

// АБСТРАКТНЫЙ КЛАСС Reptile
abstract class Reptile extends Vertebrate {
    public Reptile(String name, int age, double weight) {
        super(name, age, weight);
    }

    // Специфический метод для рептилий
    public void baskInSun() {
        System.out.println(name + " греется на солнце");
    }
}

// КОНКРЕТНЫЕ КЛАССЫ ЖИВОТНЫХ
class Lion extends Vertebrate {
    public Lion(String name, int age, double weight) {
        super(name, age, weight);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " рычит: РРРРРР!");
    }

    @Override
    public void feed() {
        System.out.println(name + " ест мясо");
    }

    // Специфический метод для львов
    public void hunt() {
        System.out.println(name + " охотится");
    }
}

class Elephant extends Vertebrate {
    public Elephant(String name, int age, double weight) {
        super(name, age, weight);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " трубит: ТУУУУУУ!");
    }

    @Override
    public void feed() {
        System.out.println(name + " ест фрукты и овощи");
    }

    // Специфический метод для слонов
    public void sprayWater() {
        System.out.println(name + " обливается водой");
    }
}

class Snake extends Reptile {
    public Snake(String name, int age, double weight) {
        super(name, age, weight);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " шипит: Шшшшшш!");
    }

    @Override
    public void feed() {
        System.out.println(name + " ест грызунов");
    }

    // Специфический метод для змей
    public void shedSkin() {
        System.out.println(name + " сбрасывает кожу");
    }
}

// КЛАСС ENCLOSURE С ИНКАПСУЛЯЦИЕЙ
class Enclosure {
    private String name;
    private double area;
    private List<Animal> animals; // Инкапсуляция - приватное поле

    public Enclosure(String name, double area) {
        this.name = name;
        this.area = area;
        this.animals = new ArrayList<>();
    }

    // Контролируемый доступ к списку животных (инкапсуляция)
    public void addAnimal(Animal animal) {
        animals.add(animal);
        System.out.println(animal.getClass().getSimpleName() + " " +
                ((Vertebrate)animal).getName() + " добавлен в вольер");
    }

    public void removeAnimal(Animal animal) {
        animals.remove(animal);
        System.out.println(animal.getClass().getSimpleName() + " " +
                ((Vertebrate)animal).getName() + " удален из вольера");
    }

    // Геттер для доступа к животным (инкапсуляция)
    public List<Animal> getAnimals() {
        return new ArrayList<>(animals); // Возвращаем копию для защиты данных
    }

    public void displayAnimals() {
        System.out.println("Вольер '" + name + "' (площадь: " + area + " м²):");
        for (Animal animal : animals) {
            System.out.println("  - " + animal);
        }
    }

    public void makeAllSounds() {
        System.out.println("Все животные в вольере '" + name + "' издают звуки:");
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }

    public void feedAllAnimals() {
        System.out.println("Кормление всех животных в вольере '" + name + "':");
        for (Animal animal : animals) {
            animal.feed();
        }
    }

    // Геттеры
    public String getName() { return name; }
    public double getArea() { return area; }
}

// ГЛАВНЫЙ КЛАСС
public class Main {
    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ ЗООПАРКОМ ===\n");

        // Создание вольеров
        Enclosure savanna = new Enclosure("Саванна", 500.0);
        Enclosure terrarium = new Enclosure("Террариум", 50.0);

        // Создание и добавление животных (полиморфизм)
        Animal simba = new Lion("Симба", 5, 190.5);
        Animal dumbo = new Elephant("Дамбо", 10, 4500.0);
        Animal kaa = new Snake("Каа", 3, 15.5);

        savanna.addAnimal(simba);
        savanna.addAnimal(dumbo);
        terrarium.addAnimal(kaa);

        System.out.println();

        // Отображение информации о вольерах
        savanna.displayAnimals();
        System.out.println();
        terrarium.displayAnimals();

        System.out.println("\n4. ДЕМОНСТРАЦИЯ ПОЛИМОРФИЗМА:");
        System.out.println("Один и тот же код (animal.makeSound()) для разных животных:");
        simba.makeSound();
        dumbo.makeSound();
        kaa.makeSound();

        System.out.println();
        savanna.makeAllSounds();
        System.out.println();
        terrarium.makeAllSounds();

        System.out.println("\n5. КОРМЛЕНИЕ ЖИВОТНЫХ:\n");
        savanna.feedAllAnimals();
        System.out.println();
        terrarium.feedAllAnimals();

        System.out.println("\n6. СПЕЦИФИЧЕСКИЕ МЕТОДЫ ЖИВОТНЫХ:");
        // Демонстрация специфических методов через приведение типов
        ((Lion) simba).hunt();
        ((Elephant) dumbo).sprayWater();
        ((Snake) kaa).baskInSun();
        ((Snake) kaa).shedSkin();

        System.out.println("\n=== ДЕМОНСТРАЦИЯ ЗАВЕРШЕНА ===");
    }
}