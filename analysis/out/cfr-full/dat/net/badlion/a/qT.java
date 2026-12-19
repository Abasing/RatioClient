/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.AC;
import net.badlion.a.AM;
import net.badlion.a.AO;
import net.badlion.a.Ae;
import net.badlion.a.Ay;
import net.badlion.a.Gw;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gP;
import net.badlion.a.qA;
import net.badlion.a.qB;
import net.badlion.a.qu;
import net.badlion.a.qv;
import net.badlion.a.qw;
import net.badlion.a.qx;
import net.badlion.a.qy;
import net.badlion.a.qz;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.ye;
import net.badlion.a.yk;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class qt
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(qt.class);
    private final List<String> Ft = new ArrayList<String>();
    private final Gw<?> Fr;
    private final AC<?> Lv;
    private final AC<?> Lw;
    private final zt Lx;
    private boolean Ly = false;
    private int Lz;

    public qt() {
        this.g(yQ.Aj());
        this.aN(true);
        this.aM(true);
        zu[] zuArray = new zu[3];
        zu[] zuArray2 = new zu[3];
        this.Lv = ((AC)((AC)((AC)new AC("lite-advertisement-popup", gP.uX).f(new qv(this))).aH(2)).bj(true)).h(new qu(this));
        zuArray2[0] = this.Lv;
        this.Fr = ((Gw)new Gw().bT("lite-advertisement-popup-image-slider")).j(new qw(this));
        zuArray2[1] = this.Fr;
        this.Lw = ((AC)((AC)((AC)new AC("lite-advertisement-popup", gP.uY).f(new qy(this))).aH(2)).bj(true)).h(new qx(this));
        zuArray2[2] = this.Lw;
        zuArray[0] = ((zt)new zt().bT("lite-advertisement-popup-image-slider-anchor")).d(zuArray2);
        this.Lx = (zt)new zt().bT("lite-advertisement-popup-image-sub-anchor");
        zuArray[1] = this.Lx;
        zuArray[2] = ((zt)new zt().bT("lite-advertisement-popup-image-button-anchor")).d(new zu[]{new AO("lite-advertisement-popup-exit", LC.b("Exit", new Object[0])).f(new qz(this))});
        Object t2 = ((zt)new zt().bT("lite-advertisement-popup-container")).d(zuArray);
        this.rD();
        this.Lx.l(this.vI());
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        if (this.Ly && this.Lz++ > 0 && this.Lz % 200 == 0) {
            this.Fr.a(Gw.a.FORWARD);
        }
        this.Lv.bj(this.Fr.getIndex() == 0);
        this.Lw.bj(this.Fr.getIndex() == this.Fr.Ff() - 1);
        super.tick();
    }

    @Override
    public boolean aj(int n2) {
        boolean bl2 = super.aj(n2);
        if (!bl2) {
            if (n2 > 0) {
                this.Fr.a(Gw.a.FORWARD);
                this.Ly = false;
                return true;
            }
            if (n2 < 0) {
                this.Fr.a(Gw.a.BACKWARD);
                this.Ly = false;
                return true;
            }
        }
        return bl2;
    }

    @Override
    public boolean p(int n2, int n3, int n4) {
        boolean bl2 = super.p(n2, n3, n4);
        if (!bl2) {
            this.close(true);
        }
        return bl2;
    }

    private void rD() {
        if (yk.imagePanels != null) {
            ArrayList<ye> arrayList = new ArrayList<ye>(yk.imagePanels.mainImagePanels);
            ArrayList<Object> arrayList2 = new ArrayList<Object>();
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                ye ye2 = (ye)iterator.next();
                if (db.getInstance().fu().hs().contains(ye2.yQ())) continue;
                arrayList2.add(ye2);
                iterator.remove();
            }
            arrayList2.addAll(arrayList);
            try {
                for (ye ye3 : arrayList2) {
                    ye3.aB(true);
                    if (ye3.getTextureKey() == null) continue;
                    this.Fr.cx(ye3.getTextureKey().nz());
                    this.Ft.add(ye3.bC("litemainmenu"));
                }
            }
            catch (Exception exception) {
                LOGGER.warn((Object)exception);
            }
        }
    }

    private Collection<zu<?>> vI() {
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        while (n2 < this.Fr.Ff()) {
            String string = this.Fr.bn(n2);
            int n3 = n2++;
            arrayList.add((zu<?>)((AM)((Ay)((AM)new AM("lite-advertisement-popup").bT("lite-advertisement-popup-image-sub-image")).j(new qB(this, n3))).f(new qA(this, n3))).d(new zu[]{new Ae(string).bT("lite-advertisement-popup-image-sub-image-icon")}));
        }
        return arrayList;
    }

    @Override
    public void close(boolean bl2) {
        super.close(bl2);
        yk yk2 = yk.imagePanels;
        if (yk2 == null) {
            return;
        }
        for (ye ye2 : yk2.mainImagePanels) {
            if (ye2.yR()) continue;
            ye2.yN();
        }
    }

    static /* synthetic */ AC a(qt qt2) {
        return qt2.Lv;
    }

    static /* synthetic */ Gw b(qt qt2) {
        return qt2.Fr;
    }

    static /* synthetic */ boolean a(qt qt2, boolean bl2) {
        qt2.Ly = bl2;
        return qt2.Ly;
    }

    static /* synthetic */ List c(qt qt2) {
        return qt2.Ft;
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    static /* synthetic */ AC d(qt qt2) {
        return qt2.Lw;
    }
}

