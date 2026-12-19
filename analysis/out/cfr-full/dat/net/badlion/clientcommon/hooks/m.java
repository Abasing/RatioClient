/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.clientcommon.hooks;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import net.badlion.a.JM;
import net.badlion.a.Jc;
import net.badlion.a.LH;
import net.badlion.a.Lk;
import net.badlion.a.MT;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Uu;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.Xl;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aCZ;
import net.badlion.a.aEH;
import net.badlion.a.aEq;
import net.badlion.a.aKC;
import net.badlion.a.afa;
import net.badlion.a.afn;
import net.badlion.a.ahX;
import net.badlion.a.ais;
import net.badlion.a.asD;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.gI;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F;
import net.badlion.clientcommon.mods.render.I;
import net.badlion.clientcommon.mods.render.aL;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.V;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bK;
import net.badlion.clientcommon.util.cb;
import org.jetbrains.annotations.Nullable;

public class m {
    public static int apc = -1;
    public static boolean apd = false;

    @aBP
    public static boolean GuiIngameRenderGameOverlayPre(float f2) {
        if (db.getInstance().fC().ayv()) {
            if (!db.getInstance().fr().is1_17AndUp()) {
                db.minecraft.Va().adJ();
            }
            return true;
        }
        aF.identity(false);
        if (db.getInstance().fr().is1_21_6AndUp()) {
            aF.glTranslatef(0.0f, 0.0f, -11000.0f);
        }
        return false;
    }

    @aBP
    public static void GuiIngameRenderGameOverlayPost(float f2) {
    }

    @aBP
    public static boolean EntityRendererShouldRenderHand() {
        if (db.getInstance().fC().ayv()) {
            ahX ahX2 = db.getInstance().fC().wr().aBL();
            return ahX2 != null && ahX2.dP();
        }
        return true;
    }

    @aBP
    public static boolean EntityRendererEnableLightMapBindTextureHook() {
        aL aL2 = db.getInstance().getWrapper().getActiveModProfile().getFullbright();
        if (aL2.useFullbright()) {
            db.minecraft.UM().q(aL2.getFullbrightLightmapTexture());
            return false;
        }
        return true;
    }

