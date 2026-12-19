/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.Aa;
import net.badlion.a.Ab;
import net.badlion.a.Gs;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.gN;
import net.badlion.a.qi;
import net.badlion.a.qj;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import net.badlion.a.ye;
import net.badlion.a.yk;
import net.badlion.a.zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class qh
extends yM {
    private static final Logger LOGGER = LogManager.getLogger(qh.class);
    private final Gs Lh;
    private final List<String> Li = new ArrayList<String>();
    private boolean loaded = false;
    private boolean Lj = false;
    private int Lk;
    private int step;

    public qh() {
        this.g(yQ.Aj());
        this.aM(true);
        this.aN(true);
        zu[] zuArray = new zu[2];
        zuArray[0] = new Aa(LC.b("Latest News", new Object[0]), new zu[0]).BU();
        this.Lh = ((Gs)new Gs(80.0f).bT("advertisement-popup-image-carousel")).F(new qi(this));
        zuArray[1] = this.Lh;
        Ab ab2 = (Ab)((Ab)new Ab().bT("advertisement-popup-container")).d(zuArray);
        this.p(ab2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }

    @Override
    public void tick() {
        String string;
        super.tick();
        int n2 = 140;
        if (this.Lh.Fe().size() > this.step && db.jl.md(string = this.Lh.Fe().get(this.step))) {
            String string2 = this.Li.get(this.step);
            db.getInstance().fu().hs().add(string2);
            ++this.Lk;
        }
        if (this.Lk >= n2) {
            this.vH();
            this.Lk = 0;
        }
        this.vG();
    }

    private void vG() {
        if (yk.imagePanels != null && !this.loaded) {
            ArrayList<ye> arrayList = new ArrayList<ye>(yk.imagePanels.mainImagePanels);
            ArrayList<Object> arrayList2 = new ArrayList<Object>();
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                ye ye2 = (ye)iterator.next();
                if (ye2.yR() || db.getInstance().fu().hs().contains(ye2.yQ())) continue;
                arrayList2.add(ye2);
                iterator.remove();
            }
            arrayList2.addAll(arrayList);
            for (ye ye3 : arrayList2) {
                gN gN2 = ye3.getTextureKey();
                if (gN2 == null) continue;
                this.Lh.a(gN2.nz(), (Runnable)new qj(this, ye3));
                this.Li.add(ye3.yQ());
            }
            this.loaded = true;
        }
    }

    private void vH() {
        if (this.Lj) {
            return;
        }
        ++this.step;
        if (this.step > this.Lh.Fe().size() - 1) {
            this.step = 0;
        }
        this.Lh.aI(this.step);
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
            db.jl.mg(ye2.getTextureKey().nz());
        }
    }

    static /* synthetic */ boolean a(qh qh2, boolean bl2) {
        qh2.Lj = bl2;
        return qh2.Lj;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }
}

