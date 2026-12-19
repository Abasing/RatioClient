/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.Ns;
import net.badlion.a.aBV;
import net.badlion.a.aNH;
import net.badlion.a.dI;
import net.badlion.a.db;
import net.badlion.a.kr;
import net.badlion.a.kv;
import net.badlion.clientcommon.emotes.emotes.a;

public class kw
extends kr {
    @aBV
    public static final String CP = LC.b("Emote Wheel", new Object[0]);

    public kw() {
        super(true, aNH.EMOTE);
    }

    @Override
    protected void qA() {
        this.CL.f(() -> db.getInstance().fI().o(kw.class));
    }

    @Override
    protected void qB() {
        this.CM.f(() -> db.getInstance().fI().l(kv.class));
    }

    @Override
    public String aH(String string) {
        dI dI2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        a a2 = dI2.U(string);
        if (a2 == null) {
            return "";
        }
        return a2.kr();
    }

    @Override
    public void am(int n2) {
        dI dI2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
        String string = dI2.U(n2);
        int n3 = db.getInstance().fk().ac(string);
        boolean bl2 = db.getInstance().eY().bsc().i(aNH.EMOTE).stream().anyMatch(aCU2 -> aCU2.bru() == n3 && !aCU2.isLocked());
        if (bl2) {
            db.ji.r(dI2.U(n2));
        }
    }

    @Override
    protected void open() {
        super.open();
        db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Emotes").d("wheelMenu", true).Qr());
    }
}