    @aBP
    public static boolean ItemRendererRenderItem(Vg vg2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isFalse() || vg2 == null || vg2.isEmpty()) {
            return false;
        }
        return aEq.as(vg2);
    }

    @aBP
    public static boolean shouldItemRendererRenderItem(Vg vg2) {
        if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isFalse() || vg2 == null || vg2.isEmpty()) {
            return false;
        }
        return aEq.at(vg2);
    }

    @aBP
    public static boolean shouldRenderMountHealth() {
        return F.shouldRenderMountHealth();
    }

    public static void KX() {
        db.jt.bwb();
        Lk lk2 = db.getInstance().eY().bsh();
        lk2.LN();
        lk2.G(8.0f, 3.0f);
    }

    public static void KY() {
        db.jv.G(8.0f, 3.0f);
    }

    public static BufferedImage g(BufferedImage bufferedImage) {
        int n2 = bufferedImage.getHeight();
        n2 = n2 >= 64 ? (n2 /= 2) : Math.min(32, n2);
        BufferedImage bufferedImage2 = new BufferedImage(n2, n2, 2);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.drawImage(bufferedImage, 0, 0, n2, n2, null);
        graphics.dispose();
        return bufferedImage2;
    }

    public static Uu d(InputStream inputStream) {
        try {
            BufferedImage bufferedImage = m.g(ImageIO.read(inputStream));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ImageIO.write((RenderedImage)bufferedImage, "png", byteArrayOutputStream);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            return db.jd.e(byteArrayInputStream);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }

    public static boolean e(Xl xl2) {
        return m.a(null, xl2, null, true);
    }

    public static boolean a(UUID uUID, Xl xl2) {
        return m.a(uUID, xl2, null, true);
    }

    public static boolean a(Xl xl2, Runnable runnable, boolean bl2) {
        return m.a(null, xl2, runnable, bl2, false, true);
    }

    public static boolean a(UUID uUID, Xl xl2, Runnable runnable, boolean bl2) {
        return m.a(uUID, xl2, runnable, bl2, false, true);
    }

    public static boolean a(UUID uUID, Xl xl2, Runnable runnable, boolean bl2, boolean bl3, boolean bl4) {
        return m.a(uUID, uUID != null, xl2, runnable, bl2, bl3, bl4, 0xF000F0);
    }

    public static boolean a(UUID uUID, boolean bl2, Xl xl2, Runnable runnable, boolean bl3, boolean bl4, boolean bl5, int n2) {
        afa afa2 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (!afa2.isBadlionFont() && !bl4) {
            return false;
        }
        xl2 = afn.nickManager.apply(xl2);
        float f2 = 10.0f;
        float f3 = 8.0f * f2;
        boolean bl6 = false;
        if (uUID != null && bl2) {
            UP uP2 = db.minecraft.kA().q(uUID);
            bl6 = uP2 != null && afn.nickManager.apply(uP2.YU().ajp()).equals(xl2.ajp());
        }
        boolean bl7 = bl6 && afa2.awJ().isEnabled();
        boolean bl8 = afa2.awH();
        float f4 = bl5 ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f3, xl2) / f2 : (float)db.minecraft.UO().g(xl2);
        int n3 = 0;
        if (uUID != null && bl2) {
            n3 = aEH.a(uUID, true, bl6);
        }
        float f5 = (f4 += (float)n3) + 2.0f;
        float f6 = f4 / 2.0f;
        float f7 = f5 / 2.0f;
        float f8 = (f5 - (float)((int)f5)) / 2.0f;
        db.iW.aes();
        if (runnable != null) {
            runnable.run();
        }
        db.iW.s(f8 - f7 - 1.0f, -1.0f, 0.0f);
        db.iW.adW();
        db.iW.dM(false);
        if (bl3) {
            db.iW.adX();
        }
        db.iW.adZ();
        db.iW.n(770, 771, 1, 0);
        db.iW.i(516, 0.0f);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        aCN aCN2 = afa2.Ic();
        if (afa2.awQ()) {
            gI.b(0.0f, 0.0f, f5, 9.0f, 1.0f, aCN2);
        } else if (db.getInstance().fr().is1_16AndUp()) {
            m.f(0, 0, (int)f5, 9, aCN2.brc(), n2);
        } else {
            db.iY.a(0, 0, (int)f5, 9, aCN2);
        }
        db.iW.aes();
        float f9 = f7 - f6;
        db.iW.s(f9 - f8, 0.0f, 0.0f);
        db.iW.r(1.0f / f2, 1.0f / f2, 1.0f);
        int n4 = apc;
        Color color = new Color(255, 255, 255, 32);
        if (bl7) {
            U u2 = afa2.awJ().Ay();
            n4 = afa2.awJ().brc();
            color = new Color(u2.getRed(), u2.getGreen(), u2.getBlue(), 36);
        }
        if (bl5) {
            db.customFontManager.rendering3D = true;
            if (!bl7 || db.getInstance().fr().is1_16AndUp() || !m.a(xl2.ajq(), (float)n3 * 8.7f, 0, bl8, n4, -1, !bl3, true)) {
                boolean bl9;
                boolean bl10 = bl9 = !db.getInstance().fr().is1_16AndUp();
                if (bl9) {
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)n3 * 8.7f, -f2, f3, xl2, color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha(), bl8);
                } else {
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)n3 * 8.7f, -f2, f3, xl2, color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha(), bl8, n2);
                }
                db.iW.adY();
                db.iW.dM(true);
                if (bl3) {
                    if (bl9) {
                        db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)n3 * 8.7f, -f2, f3, xl2, new aCN(n4), bl8);
                    } else {
                        db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)n3 * 8.7f, -f2, f3, xl2, new aCN(n4), bl8, n2);
                    }
                }
            }
            db.customFontManager.rendering3D = false;
        } else {
            db.iW.s(f2 / 2.0f, f2 / 2.0f, 0.0f);
            db.iW.r(f2, f2, 1.0f);
            if (db.getInstance().fr().is1_16AndUp()) {
                db.minecraft.UO().a(xl2, 0.0f, 0.0f, apc, afa2.awH(), n2);
            } else {
                db.minecraft.UO().a(xl2, 0, 0, V.ARGB.replaceAlpha(apc, 32), afa2.awH());
                db.iW.adY();
                db.iW.dM(true);
                db.minecraft.UO().a(xl2, 0, 0, apc, afa2.awH());
            }
        }
        db.iW.aet();
        if (LH.g(uUID)) {
            db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            db.iW.s(0.0f, 0.0f, 0.02f);
            if (bl3) {
                db.iW.adX();
            }
            db.iW.adZ();
            LH.bC(0.125f);
            LH.a(uUID, 0, (int)f5, 0, 9);
            LH.Mo();
            db.iW.adY();
            if (bl3) {
                LH.a(uUID, 0, (int)f5, 0, 9);
            }
            db.iW.aem();
        }
        db.iW.i(516, 0.1f);
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        db.iW.adV();
        db.iW.aet();
        return true;
    }

    public static String[] cH(String string) {
        String string2 = afa.getSelfName();
        String[] stringArray = string.split(Pattern.quote(string2));
        if (stringArray.length == 0 || stringArray.length == 1 && !string.contains(string2)) {
            return null;
        }
        String string3 = stringArray[0];
        String string4 = WY.getLastColors(string3);
        String string5 = stringArray.length == 1 ? null : stringArray[1] + string4;
        String string6 = WY.getTextOnlyWithFormatting(string4) + string2;
        return new String[]{string3, string6, string5};
    }

    public static boolean a(String string, float f2, int n2, boolean bl2, int n3, int n4, boolean bl3, boolean bl4) {
        String[] stringArray = m.cH(string);
        if (stringArray == null) {
            return false;
        }
        String string2 = stringArray[0];
        String string3 = stringArray[1];
        String string4 = stringArray[2];
        int n5 = 0;
        if (bl3) {
            db.iW.adY();
            db.iW.dM(true);
        } else {
            db.iW.adX();
            db.iW.dM(false);
        }
        if (bl4) {
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2, (float)n2, 80.0f, string2, new aCN(n4 & 0xFFFFFF | 0x20000000), bl2);
        } else {
            db.minecraft.UO().c(string2, f2, n2, n4 & 0xFFFFFF | 0x20000000, bl2);
        }
        if (!bl3) {
            db.iW.adY();
            db.iW.dM(true);
            if (bl4) {
                db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2, (float)n2, 80.0f, string2, new aCN(n4), bl2);
            } else {
                db.minecraft.UO().c(string2, f2, n2, n4, bl2);
            }
        }
        n5 = (int)((float)n5 + (bl4 ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 80.0f, string2) : (float)db.minecraft.UO().cq(string2)));
        if (!bl3) {
            db.iW.adX();
            db.iW.dM(false);
        }
        if (bl4) {
            db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2 + (float)n5, (float)n2, 80.0f, string3, new aCN(n3 & 0xFFFFFF | 0x20000000), bl2);
        } else {
            db.minecraft.UO().c(string3, f2 + (float)n5, n2, n3 & 0xFFFFFF | 0x20000000, bl2);
        }
        if (!bl3) {
            db.iW.adY();
            db.iW.dM(true);
            if (bl4) {
                db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2 + (float)n5, (float)n2, 80.0f, string3, new aCN(n3), bl2);
            } else {
                db.minecraft.UO().c(string3, f2 + (float)n5, n2, n3, bl2);
            }
        }
        if (string4 != null) {
            n5 = (int)((float)n5 + (bl4 ? db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 80.0f, string3) : (float)db.minecraft.UO().cq(string3)));
            if (!bl3) {
                db.iW.adX();
                db.iW.dM(false);
            }
            if (bl4) {
                db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2 + (float)n5, (float)n2, 80.0f, string4, new aCN(n4 & 0xFFFFFF | 0x20000000), bl2);
            } else {
                db.minecraft.UO().c(string4, f2 + (float)n5, n2, n4 & 0xFFFFFF | 0x20000000, bl2);
            }
            if (!bl3) {
                db.iW.adY();
                db.iW.dM(true);
                if (bl4) {
                    db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, f2 + (float)n5, (float)n2, 80.0f, string4, new aCN(n4), bl2);
                } else {
                    db.minecraft.UO().c(string4, f2 + (float)n5, n2, n4, bl2);
                }
            }
        }
        return true;
    }

    public static boolean a(String string, float f2, int n2, boolean bl2, int n3, int n4, boolean bl3) {
        return m.a(string, f2, n2, bl2, n3, n4, bl3, false);
    }

    public static boolean KZ() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (!ais2.isEnabled() || !asw.isOnSkyblock()) {
            return false;
        }
        if (ais2.voidgloomBeaconRedScreen.isTrue() && ais.bhF.aGM()) {
            return true;
        }
        if (ais2.firePillarRedScreen.isTrue() && ais.bhF.aGO()) {
            return true;
        }
        return ais2.firePitRedScreen.isTrue() && ais.bhF.aGP();
    }

    public static boolean La() {
        return db.getInstance().fC().ayv() && !db.getInstance().fC().wr().aBL().dK();
    }

    public static void a(UI uI2) {
        bK bK2 = uI2.XI();
        if (bK2 != null) {
            uI2.a((bK)null);
            bK2.delete();
        }
    }

    public static void b(UI uI2) {
        aCZ aCZ2;
        if (uI2 instanceof UP && (aCZ2 = ((UP)uI2).Zr()) != null) {
            aCZ2.free();
        }
    }

    private static void f(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8;
        if (n2 < n4) {
            n8 = n2;
            n2 = n4;
            n4 = n8;
        }
        if (n3 < n5) {
            n8 = n3;
            n3 = n5;
            n5 = n8;
        }
        float f2 = (float)(n6 >> 24 & 0xFF) / 255.0f;
        float f3 = (float)(n6 >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n6 >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n6 & 0xFF) / 255.0f;
        Wf wf2 = db.ja;
        wf2.a(7, Wf.a.POSITION_COLOR_LIGHTMAP);
        wf2.A(n2, n5, 0.0).B(f3, f4, f5, f2).dk(n7).endVertex();
        wf2.A(n4, n5, 0.0).B(f3, f4, f5, f2).dk(n7).endVertex();
        wf2.A(n4, n3, 0.0).B(f3, f4, f5, f2).dk(n7).endVertex();
        wf2.A(n2, n3, 0.0).B(f3, f4, f5, f2).dk(n7).endVertex();
        wf2.RH();
    }

    public static String[] a(String[] stringArray, String string) {
        stringArray = I.a(stringArray, string);
        stringArray = afn.nickManager.a(stringArray, string);
        stringArray = asD.a(stringArray, string);
        return stringArray;
    }

    public static void a(Collection<String> collection, @Nullable String string) {
        collection.addAll(Arrays.asList(asD.a(collection.toArray(new String[0]), string)));
    }

    public static boolean Lb() {
        if (!aKC.bEy()) {
            return true;
        }
        return db.getInstance().fK().q("ofStars", true);
    }

    public static void a(Jc jc2, int n2, int n3, int n4, int n5) {
        aF.matrixMode(5889);
        aF.glPushMatrix();
        aF.identity();
        aF.glOrtho(0.0f, cb.bCU(), cb.bCW(), 0.0f, 1000.0f, 3500.0f);
        JM.ano.a(jc2.If());
        JM.ano.bf(jc2.Ig());
        JM.ano.bg(4.0f);
        JM.ano.r(n2, n3, n4, n5);
        aF.glPopMatrix();
        aF.matrixMode(5888);
    }
}

