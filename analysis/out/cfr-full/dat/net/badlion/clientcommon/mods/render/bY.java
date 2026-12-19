/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.WJ;
import net.badlion.a.WK;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YN;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zl;
import net.badlion.a.Zs;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.l;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.mods.render.bZ;
import net.badlion.clientcommon.mods.render.ca;
import net.badlion.clientcommon.mods.render.cb;
import net.badlion.clientcommon.mods.render.cc;
import net.badlion.clientcommon.mods.render.cd;
import net.badlion.clientcommon.mods.render.ce;
import net.badlion.clientcommon.mods.render.cf;
import net.badlion.clientcommon.mods.render.cg;
import net.badlion.clientcommon.mods.render.ch;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aP;
import net.badlion.clientcommon.util.aU;
import net.badlion.clientcommon.util.aY;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class bY
extends bF {
    private static final int cdn = 15;
    private static final int cdo = 11;
    private static final int cdp = 20;
    private static final aCN bIq = new aCN(-1);
    private final transient WJ WC = db.jd.dY("pack.png");
    private final transient auh aUF = new auh(this);
    private final transient Map<String, MutableInt> cdq = new HashMap<String, MutableInt>();
    private final transient MutableInt cdr = new MutableInt(-1);
    private final transient MutableInt cds = new MutableInt(-1);
    private final transient MutableInt cdt = new MutableInt(-1);
    private final transient aY<String> cdu;
    @aBP
    private MutableDouble nameTextSize = new MutableDouble(15.0);
    @aBP
    private final MutableBoolean showIcon = new MutableBoolean(true);
    @aBP
    private final MutableBoolean showFileType = new MutableBoolean(false);
    @aBP
    private final MutableBoolean showDescription = new MutableBoolean(false);
    @aBP
    private final MutableBoolean centerTitle = new MutableBoolean(true);
    @aBP
    private b packDisplayOrder = b.TOP_PACK;
    @aBP
    private a titleColorDisplayOption = a.WHITE_TEXT_ONLY;
    @aBP
    private final aCN titleFullReplaceColor = new aCN();
    @aBP
    private a descriptionColorDisplayOption = a.WHITE_TEXT_ONLY;
    @aBP
    private final aCN descriptionFullReplaceColor = new aCN();
    @aBP
    private final MutableBoolean useBadlionFont = new MutableBoolean(false);
    @aBP
    private final MutableBoolean textShadow = new MutableBoolean(true);
    @aBP
    private final MutableBoolean bold = new MutableBoolean(true);
    @aBP
    private final MutableBoolean italic = new MutableBoolean(true);
    @aBP
    private final MutableBoolean underline = new MutableBoolean(true);
    @aBP
    private final MutableBoolean strikethrough = new MutableBoolean(true);
    @aBP
    private final MutableBoolean obfuscated = new MutableBoolean(true);
    @aBP
    private boolean migratedSize = false;

    public bY() {
        super(LC.cW("Pack Display"), LC.cW("Display your currently equipped resource pack"), false, new Yv[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917080-Pack-Display-Mod");
        this.iconDimension = new aU(80, 28);
        this.names.addAll(Arrays.asList("Resource pack display", "Texture pack display"));
        this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0f, 0.34166667f, 350.0f, 80.0f, 1920, 1080));
        this.cdu = new bZ(this);
    }

    @Override
    public void init() {
        boolean bl2;
        boolean bl3 = bl2 = db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (this.migratedSize || bl2) {
            this.defaultBox.setSize(350.0f, this.defaultBox.getHeight());
        }
        super.init();
    }

    @Override
    public Map<String, Map<zu<?>, String>> getSettings(IR iR2, float f2) {
        YO yO2 = new YO(this, f2);
        YQ yQ2 = yO2.a(YJ.GENERAL);
        YQ yQ3 = yO2.a(YJ.COLOR);
        YQ yQ4 = yO2.fg(LC.b("Effects", new Object[0]));
        yQ2.a(new Zh(LC.b("Pack Icon", new Object[0]), this.showIcon), new Zh(LC.b("Pack File Suffix", new Object[0]), LC.b("Whether or not to show the file type {0} at the end of the pack name.", "(.zip)"), this.showFileType), new Zh(LC.b("Pack Description", new Object[0]), this.showDescription, new ca(this)), db.eX() ? null : new Zh(LC.b("Badlion Font", new Object[0]), this.useBadlionFont), new Zh(LC.b("Text Shadow", new Object[0]), this.textShadow), new Ze<b>(LC.b("Pack Order", new Object[0]), this.packDisplayOrder, this.bfM(), new cc(this), new cd(this)), new Ze<a>(LC.b("Title Replacement", new Object[0]), this.titleColorDisplayOption, a.values(), new ce(this), new cf(this)), new Ze<a>(LC.b("Description Replacement", new Object[0]), this.descriptionColorDisplayOption, a.values(), new cg(this), new ch(this)), new Zl(LC.b("Pack Name Font Size", new Object[0]), this.nameTextSize, 10.0f, 20.0f, 1.0f), new Zl(LC.b("Border Width", new Object[0]), new cb(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f));
        yQ3.a(new Zs(LC.b("Title Replacement", new Object[0]), this.titleFullReplaceColor), new Zs(LC.b("Description Replacement", new Object[0]), this.descriptionFullReplaceColor), new Zs(LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoL(), new Zs(LC.b("Border", new Object[0]), this.graphicModeSettings.jh()).aoL());
        if (this.showDescription.isFalse()) {
            yQ4.a(new YN[]{new Zh(LC.b("Move Title Down", new Object[0]), this.centerTitle)});
        }
        yQ4.a(new Zh(LC.b("Bold Effect", new Object[0]), this.bold), new Zh(LC.b("Italic Effect", new Object[0]), this.italic), new Zh(LC.b("Underline Effect", new Object[0]), this.underline), new Zh(LC.b("Strikethrough Effect", new Object[0]), this.strikethrough), new Zh(LC.b("Obfuscated Effect", new Object[0]), this.obfuscated));
        return yO2.r(this);
    }

    @Override
    public void bdq() {
        super.bdq();
        this.box.setSize(250.0f, 57.0f);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof fC) {
            this.getGraphicModeSettings().jg().awq();
            if (this.titleFullReplaceColor.isEnabled()) {
                this.titleFullReplaceColor.awq();
            }
            if (this.descriptionFullReplaceColor.isEnabled()) {
                this.descriptionFullReplaceColor.awq();
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl2) {
        float f2;
        if (!this.isEnabled()) {
            return;
        }
        if (this.packDisplayOrder == b.MIDDLE_PACK && db.minecraft.UZ().acC().size() % 2 == 0) {
            this.packDisplayOrder = b.TOP_PACK;
        }
        WK wK2 = this.bfK();
        int n2 = (this.showIcon.isTrue() ? this.ayf() : 0) + this.f(wK2);
        boolean bl3 = db.getInstance().fD().isOpen();
        if (bl3) {
            n2 = this.ayg();
        }
        this.bn(n2, this.ayf());
        if (this.graphicModeSettings.jg().isEnabled()) {
            this.aUF.c(0.0f, 0.0f, n2, this.ayf(), this.graphicModeSettings.jg());
        }
        db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.showIcon.booleanValue()) {
            if (wK2 != null && !bl3) {
                wK2.aiv();
                this.bfJ();
            } else {
                String string = this.cdu.get();
                if (string != null) {
                    db.jl.lZ(string);
                    this.bfJ();
                }
            }
        }
        String string = this.d(wK2);
        if (bl3) {
            string = "Default";
        }
        float f3 = 0.0f;
        float f4 = f2 = this.graphicModeSettings.jh().isEnabled() ? (float)this.graphicModeSettings.jt() * 0.5f : 0.0f;
        if (this.showIcon.booleanValue()) {
            f3 += (float)this.ayf();
            f3 -= f2;
        } else {
            f3 += f2;
        }
        f3 += 6.0f;
        f2 += 2.0f;
        f3 *= 0.5f;
        f2 *= 0.5f;
        f2 = (float)this.ayf() / 4.0f - f2;
        f2 = (float)((double)f2 + ((double)((float)this.graphicModeSettings.jt() / 1.2f) - 0.5));
        boolean bl4 = this.bfN();
        if (this.showDescription.isFalse() && this.centerTitle.isTrue()) {
            f2 = (float)this.ayf() / 2.0f - (float)(bl4 ? 11 : 8);
        }
        boolean bl5 = this.textShadow.booleanValue();
        aF.glPushMatrix();
        float f5 = this.nameTextSize.floatValue() / 10.0f;
        aF.glTranslatef(f3 * 2.0f, f2, 0.0f);
        aF.glPushMatrix();
        aF.glScalef(f5, f5, 1.0f);
        aF.glTranslatef(0.0f, -(f5 * 10.0f - 10.0f) * 0.5f - (this.showDescription.isTrue() ? 2.0f * f5 : 0.0f), 0.0f);
        String string2 = string;
        if (this.titleColorDisplayOption == a.FULL_PACK_TEXT) {
            this.a(string2, 0.0f, bl4, bl5, true);
        } else {
            aCN aCN2 = this.titleFullReplaceColor.isEnabled() ? this.titleFullReplaceColor : bIq;
            string2 = WY.getTextOnlyWithFormatting(this.kA(string));
            this.a(this.cdr, 0.0f, 0.0f, string2, bl4, bl5, aCN2);
        }
        aF.glPopMatrix();
        int n3 = (int)f2 / 2 + (bl4 ? 8 : 5);
        aF.glScalef(0.65f, 0.65f, 1.0f);
        if (!bl3) {
            if (this.showDescription.isTrue()) {
                int n4 = 0;
                Iterator<String> iterator = this.e(wK2).iterator();
                while (iterator.hasNext()) {
                    String string3;
                    String string4 = string3 = iterator.next();
                    if (this.descriptionColorDisplayOption == a.FULL_PACK_TEXT) {
                        this.a(string4, (float)n3, bl4, bl5, false);
                    } else {
                        aCN aCN3 = this.descriptionFullReplaceColor.isEnabled() ? this.descriptionFullReplaceColor : bIq;
                        string4 = WY.getTextOnlyWithFormatting(this.kA(string3));
                        this.a(n4 == 0 ? this.cds : this.cdt, 0.0f, (float)n3, string4, bl4, bl5, aCN3);
                    }
                    if (++n4 < 2) {
                        n3 += 10;
                        continue;
                    }
                    break;
                }
            }
        } else if (this.showDescription.isTrue()) {
            String string5 = this.bfL();
            this.a(this.cds, 0.0f, (float)n3, string5, bl4, bl5, bIq);
        }
        aF.glPopMatrix();
        this.aDZ();
    }

    private void bfJ() {
        double d2 = this.graphicModeSettings.jh().isEnabled() ? (double)this.graphicModeSettings.jt() : 0.0;
        float f2 = (float)((double)this.ayf() - d2 - d2);
        aP.a(d2, d2, 0.0f, 0.0f, (double)f2, (double)f2, f2, f2);
    }

    private void a(String string, float f2, boolean bl2, boolean bl3, boolean bl4) {
        String string2;
        Object indexOutOfBoundsException;
        ArrayList<Pair<Object, Boolean>> arrayList = new ArrayList<Pair<Object, Boolean>>();
        int n2 = 0;
        boolean bl5 = true;
        char[] cArray = string.toCharArray();
        int n3 = 0;
        for (char pair : cArray) {
            if (pair == '\u00a7') {
                try {
                    indexOutOfBoundsException = WY.fromFormattingCode(string.charAt(n3 + 1));
                    if (indexOutOfBoundsException != null) {
                        if (indexOutOfBoundsException != WY.WHITE && indexOutOfBoundsException != WY.RESET && bl5) {
                            string2 = string.substring(n2, n3);
                            arrayList.add(Pair.of(string2, true));
                            bl5 = false;
                            n2 = n3;
                        }
                        if (!(bl5 || indexOutOfBoundsException != WY.WHITE && indexOutOfBoundsException != WY.RESET)) {
                            string2 = string.substring(n2, n3);
                            arrayList.add(Pair.of(string2, false));
                            bl5 = true;
                            n2 = n3;
                        }
                    }
                }
                catch (ArrayIndexOutOfBoundsException | StringIndexOutOfBoundsException indexOutOfBoundsException2) {
                    // empty catch block
                }
            }
            if (++n3 != string.length()) continue;
            indexOutOfBoundsException = string.substring(n2, n3);
            if (((String)indexOutOfBoundsException).startsWith("\u00a7f") || ((String)indexOutOfBoundsException).startsWith("\u00a7r")) {
                arrayList.add(Pair.of(indexOutOfBoundsException, true));
                continue;
            }
            arrayList.add(Pair.of(indexOutOfBoundsException, false));
        }
        aCN aCN2 = bl4 ? this.titleFullReplaceColor : this.descriptionFullReplaceColor;
        int n4 = 0;
        for (Pair pair : arrayList) {
            indexOutOfBoundsException = (String)pair.getA();
            string2 = (String)indexOutOfBoundsException + "-" + bl4;
            MutableInt mutableInt = this.cdq.get(string2);
            if (mutableInt == null) {
                mutableInt = new MutableInt(-1);
                this.cdq.put(string2, mutableInt);
            }
            if (((Boolean)pair.getB()).booleanValue()) {
                indexOutOfBoundsException = WY.getTextWithoutFormattingCodes((String)indexOutOfBoundsException);
                this.a(mutableInt, (float)n4, f2, (String)indexOutOfBoundsException, bl2, bl3, aCN2);
            } else {
                this.a(mutableInt, (float)n4, f2, (String)indexOutOfBoundsException, bl2, bl3, bIq);
            }
            if (bl2) {
                float f3 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f, (String)indexOutOfBoundsException);
                n4 = (int)((float)n4 + f3);
                continue;
            }
            n4 += db.minecraft.UO().cq((String)indexOutOfBoundsException);
        }
    }

    @Override
    public void reset() {
        this.nameTextSize = new MutableDouble(15.0);
        this.showIcon.setValue(true);
        this.showFileType.setValue(false);
        this.showDescription.setValue(false);
        this.centerTitle.setValue(true);
        this.packDisplayOrder = b.TOP_PACK;
        this.titleColorDisplayOption = a.WHITE_TEXT_ONLY;
        this.titleFullReplaceColor.setColor(-1);
        this.titleFullReplaceColor.d(aCN.a.STATIC);
        this.descriptionColorDisplayOption = a.WHITE_TEXT_ONLY;
        this.descriptionFullReplaceColor.setColor(-1);
        this.descriptionFullReplaceColor.d(aCN.a.STATIC);
        this.nameTextSize.setValue(15.0);
        this.textShadow.setValue(true);
        this.useBadlionFont.setValue(false);
        this.defaultBox.setSize(350.0f, 80.0f);
        this.bold.setValue(true);
        this.italic.setValue(true);
        this.underline.setValue(true);
        this.strikethrough.setValue(true);
        this.obfuscated.setValue(true);
        if (!this.migratedSize) {
            this.migratedSize = true;
        }
        super.reset();
    }

    private WK bfK() {
        List<WK> list = db.minecraft.UZ().acC();
        if (!list.isEmpty()) {
            if (list.size() % 2 != 0 && this.packDisplayOrder == b.MIDDLE_PACK) {
                return list.get(list.size() / 2);
            }
            if (list.size() == 1) {
                return list.get(0);
            }
            if (this.packDisplayOrder == b.TOP_PACK) {
                return list.get(list.size() - 1);
            }
            return list.get(0);
        }
        return null;
    }

    private String bfL() {
        if (db.getInstance().fr().is1_14AndUp()) {
            return LC.b("The default look and feel of Minecraft", new Object[0]);
        }
        return LC.b("The default look of Minecraft", new Object[0]);
    }

    private String d(WK wK2) {
        String string;
        String string2 = string = wK2 != null ? wK2.aix().replaceAll(" +", " ") : LC.b("Default", new Object[0]);
        if (this.showFileType.isFalse() && string.endsWith(".zip") || string.endsWith(".rar")) {
            string = string.substring(0, string.length() - 4);
        }
        return this.kA(string);
    }

    private List<String> e(WK wK2) {
        String[] stringArray;
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : stringArray = wK2 == null ? this.bfL().split("\n") : wK2.aiz().split("\n")) {
            string = this.descriptionFullReplaceColor.isEnabled() && this.descriptionColorDisplayOption == a.FULL_PACK_TEXT ? WY.getTextWithoutFormattingCodes(string) : this.kA(string);
            arrayList.add(string);
        }
        return arrayList;
    }

    private String kA(String string) {
        if (!string.startsWith("\u00a7")) {
            string = "\u00a7f" + string;
        }
        if (this.bold.isFalse() && string.contains("\u00a7l")) {
            string = string.replaceAll("\u00a7l", "");
        }
        if (this.italic.isFalse() && string.contains("\u00a7o")) {
            string = string.replaceAll("\u00a7o", "");
        }
        if (this.underline.isFalse() && string.contains("\u00a7n")) {
            string = string.replaceAll("\u00a7n", "");
        }
        if (this.strikethrough.isFalse() && string.contains("\u00a7m")) {
            string = string.replaceAll("\u00a7m", "");
        }
        if (this.obfuscated.isFalse() && string.contains("\u00a7k")) {
            string = string.replaceAll("\u00a7k", "");
        }
        return string;
    }

    private int f(WK wK2) {
        String string = this.d(wK2);
        int n2 = this.bfN() ? (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, this.nameTextSize.floatValue(), string) + 33 : (int)(this.nameTextSize.doubleValue() / 10.0 * (double)db.minecraft.UO().cq(string)) + 10;
        n2 *= 2;
        if (this.showDescription.isTrue()) {
            List<String> list = this.e(wK2);
            int n3 = 0;
            for (String string2 : list) {
                int n4 = this.bfN() ? (int)((double)((int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0f, string2)) * 1.5) : (int)((double)db.minecraft.UO().cq(string2) * 1.5);
                if (n4 <= n3) continue;
                n3 = n4;
            }
            return Math.max(n2, n3);
        }
        return n2;
    }

    public b[] bfM() {
        if (db.minecraft.UZ().acC().size() % 2 != 0) {
            return b.values();
        }
        return new b[]{b.TOP_PACK, b.BOTTOM_PACK};
    }

    private boolean bfN() {
        if (db.eX()) {
            return this.graphicModeSettings.iG().isTrue();
        }
        return this.useBadlionFont.isTrue();
    }

    static /* synthetic */ WJ a(bY bY2) {
        return bY2.WC;
    }

    static /* synthetic */ b a(bY bY2, b b2) {
        bY2.packDisplayOrder = b2;
        return bY2.packDisplayOrder;
    }

    static /* synthetic */ a a(bY bY2, a a2) {
        bY2.titleColorDisplayOption = a2;
        return bY2.titleColorDisplayOption;
    }

    static /* synthetic */ a b(bY bY2, a a2) {
        bY2.descriptionColorDisplayOption = a2;
        return bY2.descriptionColorDisplayOption;
    }

    public static enum b {
        TOP_PACK(LC.cW("First Pack")),
        MIDDLE_PACK(LC.cW("Middle Pack")),
        BOTTOM_PACK(LC.cW("Last Pack"));

        private final String display;

        private b(String string2) {
            this.display = string2;
        }

        public String getDisplay() {
            return LC.translate(this.display, new Object[0]);
        }
    }

    public static enum a {
        FULL_PACK_TEXT(LC.cW("Full Text")),
        WHITE_TEXT_ONLY(LC.cW("White Text Only"));

        private final String display;

        private a(String string2) {
            this.display = string2;
        }

        public String getDisplay() {
            return LC.translate(this.display, new Object[0]);
        }
    }
}

