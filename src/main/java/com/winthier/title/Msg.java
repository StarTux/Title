package com.winthier.title;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.ParsingException;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import static net.kyori.adventure.text.minimessage.MiniMessage.miniMessage;

public final class Msg {
    public static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();

    private Msg() { }

    /**
     * Parse a component from either MiniMessage or JSON.  Input
     * starting with {@code <} is MiniMessage, which can never be
     * valid JSON.
     */
    public static Component parseComponent(String in) {
        try {
            if (in.startsWith("<")) return miniMessage().deserialize(in, EmojiResolver.INSTANCE);
            return GsonComponentSerializer.gson().deserialize(in);
        } catch (JsonSyntaxException | ParsingException e) {
            e.printStackTrace();
            return Component.empty();
        }
    }

    public static String toCamelCase(String in) {
        return in.substring(0, 1).toUpperCase()
            + in.substring(1).toLowerCase();
    }

    public static String toCamelCase(String[] in) {
        String[] out = new String[in.length];
        for (int i = 0; i < in.length; i += 1) {
            out[i] = toCamelCase(in[i]);
        }
        return String.join(" ", out);
    }

    public static String toCamelCase(Enum en) {
        return toCamelCase(en.name().split("_"));
    }
}
