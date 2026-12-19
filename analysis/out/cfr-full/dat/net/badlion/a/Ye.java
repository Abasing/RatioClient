/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Color;
import java.util.Locale;
import net.badlion.a.XR;
import net.badlion.a.Xe;
import net.badlion.a.aBN;
import net.badlion.a.db;
import net.badlion.a.gN;
import net.badlion.a.gO;
import net.badlion.clientcommon.util.W;

@aBN
public class ye {
    private static int imagePanelId = 0;
    private final transient int id = imagePanelId++;
    private String title = "";
    private int color;
    private String colorString = "0xFFFFFFFF";
    private int hoverColor;
    private String hoverColorString = "0xFFFFFFFF";
    private boolean fade = false;
    private String imageUrl;
    private boolean darkenImage = true;
    private transient gN textureKey;
    private String urlRedirect = "https://badlion.net";
    private transient boolean initTextures = false;
    private boolean panorama = false;
    private Xe facing = Xe.DOWN;
    private float blurriness;

    public void init() {
        Color color = W.mo(this.colorString.substring(2));
        this.color = (int)Long.parseLong(String.format(Locale.ROOT, "%02x%02x%02x%02x", color.getAlpha(), color.getRed(), color.getGreen(), color.getBlue()), 16);
        color = W.mo(this.hoverColorString.substring(2, this.colorString.length()));
        this.hoverColor = (int)Long.parseLong(String.format(Locale.ROOT, "%02x%02x%02x%02x", color.getAlpha(), color.getRed(), color.getGreen(), color.getBlue()), 16);
        this.textureKey = gO.b("main_menu_panel_" + this.id, this.imageUrl).U(true).oN();
    }

    public void yN() {
        if (this.textureKey != null) {
            db.jl.mg(this.textureKey.nz());
            this.textureKey = null;
        }
    }

    public void aB(boolean bl2) {
        if (this.textureKey == null) {
            gO gO2 = gO.b("main_menu_panel_" + this.id, this.imageUrl).U(true);
            this.textureKey = bl2 ? gO2.oN() : gO2.oM();
        }
    }

    public boolean yO() {
        return this.initTextures;
    }

    public void aC(boolean bl2) {
        this.initTextures = bl2;
    }

    public gN getTextureKey() {
        return this.textureKey;
    }

    public String getTitle() {
        return this.title;
    }

    public String yP() {
        return this.urlRedirect;
    }

    public String bC(String string) {
        return XR.a(this.urlRedirect, "announcements", "minecraft", string);
    }

    public String yQ() {
        return this.imageUrl;
    }

    public boolean equals(Object object) {
        return object instanceof ye && this.id == ((ye)object).id;
    }

    public boolean yR() {
        return this.panorama;
    }

    public Xe kJ() {
        return this.facing;
    }

    public float yS() {
        return this.blurriness;
    }
}

