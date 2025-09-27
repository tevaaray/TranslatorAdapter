// Client class demonstrating the Adapter pattern
public class TranslatorDemo {
    public static void main(String[] args) {
        // Create adapters for both directions
        Translator enToRu = new EnglishToRussianAdapter(new EnglishToRussianTranslator());
        Translator ruToEn = new RussianToEnglishAdapter(new RussianToEnglishTranslator());

        // Input texts
        String englishText = "Task completed";
        String russianText = "Задание выполнено";

        // Use unified Translator interface for both translations
        System.out.println(enToRu.translate(englishText));
        System.out.println(ruToEn.translate(russianText));
    }
}
