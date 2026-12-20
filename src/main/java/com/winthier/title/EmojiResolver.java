package com.winthier.title;

import com.cavetale.core.font.Emoji;
import net.kyori.adventure.text.minimessage.Context;
import net.kyori.adventure.text.minimessage.tag.Tag;
import net.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

/**
 * Resolve MiniMessage tags of the form {@code <emoji:name>}.
 */
public final class EmojiResolver implements TagResolver {
    public static final EmojiResolver INSTANCE = new EmojiResolver();

    private EmojiResolver() { }

    @Override
    public boolean has(final String name) {
        return name.equals("emoji");
    }

    /**
     * Unknown emoji yield null, which leaves the tag as literal text.
     */
    @Override
    public Tag resolve(final String name, final ArgumentQueue arguments, final Context ctx) {
        if (!has(name)) return null;
        final Emoji emoji = Emoji.getEmoji(arguments.popOr("Emoji name expected").value());
        return emoji != null
            ? Tag.selfClosingInserting(emoji.getComponent())
            : null;
    }
}
