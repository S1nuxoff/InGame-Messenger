package com.sinuxoff.ingamemessenger.core.server;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StickerStoreTest {
    private static JsonObject pack(StickerStore s, String id) {
        for (var p : JsonParser.parseString(s.index()).getAsJsonObject().getAsJsonArray("packs")) {
            if (p.getAsJsonObject().get("id").getAsString().equals(id)) {
                return p.getAsJsonObject();
            }
        }
        return null;
    }

    @Test
    void starterPackComesOnce(@TempDir Path dir) throws IOException {
        List<String> log = new ArrayList<>();
        StickerStore s = new StickerStore(dir, log::add);
        s.load();
        JsonObject tw = pack(s, "twemoji");
        assertNotNull(tw, "the starter pack is there on the first start");
        assertTrue(tw.get("emoji").getAsBoolean());
        assertEquals("Twemoji", tw.get("title").getAsString());
        assertTrue(tw.getAsJsonArray("stickers").size() >= 60);
        assertEquals("joy", tw.getAsJsonArray("stickers").get(0).getAsJsonObject().get("id").getAsString(), "its icon first");
        assertNotNull(s.image("twemoji", "joy", false));

        // removed by the owner: not back on the next start
        try (var files = Files.walk(dir.resolve("emoji/twemoji"))) {
            files.sorted(java.util.Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        }
        s.load();
        assertNull(pack(s, "twemoji"));
    }

    @Test
    void ownTwemojiFolderIsLeftAlone(@TempDir Path dir) throws IOException {
        Path own = Files.createDirectories(dir.resolve("emoji/twemoji"));
        Files.write(own.resolve("mine.png"), Files.readAllBytes(Path.of("src/main/resources/ingamemessenger/starter-emoji/twemoji/joy.png")));
        StickerStore s = new StickerStore(dir, x -> {
        });
        s.load();
        JsonObject tw = pack(s, "twemoji");
        assertNotNull(tw);
        assertEquals(1, tw.getAsJsonArray("stickers").size(), "nothing added into the owner's own folder");
        assertTrue(Files.exists(dir.resolve("emoji/.starter-pack")));
    }
}
