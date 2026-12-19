/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.MT;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.auc;
import net.badlion.a.aud;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.aF;

public class aue {
    public static final int cgM = 120;
    @aBP
    private List<aud> boxLines = null;
    @aBP
    private int widthOffset = 0;
    @aBP
    private int currentWidth = -1;
    @aBP
    private int currentHeight = -1;
    @aBP
    private boolean lastState = false;
    private transient ArrayList<aud> cgN = new ArrayList();
    private transient int cgO = 2;
    private transient int cgP = 8;
    private transient int cgQ = 8;
    private transient int[][] cgR = null;
    private transient aue cgS = null;
    private transient int cgT = 0;
    private transient boolean cgU = false;
    private transient bF cgV;

    public aud bhM() {
        aud aud2 = new aud();
        this.cgN.add(aud2);
        return aud2;
    }

    public aud bhN() {
        aud aud2 = new aud();
        this.boxLines.add(aud2);
        return aud2;
    }

    public aud bhO() {
        return this.boxLines.get(this.bhP());
    }

    public int bhP() {
        return this.boxLines.size() - 1;
    }

    public void bhQ() {
        if (this.cgU && this.bia()) {
            List<aud> list = this.bhV();
            this.aD(list);
            for (aud aud2 : list) {
                for (auc auc2 : aud2.getBoxes()) {
                    aCN aCN2 = auc2.getModColor();
                    if (aCN2 == null) continue;
                    aCN2.awq();
                }
            }
        }
    }

