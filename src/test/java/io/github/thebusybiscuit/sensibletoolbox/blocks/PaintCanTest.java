package io.github.thebusybiscuit.sensibletoolbox.blocks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.bukkit.DyeColor;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockbukkit.mockbukkit.MockBukkit;

import io.github.thebusybiscuit.sensibletoolbox.SensibleToolboxPlugin;

class PaintCanTest {

    @BeforeEach
    void setUp() {
        MockBukkit.mock();
        MockBukkit.load(SensibleToolboxPlugin.class);
    }

    @AfterEach
    void tearDown() {
        MockBukkit.unmock();
    }

    @Test
    void testFrozenPaintCanRoundTripsWithPaint() {
        PaintCan original = new PaintCan();
        original.setColor(DyeColor.RED);
        original.setPaintLevel(75);

        YamlConfiguration conf = original.freeze();
        PaintCan restored = new PaintCan(conf);

        assertEquals(DyeColor.RED, restored.getColor());
        assertEquals(75, restored.getPaintLevel());
        // The recipe book builds the level icon from restored cans (GUI click NPE on Dallas).
        restored.getLevelIcon();
    }

    @Test
    void testMissingColorDefaultsToWhite() {
        YamlConfiguration conf = new PaintCan().freeze();
        conf.set("paintColor", null);

        assertEquals(DyeColor.WHITE, new PaintCan(conf).getColor());
    }
}
