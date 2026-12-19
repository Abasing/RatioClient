/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import net.badlion.a.ahD;
import net.badlion.a.ahE;
import net.badlion.a.ahG;
import net.badlion.a.ahH;
import net.badlion.a.ahL;
import net.badlion.a.ahN;
import net.badlion.a.ahp;
import net.badlion.a.ahr;
import net.badlion.a.ahx;
import net.badlion.a.ahy;
import net.badlion.a.aim;
import net.badlion.a.sA;

public class ahq
implements ahE {
    private final ahH ML;
    private Map<Long, ahD> bft = new TreeMap<Long, ahD>();
    private List<ahG> abQ = new LinkedList<ahG>();
    private boolean active = true;

    public ahq(ahH ahH2) {
        this.ML = ahH2;
    }

    @Override
    public ahH aAW() {
        return this.ML;
    }

    @Override
    public Collection<ahD> aAX() {
        return Collections.unmodifiableCollection(this.bft.values());
    }

    @Override
    public Collection<ahG> aAY() {
        return Collections.unmodifiableCollection(this.abQ);
    }

    @Override
    public void update() {
        this.update(false);
    }

    @Override
    public void aAZ() {
        this.update(true);
    }

    private void update(boolean bl2) {
        this.aBa();
        ahy ahy2 = null;
        Map<ahN, ahx> map = new HashMap<ahN, ahx>();
        for (ahG ahG2 : this.abQ) {
            if (ahG2.aBd() == ahy2) continue;
            ahy2 = ahG2.aBd();
            if (!bl2 && !ahy2.isDirty()) continue;
            map = ahy2.n(map);
        }
    }

    @Override
    public <T> aim<T> a(ahL<T> ahL2, long l2) {
        ahy ahy2;
        ahG ahG2 = this.C(l2);
        if (ahG2 != null && (ahy2 = ahG2.aBd()) != null && ahy2.aBn().contains(ahL2)) {
            return ahy2.a(ahL2, l2);
        }
        return aim.aCm();
    }

    @Override
    public ahD A(long l2) {
        ahp ahp2 = new ahp(l2);
        this.b(ahp2);
        return ahp2;
    }

    @Override
    public ahD B(long l2) {
        return this.bft.get(l2);
    }

    @Override
    public void b(ahD ahD2) {
        if (this.bft.containsKey(ahD2.getTime())) {
            throw new IllegalStateException("A keyframe at " + ahD2.getTime() + " already exists.");
        }
        this.bft.put(ahD2.getTime(), ahD2);
        if (this.abQ.isEmpty()) {
            if (this.bft.size() >= 2) {
                Iterator<ahD> iterator = this.bft.values().iterator();
                this.abQ.add(new ahr(iterator.next(), iterator.next()));
            }
            return;
        }
        ListIterator<ahG> listIterator = this.abQ.listIterator();
        ahG ahG2 = listIterator.next();
        if (ahD2.getTime() < ahG2.aBb().getTime()) {
            listIterator.previous();
            listIterator.add(new ahr(ahD2, ahG2.aBb(), ahG2.aBd()));
            return;
        }
        while (true) {
            if (ahG2.aBb().getTime() <= ahD2.getTime() && ahG2.aBc().getTime() >= ahD2.getTime()) {
                listIterator.remove();
                listIterator.add(new ahr(ahG2.aBb(), ahD2, ahG2.aBd()));
                listIterator.add(new ahr(ahD2, ahG2.aBc(), ahG2.aBd()));
                ahG2.b(null);
                return;
            }
            if (!listIterator.hasNext()) break;
            ahG2 = listIterator.next();
        }
        listIterator.add(new ahr(ahG2.aBc(), ahD2, ahG2.aBd()));
    }

    @Override
    public void a(ahD ahD2, boolean bl2) {
        if (this.bft.get(ahD2.getTime()) != ahD2) {
            throw new IllegalArgumentException("The keyframe " + ahD2 + " is not part of this timeline.");
        }
        this.bft.remove(ahD2.getTime());
        if (this.abQ.size() < 2) {
            for (ahG ahG2 : this.abQ) {
                ahG2.b(null);
            }
            this.abQ.clear();
            return;
        }
        ListIterator<ahG> listIterator = this.abQ.listIterator();
        while (listIterator.hasNext()) {
            ahG ahG3 = listIterator.next();
            if (ahG3.aBc() == ahD2) {
                listIterator.remove();
                if (listIterator.hasNext()) {
                    ahG ahG4 = listIterator.next();
                    listIterator.remove();
                    listIterator.add(new ahr(ahG3.aBb(), ahG4.aBc(), (bl2 ? ahG3 : ahG4).aBd()));
                    ahG4.b(null);
                }
                ahG3.b(null);
                return;
            }
            if (ahG3.aBb() != ahD2) continue;
            ahG3.b(null);
            listIterator.remove();
            return;
        }
        throw new AssertionError((Object)"No segment for keyframe found!");
    }

    @Override
    public void setActive(boolean bl2) {
        this.active = bl2;
    }

    @Override
    public boolean isActive() {
        return this.active;
    }

    private ahG C(long l2) {
        for (ahG ahG2 : this.abQ) {
            if (ahG2.aBb().getTime() > l2 || ahG2.aBc().getTime() < l2) continue;
            return ahG2;
        }
        return null;
    }

    @Override
    public void aBa() {
        Map.Entry<Long, ahD> entry;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Long, ahD>> iterator = this.bft.entrySet().iterator();
        while (iterator.hasNext()) {
            entry = iterator.next();
            long l2 = entry.getValue().getTime();
            if (!sA.e(l2)) continue;
            arrayList.add(entry.getValue());
            iterator.remove();
        }
        if (arrayList.size() > 0) {
            entry = this.abQ.iterator();
            while (entry.hasNext()) {
                ahG ahG2 = (ahG)entry.next();
                if (!arrayList.contains(ahG2.aBb()) && !arrayList.contains(ahG2.aBc())) continue;
                entry.remove();
            }
        }
    }
}