    public void aD(List<aud> list) {
        int n2 = this.cgO + this.cgT;
        if (this.cgT > 0) {
            n2 += this.cgO;
        }
        int n3 = 0;
        if (this.cgR == null || list.size() != this.cgR.length) {
            this.cgR = new int[list.size()][];
        }
        for (int i2 = 0; i2 < list.size(); ++i2) {
            aud aud2 = list.get(i2);
            int n4 = 0;
            n2 += this.cgQ + this.cgO;
            this.cgR[i2] = new int[aud2.getBoxes().size()];
            for (int i3 = 0; i3 < aud2.getBoxes().size(); ++i3) {
                auc auc2 = aud2.getBoxes().get(i3);
                String string = auc2.bhK();
                int n5 = -1;
                if (!this.cgV.getGraphicModeSettings().iG().getValue().booleanValue()) {
                    String string2 = string.replace('\u2758', '!');
                    this.cgR[i2][i3] = db.minecraft.UO().cq(string2);
                    if (auc2.bhI() && auc2.bhJ().getLongestProbableString() != null) {
                        string2 = auc2.bhJ().getLongestProbableString().replace('\u2758', '!');
                        n5 = db.minecraft.UO().cq(string2);
                    }
                } else {
                    float f2 = 2.0f * (float)this.cgV.getScaleY();
                    this.cgR[i2][i3] = (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 10.0f * f2, string) / f2);
                    if (auc2.bhI() && auc2.bhJ().getLongestProbableString() != null) {
                        n5 = (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 10.0f * f2, auc2.bhJ().getLongestProbableString()) / f2);
                    }
                }
                if (n5 != -1) {
                    n4 += n5;
                    continue;
                }
                n4 += this.cgR[i2][i3];
            }
            if (n4 > 0) {
                n4 += this.cgP * 2;
            }
            if (n4 <= n3) continue;
            n3 = n4;
        }
        if (list.size() == 0 || n3 == 0) {
            n3 = this.cgP * 2;
            n2 = this.cgQ + this.cgO * 2;
        }
        if (n3 < 1) {
            n3 = 1;
        }
        if (n2 < 1) {
            n2 = 1;
        }
        n3 *= 2;
        if (this.currentWidth != (n3 += this.widthOffset) || this.currentHeight != (n2 *= 2)) {
            this.currentWidth = n3;
            this.currentHeight = n2;
        }
    }

    public void init() {
        if (this.bia()) {
            f f2 = this.cgV.aDS();
            if (this.currentWidth == -1) {
                this.currentWidth = (int)f2.getWidth();
            }
            if (this.currentHeight == -1) {
                this.currentHeight = (int)f2.getHeight();
            }
        }
        if (this.cgN != null) {
            this.cgN.clear();
        }
    }

    public void bhR() {
        this.lastState = this.boxLines != null ? aue.yY() : false;
        if (!this.cgU && this.bia()) {
            this.cgU = true;
            this.lastState = true;
            this.aD(this.bhV());
        } else if (this.cgU && !this.bia()) {
            this.cgU = false;
            this.lastState = false;
        }
    }

    public void a(auh auh2, boolean bl2, int n2, int n3) {
        List<aud> list = this.bhV();
        this.bhR();
        if (this.cgR == null || this.isEditing()) {
            this.aD(list);
        }
        auh2.c(0.0f, 0.0f, this.currentWidth, this.currentHeight, this.cgV.getGraphicModeSettings().jg());
        int n4 = this.cgO + this.cgT;
        if (this.cgT > 0) {
            n4 += this.cgO;
        }
        aF.glPushMatrix();
        aF.glScaled(2.0, 2.0, 1.0);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            aud aud2 = list.get(i2);
            int n5 = this.cgP;
            for (int i3 = 0; i3 < aud2.getBoxes().size(); ++i3) {
                auc auc2 = aud2.getBoxes().get(i3);
                String string = auc2.bhK();
                aCN aCN2 = auc2.getModColor();
                if (aCN2 == null) {
                    aCN aCN3 = new aCN(-1);
                    auc2.G(aCN3);
                    aCN2 = aCN3;
                }
                boolean bl3 = this.cgV.getGraphicModeSettings().jp().getValue();
                boolean bl4 = this.cgV.getGraphicModeSettings().iG().getValue();
                if (string != null) {
                    if (!bl4) {
                        if (!bl2 && db.jn.Mm()) {
                            db.jn.a(auc2.getRenderStringId(), string, n5 + n2, n4 + n3, aCN2, bl3);
                        } else {
                            db.minecraft.UO().a(string, n5 + n2, n4 + n3, aCN2, bl3, false);
                        }
                    } else {
                        float f2 = 2.0f * (float)this.cgV.getScaleY();
                        aF.glPushMatrix();
                        aF.glScalef(1.0f / f2, 1.0f / f2, 1.0f);
                        db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (float)(n5 + n2) * f2, (float)(n4 - 2 + n3) * f2, 10.0f * f2, string, aCN2, bl3);
                        aF.glPopMatrix();
                    }
                }
                if (i2 >= this.cgR.length || i3 >= this.cgR[i2].length) continue;
                n5 += this.cgR[i2][i3];
            }
            n4 += this.cgQ + this.cgO;
        }
        aF.glPopMatrix();
    }

    public void a(auh auh2, boolean bl2) {
        this.a(auh2, bl2, 0, 0);
    }

    public int bhS() {
        return this.currentHeight;
    }

    public int bhT() {
        return this.currentWidth;
    }

    public void a(aue aue2) {
        this.cgS = aue2 != null ? new aue().b(aue2) : null;
    }

    public aue b(aue aue2) {
        this.currentWidth = aue2.currentWidth;
        this.currentHeight = aue2.currentHeight;
        this.cgN = aue2.cgN;
        this.widthOffset = aue2.widthOffset;
        if (aue2.boxLines != null) {
            ArrayList<aud> arrayList = new ArrayList<aud>();
            for (aud aud2 : aue2.boxLines) {
                aud aud3 = new aud();
                for (auc auc2 : aud2.getBoxes()) {
                    auc auc3 = auc2.bhH() ? new auc(auc2.getText()) : new auc(auc2.bhJ());
                    if (auc2.getModColor() != null) {
                        aCN aCN2 = new aCN(-1);
                        aCN2.K(auc2.getModColor());
                        auc3.G(aCN2);
                    }
                    aud3.getBoxes().add(auc3);
                }
                arrayList.add(aud3);
            }
            this.boxLines = arrayList;
        } else {
            this.boxLines = null;
        }
        return this;
    }

    public void bhU() {
        this.widthOffset = 0;
        ArrayList<aud> arrayList = new ArrayList<aud>();
        for (aud aud2 : this.cgN) {
            aud aud3 = new aud();
            for (auc auc2 : aud2.getBoxes()) {
                auc auc3 = auc2.bhH() ? new auc(auc2.getText()) : new auc(auc2.bhJ());
                if (auc2.getModColor() != null) {
                    aCN aCN2 = new aCN(-1);
                    aCN2.K(auc2.getModColor());
                    auc3.G(aCN2);
                }
                aud3.getBoxes().add(auc3);
            }
            arrayList.add(aud3);
        }
        this.boxLines = arrayList;
    }

    public List<aud> bhV() {
        List<aud> list = this.boxLines;
        if (list == null || !aue.yY()) {
            list = this.cgN;
        }
        return list;
    }

    public int gA(boolean bl2) {
        int n2 = 0;
        int n3 = 0;
        for (aud aud2 : this.bhV()) {
            if (n3++ != 0) {
                ++n2;
            }
            for (auc auc2 : aud2.getBoxes()) {
                if (bl2 && auc2.bhI()) {
                    if (auc2.bhJ().getLongestProbableString() == null) {
                        n2 += auc2.bhK().length();
                        continue;
                    }
                    n2 += auc2.bhJ().getLongestProbableString().length();
                    continue;
                }
                n2 += auc2.bhK().length();
            }
        }
        return n2;
    }

    public boolean bhW() {
        return this.gA(true) >= 120;
    }

    public aue bhX() {
        return this.cgS;
    }

    public int hashCode() {
        List<aud> list = this.bhV();
        return Objects.hash(this.widthOffset, list, list.size());
    }

    public boolean bhY() {
        return this.hashCode() == Objects.hash(0, this.cgN, this.cgN.size());
    }

    public void bhZ() {
        if (this.boxLines == null) {
            this.bhU();
        }
    }

    public boolean bia() {
        if (this.isEditing()) {
            return true;
        }
        if (this.boxLines != null) {
            if (aue.yY() && !this.lastState) {
                return false;
            }
            if (!aue.yY() && this.lastState) {
                return true;
            }
        }
        return !this.bhY() && aue.yY();
    }

    public boolean bib() {
        if (this.boxLines == null) {
            return false;
        }
        return !this.bhY();
    }

    public void aE(List<aud> list) {
        this.boxLines = list;
    }

    public ArrayList<aud> bic() {
        return this.cgN;
    }

    public List<aud> bid() {
        return this.boxLines;
    }

    public static boolean yY() {
        return db.getInstance().getWrapper().getPermissions().contains("insider");
    }

    public boolean bie() {
        return this.cgU;
    }

    public void hf(int n2) {
        this.cgT = n2;
    }

    public int bif() {
        return this.widthOffset;
    }

    public void hg(int n2) {
        this.widthOffset = n2;
    }

    public boolean isEditing() {
        return this.cgS != null;
    }

    public boolean big() {
        return this.cgS.bid() != null;
    }

    public void b(bF bF2) {
        this.cgV = bF2;
        this.init();
    }

    public int[][] bih() {
        return this.cgR;
    }

    public int bii() {
        return this.cgP;
    }
}

