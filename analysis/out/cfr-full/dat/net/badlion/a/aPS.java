/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import javax.imageio.ImageIO;
import net.badlion.a.LC;
import net.badlion.a.WI;
import net.badlion.a.WJ;
import net.badlion.a.db;

public enum aps {
    THE_END(LC.cW("The End"), 0.15f, 0.0f, 0.27f, 0.88f),
    CRIMSON_ISLE(LC.cW("Crimson Isle"), 0.45f, 0.0f, 0.3f, 0.64f),
    THE_PARK(LC.cW("The Park"), 0.04f, 0.25f, 0.2f, 1.08f),
    SPIDERS_DEN(LC.cW("Spider's Den"), 0.25f, 0.35f, 0.3f, 0.57f),
    DEEP_CAVERNS(LC.cW("Deep Caverns"), 0.72f, 0.23f, 0.15f, 1.29f),
    GOLD_MINE(LC.cW("Gold Mine"), 0.57f, 0.4f, 0.12f, 1.32f),
    THE_BARN(LC.cW("The Barn"), 0.55f, 0.65f, 0.25f, 0.5625f),
    HUB(LC.cW("Hub"), 0.19f, 0.6f, 0.4f, 0.65f),
    MUSHROOM_DESERT(LC.cW("Mushroom Desert"), 0.75f, 0.43f, 0.25f, 0.725f),
    PRIVATE_ISLAND(LC.cW("Private Island"), 0.15f, 0.85f, 0.05f, 1.19f),
    THE_GARDEN(LC.cW("The Garden"), 0.05f, 0.75f, 0.08f, 0.565f),
    DUNGEON_HUB(LC.cW("Dungeon Hub"), 0.7f, 0.85f, 0.03f, 2.17f);

    public static final float IMAGE_SCALED_DOWN_FACTOR = 0.75f;
    private final String label;
    private final float x;
    private final float y;
    private final float w;
    private final float h;
    private String textureKey;
    private final WJ resourceLocation;
    private BufferedImage bufferedImage;

    private aps(String string2, float f2, float f3, float f4, float f5) {
        this.label = string2;
        this.x = f2;
        this.y = f3;
        this.w = f4;
        this.h = f5;
        this.resourceLocation = db.jd.n("skyblockaddons", "islands/" + this.name().toLowerCase(Locale.US).replace("_", "") + ".png");
        WI wI2 = db.minecraft.UN().o(this.resourceLocation);
        if (wI2 == null) {
            return;
        }
        try (InputStream inputStream = wI2.getInputStream();){
            this.bufferedImage = ImageIO.read(inputStream);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public String getLabel() {
        return LC.translate(this.label, new Object[0]);
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public float getW() {
        return this.w;
    }

    public float getH() {
        return this.h;
    }

    public String getTextureKey() {
        if (this.textureKey == null) {
            this.textureKey = db.jl.a("sba-warp-island-" + this.name(), "skyblockaddons", "islands/" + this.name().toLowerCase(Locale.US).replace("_", "") + ".png", true, true, true, false);
        }
        return this.textureKey;
    }

    public WJ getResourceLocation() {
        return this.resourceLocation;
    }

    public BufferedImage getBufferedImage() {
        return this.bufferedImage;
    }
}

