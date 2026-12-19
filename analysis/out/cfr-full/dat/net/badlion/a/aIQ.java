/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ky;
import net.badlion.a.Yl;
import net.badlion.a.aiJ;
import net.badlion.a.aiK;
import net.badlion.a.aiO;
import net.badlion.a.aiP;
import net.badlion.a.d;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.gy;
import net.badlion.a.i;
import net.badlion.clientcommon.mods.render.bV;

public abstract class aiQ
extends aiP
implements aiJ {
    private final transient f defaultBox = this.aDX();
    private final transient String name;
    private transient f box;
    private transient boolean biU = false;

    protected abstract f aDX();

    public abstract String aDP();

    public abstract void disable();

    public aiQ(String string) {
        this.name = string;
    }

    public aiQ(String string, aiO aiO2) {
        super(aiO2);
        this.name = string;
    }

    @Override
    public String getBoxId() {
        return this.getName();
    }

    @Override
    public void init() {
        Yl yl2 = db.getInstance().getActiveModProfile();
        f f2 = yl2.getBoxForName(this.getBoxId());
        if (f2 != null) {
            this.box = f2;
        } else {
            this.box = this.defaultBox.clone();
            this.box.setIdentifier(this.getBoxId());
            yl2.addBox(this.box);
        }
        if (this.aEa()) {
            db.getInstance().getModProfileManager().aon().a(this.box);
            this.biU = true;
        }
        super.init();
    }

    @Override
    public void reset() {
        Yl yl2 = db.getInstance().getActiveModProfile();
        if (this.box != null) {
            if (this.box instanceof i && ((i)this.box).getParent().isEditable()) {
                gy.a((i)this.box);
            }
            if (this.biU) {
                db.getInstance().getModProfileManager().aon().b(this.box);
            }
            yl2.removeBox(this.box);
            this.box = this.defaultBox.clone();
            this.box.setIdentifier(this.getBoxId());
            yl2.addBox(this.box);
            if (this.biU) {
                db.getInstance().getModProfileManager().aon().a(this.box);
            }
            this.biU = true;
        }
        super.reset();
    }

    public void aDY() {
        this.fd(true);
    }

    public void fd(boolean bl2) {
        if (this.mz() instanceof d) {
            throw new IllegalStateException("ComputedBox must be given a width and height when rendered!");
        }
        this.c(this.defaultBox.getWidth(), this.defaultBox.getHeight(), bl2);
    }

    public void bn(int n2, int n3) {
        this.c(n2, n3, true);
    }

    public void c(float f2, float f3, boolean bl2) {
        bV.a(f2, f3, bl2, this);
    }

    protected void a(Ky ky2, boolean bl2) {
        bV.a(ky2, bl2, (aiJ)this);
    }

    protected void e(Ky ky2) {
        bV.a(ky2, (aiJ)this);
    }

    public void aDZ() {
        bV.aDZ();
    }

    public void fe(boolean bl2) {
        bV.fe(bl2);
    }

    protected boolean aEa() {
        return this.isEnabled();
    }

    @aiK(aDT=5, aDR=true)
    private void updateBox() {
        if (this.box == null) {
            return;
        }
        boolean bl2 = this.aEa();
        if (bl2 == this.biU) {
            return;
        }
        this.biU = bl2;
        if (bl2) {
            db.getInstance().getModProfileManager().aon().a(this.box);
        } else {
            db.getInstance().getModProfileManager().aon().b(this.box);
        }
    }

    @Override
    public f aDS() {
        return this.defaultBox;
    }

    @Override
    public f mz() {
        return this.box;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public void g(f f2) {
        this.box = f2;
    }

    @Override
    public boolean Lk() {
        return db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue();
    }
}

