package by.ilya.telegrambot.bot.dto;

public record CallbackData(String namespace, String value) {

    private static final String SEPARATOR = ":";

    public static CallbackData parse(String raw) {
        if (raw == null) {
            return null;
        }
        int separatorIndex = raw.indexOf(SEPARATOR);
        if (separatorIndex < 0) {
            return null;
        }
        return new CallbackData(raw.substring(0, separatorIndex), raw.substring(separatorIndex + 1));
    }

    public String encode() {
        return namespace + SEPARATOR + value;
    }
}
