/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.VH;
import net.badlion.a.WY;
import net.badlion.a.apg;
import net.badlion.a.aph;
import net.badlion.a.apk;
import net.badlion.a.db;

public class apf {
    private final List<apg> dH = new LinkedList<apg>();

    public int size() {
        return this.dH.size();
    }

    public void a(apg apg2) {
        this.dH.add(apg2);
    }

    public List<apg> aSy() {
        return this.dH;
    }

    public int getMaxWidth() {
        int n2 = 0;
        boolean bl2 = false;
        for (apg apg2 : this.dH) {
            VH vH2;
            aph.a a2;
            if (!bl2 && apg2.aSA() == apk.PLAYER && db.getInstance().eY().bse() && (a2 = aph.iB(WY.getTextWithoutFormattingCodes(apg2.getText()))) != null && a2.getPlayerName() != null && (vH2 = db.minecraft.UY().eb(a2.getPlayerName())) != null && db.getInstance().eY().I(vH2.getId())) {
                bl2 = true;
            }
            n2 = Math.max(n2, apg2.getWidth());
        }
        if (bl2) {
            n2 += 10;
        }
        return n2;
    }
}

