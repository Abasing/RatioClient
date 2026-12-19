/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL20
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.util;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.Xl;
import net.badlion.a.Yl;
import net.badlion.a.aCN;
import net.badlion.a.aaW;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aJ;
import net.badlion.clientcommon.util.aK;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.bV;
import net.badlion.clientcommon.util.bg;
import net.badlion.clientcommon.util.bl;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class bk {
    private static final Logger LOGGER = LogManager.getLogger(bk.class);
    public static final char cGT = '\u2758';
    private final Map<b, a> aAu = new EnumMap<b, a>(b.class);
    private final boolean cGU = db.iW.aez();

    public bk() {
        for (b b2 : b.values()) {
            a a2 = new a(b2, null);
            a2.cHa = b2 == b.SIGN;
            this.aAu.put(b2, a2);
        }
    }

    public void b(b b2) {
        this.aAu.get((Object)b2).bCb();
        if (b2 == b.SCOREBOARD) {
            this.aAu.get((Object)b.SCOREBOARD_VANILLA).bCb();
        } else if (b2 == b.GUI_INGAME) {
            this.aAu.get((Object)b.GUI_INGAME_VANILLA).bCb();
        } else if (b2 == b.GUI_INGAME_BLUR) {
            this.aAu.get((Object)b.GUI_INGAME_VANILLA_BLUR).bCb();
        } else if (b2 == b.GUI_INGAME_CHAT_BLUR) {
            this.aAu.get((Object)b.GUI_INGAME_CHAT_VANILLA_BLUR).bCb();
        } else if (b2 == b.POST_HUD) {
            this.aAu.get((Object)b.POST_HUD_VANILLA).bCb();
        }
    }

    public void a(b b2, MutableInt mutableInt, String string, int n2, int n3, int n4, boolean bl2) {
        this.aAu.get((Object)b2).a(mutableInt, ab.mr(string), n2, n3, n4, bl2);
    }

    public void a(MutableInt mutableInt, String string, int n2, int n3, aCN aCN2, boolean bl2, boolean bl3) {
        this.aAu.get((Object)b.GUI_INGAME).a(mutableInt, ab.mr(string), n2, n3, aCN2, bl2, bl3);
    }

    public void a(MutableInt mutableInt, String string, int n2, int n3, int n4, boolean bl2) {
        this.aAu.get((Object)b.GUI_INGAME).a(mutableInt, ab.mr(string), n2, n3, n4, bl2);
    }

    public void a(MutableInt mutableInt, String string, int n2, int n3, aCN aCN2, boolean bl2) {
        this.aAu.get((Object)b.GUI_INGAME).a(mutableInt, ab.mr(string), n2, n3, aCN2, bl2);
    }

    public void a(b b2, MutableInt mutableInt, String string, int n2, int n3, aCN aCN2, boolean bl2) {
        this.aAu.get((Object)b2).a(mutableInt, ab.mr(string), n2, n3, aCN2, bl2);
    }

    public void a(b b2, MutableInt mutableInt, Xl xl2, int n2, int n3, int n4, boolean bl2) {
        this.aAu.get((Object)b2).a(mutableInt, xl2, n2, n3, n4, bl2);
    }

    public void a(MutableInt mutableInt, Xl xl2, int n2, int n3, aCN aCN2, boolean bl2, boolean bl3) {
        this.aAu.get((Object)b.GUI_INGAME).a(mutableInt, xl2, n2, n3, aCN2, bl2, bl3);
    }

    public void a(MutableInt mutableInt, Xl xl2, int n2, int n3, int n4, boolean bl2) {
        this.aAu.get((Object)b.GUI_INGAME).a(mutableInt, xl2, n2, n3, n4, bl2);
    }

    public void a(MutableInt mutableInt, Xl xl2, int n2, int n3, aCN aCN2, boolean bl2) {
        this.aAu.get((Object)b.GUI_INGAME).a(mutableInt, xl2, n2, n3, aCN2, bl2);
    }

    public void a(b b2, MutableInt mutableInt, Xl xl2, int n2, int n3, aCN aCN2, boolean bl2) {
        this.aAu.get((Object)b2).a(mutableInt, xl2, n2, n3, aCN2, bl2);
    }

    public void clearCache() {
        for (a a2 : this.aAu.values()) {
            a2.clearCache();
        }
    }

    public boolean Mm() {
        if (db.minecraft.getGameSettings().ahT()) {
            return false;
        }
        db db2 = db.getInstance();
        return db2.getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue() && this.cGU && db.minecraft.UO().acd();
    }

    public boolean bBY() {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        boolean bl2 = aaW.e(aaW.c.HOTBAR);
        return yl2.getBetterframesConfig().getFpsBoost().booleanValue() && this.cGU && !bl2 && db.minecraft.UO().acd();
    }

    public boolean bBZ() {
        db db2 = db.getInstance();
        return db2.getWrapper().getActiveModProfile().getBetterframesConfig().getFpsBoost().booleanValue() && this.cGU;
    }

    public int c(b b2) {
        return this.aAu.get((Object)b2).currentIndex++;
    }

    public int bCa() {
        return this.aAu.get((Object)b.GUI_INGAME).currentIndex++;
    }

    private static class a {
        private final transient bg aBb;
        private final transient bg cGV;
        private final transient bg cGW;
        private transient int asO;
        private transient boolean initialized = false;
        private final transient aK aqg;
        private final transient aK cGX;
        private final transient aJ asm;
        private transient int aqh;
        private int currentIndex = 0;
        private final Map<MutableInt, bV> aqi = new HashMap<MutableInt, bV>();
        private final Set<MutableInt> cGY = new LinkedHashSet<MutableInt>();
        private final Set<MutableInt> cGZ = new LinkedHashSet<MutableInt>();
        private boolean aql = false;
        private boolean cHa = false;
        private final b cHb;

        private a(b b2) {
            this.cHb = b2;
            if (db.getInstance().fr().is1_17AndUp()) {
                this.asO = GL30.glGenVertexArrays();
            }
            this.aqg = new aK();
            this.aqg.flip();
            this.aBb = new bg(34962, 35048);
            this.cGX = new aK();
            this.cGX.flip();
            this.cGV = new bg(34962, 35048);
            this.asm = new aJ();
            this.asm.flip();
            this.cGW = new bg(34962, 35048);
            GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
        }

        private void clearCache() {
            this.aqi.clear();
        }

        private void gt() {
            try {
                this.aqg.clear();
                this.cGX.clear();
                this.asm.clear();
                this.aqh = 0;
                for (MutableInt mutableInt : this.cGY) {
                    bV bV2 = this.aqi.get(mutableInt);
                    if (bV2 == null) continue;
                    float[] fArray = bV2.PF();
                    if (fArray == null) {
                        boolean bl2 = this.cHb == b.GUI_INGAME_VANILLA || this.cHb == b.GUI_INGAME_VANILLA_BLUR || this.cHb == b.GUI_INGAME_CHAT_VANILLA_BLUR || this.cHb == b.POST_HUD_VANILLA;
                        bV2.a(bV2.cIN, (int)bV2.azy, (int)bV2.azz, bV2.defaultColor, true, bV2.shadow, bl2);
                        fArray = bV2.PF();
                        if (fArray == null) continue;
                    }
                    this.aqh += bV2.PE() * 4;
                    this.aqg.d(fArray);
                    this.cGX.d(bV2.bCM());
                    float[] fArray2 = bV2.bCN();
                    for (int i2 = 0; i2 < fArray2.length / 4; ++i2) {
                        int n2 = i2 * 4;
                        int n3 = (int)(fArray2[n2] * 255.0f);
                        int n4 = (int)(fArray2[n2 + 1] * 255.0f);
                        int n5 = (int)(fArray2[n2 + 2] * 255.0f);
                        int n6 = (int)(fArray2[n2 + 3] * 255.0f);
                        int n7 = n6 << 24 | n5 << 16 | n4 << 8 | n3;
                        this.asm.putInt(n7);
                    }
                }
                this.aqg.flip();
                this.cGX.flip();
                this.asm.flip();
                this.aBb.d(this.aqg.bBz());
                this.cGV.d(this.cGX.bBz());
                this.cGW.h(this.asm.getByteBuffer());
                GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
            }
            catch (Exception exception) {
                String string = "Rendered string amount: " + this.aqi.size();
                LOGGER.warn("Something went wrong while updating the buffer data! " + string, (Throwable)exception);
            }
        }

        private void bCb() {
            if (db.customFontManager.Lr()) {
                return;
            }
            if (this.cGY.isEmpty() && !this.cGZ.isEmpty()) {
                this.cGZ.clear();
            }
            if (this.aql || !this.cGZ.isEmpty() || db.getInstance().fr().is1_14AndUp() && !this.cGY.isEmpty() && this.aqh == 0) {
                this.gt();
                this.aql = false;
            }
            if (this.cGY.isEmpty()) {
                return;
            }
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.aem();
            db.iW.adT();
            if (db.getInstance().fr().is1_17AndUp()) {
                this.bCc();
            } else {
                if (this.cHb.usesVanillaFont()) {
                    db.minecraft.UO().abZ();
                } else {
                    db.minecraft.UO().abY();
                }
                this.aBb.aWD();
                GL11.glVertexPointer((int)3, (int)5126, (int)0, (long)0L);
                this.cGW.aWD();
                GL11.glColorPointer((int)4, (int)5121, (int)0, (long)0L);
                this.cGV.aWD();
                GL11.glTexCoordPointer((int)2, (int)5126, (int)0, (long)0L);
                GL11.glEnableClientState((int)32884);
                GL11.glEnableClientState((int)32888);
                GL11.glEnableClientState((int)32886);
                GL11.glDrawArrays((int)7, (int)0, (int)this.aqh);
                GL11.glDisableClientState((int)32886);
                GL11.glDisableClientState((int)32888);
                GL11.glDisableClientState((int)32884);
                GL15.glBindBuffer((int)34962, (int)db.iW.aeJ());
            }
            for (MutableInt mutableInt : this.cGY) {
                bV bV2 = this.aqi.get(mutableInt);
                if (bV2 == null) continue;
                if (bV2.aBq != null) {
                    for (bV.b b2 : bV2.aBq) {
                        b2.render();
                    }
                }
                if (bV2.aBr.isEmpty()) continue;
                for (bV.a a2 : bV2.aBr) {
                    a2.render();
                }
            }
            this.cGZ.clear();
            this.cGZ.addAll(this.cGY);
            this.cGY.clear();
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }

        public void bCc() {
            int n2;
            int n3 = db.minecraft.UO().dE(this.cHb == b.GUI_INGAME_VANILLA || this.cHb == b.GUI_INGAME_VANILLA_BLUR || this.cHb == b.GUI_INGAME_CHAT_VANILLA_BLUR || this.cHb == b.POST_HUD_VANILLA);
            GL30.glBindVertexArray((int)this.asO);
            if (!this.initialized) {
                this.initialized = true;
                n2 = GL20.glGetAttribLocation((int)n3, (CharSequence)"Position");
                int n4 = GL20.glGetAttribLocation((int)n3, (CharSequence)"Color");
                int n5 = GL20.glGetAttribLocation((int)n3, (CharSequence)"UV0");
                this.aBb.aWD();
                GL20.glEnableVertexAttribArray((int)n2);
                GL20.glVertexAttribPointer((int)n2, (int)3, (int)5126, (boolean)false, (int)0, (long)0L);
                this.cGW.aWD();
                GL20.glEnableVertexAttribArray((int)n4);
                GL20.glVertexAttribPointer((int)n4, (int)4, (int)5121, (boolean)true, (int)0, (long)0L);
                this.cGV.aWD();
                GL20.glEnableVertexAttribArray((int)n5);
                GL20.glVertexAttribPointer((int)n5, (int)2, (int)5126, (boolean)false, (int)0, (long)0L);
            }
            n2 = this.aqh / 4 * 6;
            Pair<Integer, Integer> pair = db.jh.dc(n2);
            GL15.glBindBuffer((int)34963, (int)pair.getA());
            GL11.glDrawElements((int)4, (int)n2, (int)pair.getB(), (long)0L);
            GL30.glBindVertexArray((int)db.iW.aeI());
            GL20.glUseProgram((int)db.iW.aeL());
        }

        private void a(MutableInt mutableInt, Xl xl2, int n2, int n3, int n4, boolean bl2) {
            if ((n4 & 0xFC000000) == 0) {
                n4 |= 0xFF000000;
            }
            this.a(mutableInt, xl2, n2, n3, new aCN(n4), bl2, false);
        }

        private void a(MutableInt mutableInt, Xl xl2, int n2, int n3, aCN aCN2, boolean bl2) {
            this.a(mutableInt, xl2, n2, n3, aCN2, bl2, false);
        }

        private void a(MutableInt mutableInt, Xl xl2, int n2, int n3, aCN aCN2, boolean bl2, boolean bl3) {
            boolean bl4;
            Object object;
            if (db.getInstance().fr().is1_16AndUp() && (xl2.ajE() || xl2.ajG())) {
                db.minecraft.UO().a(xl2, n2, n3, aCN2, bl2);
                return;
            }
            if (db.customFontManager.a(mutableInt, xl2, (float)n2, (float)n3, aCN2, bl2)) {
                return;
            }
            if (db.minecraft.UO().ace() && (object = this.cHb == b.SCOREBOARD ? b.SCOREBOARD_VANILLA : (this.cHb == b.GUI_INGAME ? b.GUI_INGAME_VANILLA : (this.cHb == b.GUI_INGAME_BLUR ? b.GUI_INGAME_VANILLA_BLUR : (this.cHb == b.GUI_INGAME_CHAT_BLUR ? b.GUI_INGAME_CHAT_VANILLA_BLUR : (this.cHb == b.POST_HUD ? b.POST_HUD_VANILLA : null))))) != null) {
                ((a)db.jn.aAu.get(object)).a(mutableInt, xl2, n2, n3, aCN2, bl2, bl3);
                return;
            }
            object = this.aqi.get(mutableInt);
            if (bl3 || mutableInt.intValue() == -1 || object == null) {
                if (mutableInt.intValue() == -1) {
                    mutableInt.setValue(this.currentIndex++);
                }
                this.cGY.add(mutableInt);
                bV bV2 = new bV(xl2, n2, n3, aCN2, bl2, this.cHb == b.GUI_INGAME_VANILLA || this.cHb == b.GUI_INGAME_VANILLA_BLUR || this.cHb == b.GUI_INGAME_CHAT_VANILLA_BLUR || this.cHb == b.POST_HUD_VANILLA);
                bV2.cHa = this.cHa;
                this.aqi.put(mutableInt, bV2);
                this.aql = true;
                return;
            }
            this.cGY.add(mutableInt);
            boolean bl5 = ((bV)object).a(xl2, n2, n3, aCN2, ((bV)object).azN, bl2, this.cHb == b.GUI_INGAME_VANILLA || this.cHb == b.GUI_INGAME_VANILLA_BLUR || this.cHb == b.GUI_INGAME_CHAT_VANILLA_BLUR || this.cHb == b.POST_HUD_VANILLA);
            if (bl5) {
                this.aql = true;
            }
            if (!(bl4 = this.cGZ.remove(mutableInt))) {
                this.aql = true;
            }
        }

        /* synthetic */ a(b b2, bl bl2) {
            this(b2);
        }
    }

    public static enum b {
        F3_MENU(false),
        SCOREBOARD(false),
        SCOREBOARD_VANILLA(true),
        GUI_INGAME_BLUR(false),
        GUI_INGAME_CHAT_BLUR(false),
        GUI_INGAME(false),
        GUI_INGAME_VANILLA_BLUR(true),
        GUI_INGAME_CHAT_VANILLA_BLUR(true),
        GUI_INGAME_VANILLA(true),
        CONTAINER(false),
        SIGN(false),
        POST_HUD(false),
        POST_HUD_VANILLA(true);

        private final boolean vanillaFont;

        private b(boolean bl2) {
            this.vanillaFont = bl2;
        }

        public boolean usesVanillaFont() {
            return this.vanillaFont;
        }
    }
}

