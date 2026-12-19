/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.agC;
import net.badlion.a.agw;
import net.badlion.a.ahD;
import net.badlion.a.ahU;
import net.badlion.a.aia;
import net.badlion.a.db;
import net.badlion.a.qC;
import net.badlion.a.tX;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public abstract class uv<T extends aia>
extends tX {
    private Collection<ahD> Pm = new ArrayList<ahD>();

    public uv(String string) {
        super(string, LC.b("Cancel", new Object[0]), LC.b("Finish", new Object[0]), true);
    }

    protected void update() {
        this.update(false);
    }

    protected void update(boolean bl2) {
        this.cleanUp();
        T t2 = this.wP();
        if (t2 != null) {
            agC agC2 = db.getInstance().fC().ayj().azl();
            ((aia)t2).init();
            this.Pm = ((aia)t2).c(agC2);
        } else if (bl2) {
            db.getInstance().fI().f(new qC(LC.b("Failed to build preset! Please verify the values you entered.", new Object[0])));
        }
    }

    private void cleanUp() {
        agC agC2 = db.getInstance().fC().ayj().azl();
        for (ahD ahD2 : this.Pm) {
            agC2.b(agC2.aAo(), ahD2);
        }
    }

    @Override
    public void wK() {
        this.cleanUp();
        super.wK();
    }

    @Override
    public void wL() {
        this.update(true);
        super.wL();
    }

    @Override
    public void open() {
        super.open();
        this.update();
    }

    @Override
    public void close(boolean bl2) {
        if (this.wM()) {
            super.close(bl2);
        }
    }

    protected abstract T wP();

    protected agw wt() {
        float f2;
        float f3;
        Vector3dc vector3dc;
        UP uP2 = db.minecraft.UP();
        if (uP2 != null) {
            vector3dc = uP2.bU(1.0f);
            f3 = uP2.WG();
            f2 = uP2.WH();
        } else {
            vector3dc = new Vector3d(0.0, 0.0, 0.0);
            f3 = 0.0f;
            f2 = 0.0f;
        }
        return new agw(vector3dc.x(), vector3dc.y(), vector3dc.z(), f3, f2, ahU.aBC());
    }
}

