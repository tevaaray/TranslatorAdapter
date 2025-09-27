// Target interface
interface Translator {
    String translate(String text);
}

// Adaptee: already existing functionality (EN -> RU)
class EnglishToRussianTranslator {
    public String translateEnglishToRussian(String text) {
        return "Translation (EN->RU): " + text.replace("Task completed", "Задание выполнено");
    }
}

// Adapter: makes Adaptee compatible with Target
class EnglishToRussianAdapter implements Translator {
    private final EnglishToRussianTranslator adaptee;

    public EnglishToRussianAdapter(EnglishToRussianTranslator adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public String translate(String text) {
        return adaptee.translateEnglishToRussian(text);
    }
}

// Another Adaptee (RU -> EN)
class RussianToEnglishTranslator {
    public String translateRussianToEnglish(String text) {
        return "Translation (RU->EN): " + text.replace("Задание выполнено", "Task completed");
    }
}

// Another Adapter
class RussianToEnglishAdapter implements Translator {
    private final RussianToEnglishTranslator adaptee;

    public RussianToEnglishAdapter(RussianToEnglishTranslator adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public String translate(String text) {
        return adaptee.translateRussianToEnglish(text);
    }
}
