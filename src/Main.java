import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        /**
         * Set / HashSet
         * Создание множества
         * Создайте HashSet<String>, добавьте 5 слов и выведите все элементы
         */
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Pascal");
        hashSet.add("Delphi");
        hashSet.add("C++");
        hashSet.add("Java");
        hashSet.add("Python");
        System.out.println(hashSet);

        /**
         * Проверка на наличие элемента
         * Проверьте, содержится ли слово "java" в множестве
         */
        System.out.printf("В множестве содержится слово 'Java': %s\n", hashSet.contains("Java"));

        /**
         * Удаление элемента
         * Удалите слово "python" из множества (если оно есть)
         */
        if (hashSet.remove("Python")) {
            System.out.println("Из множества удалено слово 'Python'");
        }
        System.out.println(hashSet);

        /**
         * Подсчёт уникальных
         * Дан список строк с повторами. Добавьте их в HashSet и выведите количество уникальных слов
         */
        String[] stringList = new String[]{"Pascal", "Delphi", "Pascal", "C++", "Java", "Python", "Delphi", "Fortran"};
        Set<String> stringsHashSet = new HashSet<>();
        Collections.addAll(stringsHashSet, stringList);
        System.out.println("Количество уникальных слов в списке: " + stringsHashSet.size());

        /**
         * Map / HashMap
         * Создание и вывод Map
         * Создайте HashMap<String, Integer> с названиями предметов и оценками. Выведите все пары ключ-значение
         */
        Map<String, Integer> hashMap = new HashMap<>(
                Map.of(
                        "Math", 5,
                        "Алгебра", 5,
                        "Геометрия", 5,
                        "Physics", 5,
                        "Музыка", 4,
                        "Окружающий мир", 4,
                        "Русский язык", 4,
                        "English", 3,
                        "History", 3,
                        "География", 4
                ));
        printHashMap(hashMap, "По предмету ", " оценка ");

        /**
         * Получение значения по ключу
         * Выведите значение по ключу "Math".
         */
        System.out.printf("Значение по ключу 'Math' равно %s\n", hashMap.get("Math"));

        /**
         * Изменение значения
         * Измените значение по ключу "English" на 5
         */
        hashMap.replace("English", 5);
        printHashMap(hashMap, "По предмету ", " оценка ");

        /**
         * Проверка наличия ключа
         * Проверьте, есть ли в мапе ключ "History"
         */
        System.out.println("Ключ 'History' есть в списке: " + hashMap.containsKey("History"));

        /**
         * Удаление ключа
         * Удалите ключ "Physics" из мапы
         */
        hashMap.remove("Physics");
        System.out.println("Удалили ключ 'Physics' из списка");
        printHashMap(hashMap, "По предмету ", " оценка ");

        /**
         * Анаграммы
         * Напишите метод areAnagrams(String a, String b), который возвращает true, если строки состоят из одинаковых символов (используйте Map<Character, Integer>).
         */
        System.out.println("Строки являются анаграммами: " + areAnagrams("кулон", "клоун"));

        /**
         * Поиск дубликатов с помощью Set
         * Напишите метод hasDuplicates(List<Integer> list) — возвращает true, если в списке есть дубликаты
         */
        System.out.println("В списке есть дубликаты: " + hasDuplicates(new ArrayList<>(List.of(11, 22, 33, 43, 44, 5))));

        /**
         * Рейтинг студентов
         * Дан Map<String, Integer> (имя студента → балл). Верните имя студента с максимальным баллом
         */
        Map<String, Integer> studentHashMap = new HashMap<>(
                Map.of(
                        "Иванов", 42,
                        "Петров", 27,
                        "Сидоров", 30,
                        "Быстрый", 15,
                        "Смелый", 25,
                        "Умелый", 42
                ));
        System.out.println("Студент(ы) с максимальным балом: " + getStudentMaxBall(studentHashMap));

        /**
         * Словарь синонимов
         * Создайте Map<String, Set<String>> — ключ: слово, значение: набор синонимов. Реализуйте метод addSynonym(String word, String synonym)
         */
        Map<String, Set<String>> synHashMap = new HashMap<>();
        synHashMap.put("магазин", new HashSet<>(List.of("лавка", "супермаркет", "универсам", "универмаг")));
        synHashMap.put("телефон", new HashSet<>(List.of("мобильник", "смартфон", "мобила", "звонилка", "айфон")));
        System.out.println(synHashMap);
        addSynonym(synHashMap, "магазин", "гастроном");
        System.out.println(synHashMap);
        addSynonym(synHashMap, "велосипед", "велик");
        System.out.println(synHashMap);
    }

    public static void printHashMap(Map<?, Integer> hashMap, String captionKey,  String captionValue) {
        for (Map.Entry<?, Integer> entry : hashMap.entrySet()) {
            System.out.println(captionKey + entry.getKey() + captionValue + entry.getValue());
        }
    }

    public static boolean areAnagrams(String a, String b) {
        if (a == null || b == null || a.isEmpty() || b.isEmpty() || a.length() != b.length()) {
            return false;
        }
        Map<Character, Integer> charMap1 = areStringToMap(a);
        return charMap1.equals(areStringToMap(b));
    }

    public static Map areStringToMap(String strInput) {
        Map<Character, Integer> hashMap = new HashMap<>();
        for (char a : strInput.toLowerCase().toCharArray()) {
            hashMap.put(a, hashMap.getOrDefault(a, 0) + 1);
        }
        return hashMap;
    }

    public static boolean hasDuplicates(List<Integer> list) {
        Set<Integer> set = new HashSet<>(list);
        return set.size() < list.size();
    }

    public static String getStudentMaxBall(Map<String, Integer> hashMap) {
        int maxRating = Collections.max(hashMap.values());
        String stringName = "";
        String stingDelimiter = "";
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            if (entry.getValue().equals(maxRating)) {
                stringName = stringName + stingDelimiter + entry.getKey();
                stingDelimiter = ", ";
            }
        }
        return stringName;
    }

    public static void addSynonym(Map<String, Set<String>> set, String word, String synonym) {
        Set<String> synSet = set.get(word);
        if (synSet == null) {
            set.put(word, new HashSet<>(List.of(synonym)));
            return;
        }
        synSet.add(synonym);
        set.put(word, synSet);
    }
}