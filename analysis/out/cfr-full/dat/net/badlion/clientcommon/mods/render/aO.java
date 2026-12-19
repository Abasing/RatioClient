/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.b;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.g;
import net.badlion.a.h;
import net.badlion.clientcommon.mods.render.aP;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.az;

public abstract class aO<T extends bF>
extends Ys {
    @aBP
    protected az locked = new az(true);
    @aBP
    protected LinkedList<T> childMods = new LinkedList();
    protected transient boolean firstLoaded = false;
    protected transient boolean registeredChildren = false;
    protected transient f box;
    private transient String boxId;

    public aO(String string, String string2, boolean bl2, Yv ... yvArray) {
        this(string, string2, null, bl2, yvArray);
    }

    public aO(String string, String string2, String string3, boolean bl2, Yv ... yvArray) {
        super(string, string2, bl2, yvArray);
        this.boxId = string3;
    }

    public String getBoxId() {
        return this.boxId == null ? this.getName() : this.boxId;
    }

    @Override
    public void init() {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        f f2 = yl2.getBoxForName(this.getBoxId());
        if (f2 != null) {
            this.box = f2;
        } else if (this.isEnabled() && this.isLocked()) {
            this.box = this.createDefaultBox();
            if (this.box != null) {
                this.box.setIdentifier(this.getBoxId());
            }
        }
        if (this.isEnabled() && this.box != null) {
            yl2.registerBox(this.box);
        }
        super.init();
    }

    @Override
    public void setEnabled(boolean bl2) {
        super.setEnabled(bl2);
        if (this.childMods == null || this.childMods.size() == 0) {
            this.reset();
        }
        for (bF bF2 : this.childMods) {
            bF2.setEnabled(bl2);
            bF2.getDisableInF3().ao(this.getDisableInF3());
        }
        if (this.locked.booleanValue()) {
            if (bl2) {
                if (this.box == null) {
                    this.updateBox();
                } else {
                    db.getInstance().getWrapper().getActiveModProfile().registerBox(this.box);
                }
            } else if (this.box != null) {
                db.getInstance().getWrapper().getActiveModProfile().unregisterBox(this.box);
            }
        }
    }

    @Override
    public void reset() {
        this.locked.setValue(true);
        for (bF bF2 : this.childMods) {
            bF2.reset();
        }
        this.updateBox();
        super.reset();
    }

    public LinkedList<T> getDefaultChildren() {
        return new LinkedList();
    }

    public void registerChildren() {
        if (this.registeredChildren) {
            return;
        }
        this.registeredChildren = true;
        if (this.childMods == null || this.childMods.isEmpty()) {
            this.childMods = this.getDefaultChildren();
            this.firstLoaded = true;
        }
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        for (bF bF2 : this.childMods) {
            yl2.registerMod(bF2);
        }
    }

    public void updateBox() {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        if (this.box != null) {
            yl2.unregisterBox(this.box);
            yl2.removeBox(this.box);
        }
        this.box = this.createDefaultBox();
        if (this.box != null) {
            yl2.registerBox(this.box);
        }
    }

    public void lock() {
        aP aP2 = new aP(this);
        this.lock(aP2);
    }

    public void lock(a<T> a2) {
        Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
        if (this.box != null) {
            yl2.unregisterBox(this.box);
            yl2.removeBox(this.box);
        }
        ArrayList<f> arrayList = new ArrayList<f>();
        for (bF bF2 : this.childMods) {
            if (!a2.K(bF2)) continue;
            arrayList.add(bF2.mz());
            yl2.unregisterBox(bF2.mz());
            yl2.removeBox(bF2.mz());
        }
        h h2 = g.e(arrayList);
        if (h2 == null) {
            return;
        }
        h2.setIdentifier(this.getBoxId());
        h2.setEditable(false);
        this.box = h2;
        db.getInstance().getWrapper().getActiveModProfile().registerBox(h2);
        this.updateBoxes(h2.getBoxes());
        this.locked.setValue(true);
    }

    public void unlock() {
        if (this.box != null && this.box instanceof h) {
            h h2 = (h)this.box;
            Yl yl2 = db.getInstance().getWrapper().getActiveModProfile();
            yl2.unregisterBox(h2);
            yl2.removeBox(h2);
            List<b> list = g.a(h2);
            this.updateBoxes(list);
            for (b b2 : list) {
                yl2.registerBox(b2);
            }
            this.box = null;
        }
        this.locked.setValue(false);
    }

    private void updateBoxes(List<? extends f> list) {
        for (f f2 : list) {
            for (bF bF2 : this.childMods) {
                if (bF2.mz() == null && f2.getIdentifier().equalsIgnoreCase(bF2.getName())) {
                    bF2.g(f2);
                    continue;
                }
                if (bF2.mz() == null || !f2.getIdentifier().equalsIgnoreCase(bF2.mz().getIdentifier())) continue;
                bF2.g(f2);
            }
        }
    }

    public void addChild(T t2) {
        ((bF)t2).init();
        ((Ys)t2).getDisableInF3().setValue(this.getDisableInF3().getValue());
        this.childMods.add(t2);
        List<Yq> list = db.getInstance().getWrapper().getActiveModProfile().getAllMods();
        if (!list.contains(t2)) {
            list.add((Yq)t2);
        }
    }

    public void removeChild(T t2) {
        db.getInstance().getWrapper().getActiveModProfile().forceRemove((Yq)t2);
        this.childMods.remove(t2);
    }

    public void clearChildren() {
        this.registeredChildren = false;
        Iterator iterator = this.childMods.iterator();
        Yl yl2 = this.getActiveModProfile();
        while (iterator.hasNext()) {
            bF bF2 = (bF)iterator.next();
            bF2.setEnabled(false);
            yl2.removeBox(bF2.mz());
            yl2.forceRemove(bF2);
            iterator.remove();
        }
    }

    public List<T> getChildMods() {
        return new ArrayList<T>(this.childMods);
    }

    public boolean isLocked() {
        return this.locked.getValue();
    }

    public abstract h createDefaultBox();

    public static interface a<T> {
        public boolean K(T var1);
    }
}

