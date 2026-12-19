/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.agD;
import net.badlion.a.ahD;
import net.badlion.a.ahG;
import net.badlion.a.ahL;
import net.badlion.a.ahN;
import net.badlion.a.ahu;
import net.badlion.a.ahx;
import net.badlion.a.ahy;

public abstract class aht
implements ahy {
    private List<ahG> abQ = new LinkedList<ahG>();
    private boolean auz;
    private final Set<ahL> bfA = new HashSet<ahL>();

    @Override
    public Collection<ahL> aBn() {
        return Collections.unmodifiableCollection(this.bfA);
    }

    @Override
    public void f(ahL ahL2) {
        if (this.bfA.add(ahL2)) {
            this.auz = true;
        }
    }

    @Override
    public void g(ahL ahL2) {
        if (this.bfA.remove(ahL2)) {
            this.auz = true;
        }
    }

    @Override
    public void c(ahG ahG2) {
        this.abQ.add(ahG2);
        this.auz = true;
    }

    @Override
    public void d(ahG ahG2) {
        this.abQ.remove(ahG2);
        this.auz = true;
    }

    @Override
    public List<ahG> Df() {
        return Collections.unmodifiableList(this.abQ);
    }

    @Override
    public Map<ahN, ahx> n(Map<ahN, ahx> map) {
        if (this.abQ.isEmpty()) {
            throw new IllegalStateException("No segments have been added yet.");
        }
        Collections.sort(this.abQ, new ahu(this));
        Iterator<ahG> iterator = this.abQ.iterator();
        ahG ahG2 = iterator.next();
        while (iterator.hasNext()) {
            if (ahG2.aBc() == (ahG2 = iterator.next()).aBb()) continue;
            throw new IllegalStateException("Segments are not continuous.");
        }
        return this.o(map);
    }

    protected abstract Map<ahN, ahx> o(Map<ahN, ahx> var1);

    @Override
    public boolean isDirty() {
        return this.auz;
    }

    protected boolean c(ahy ahy2) {
        if (ahy2.aBn().size() != this.aBn().size()) {
            return false;
        }
        for (ahL ahL2 : this.aBn()) {
            if (ahy2.aBn().contains(ahL2)) continue;
            return false;
        }
        return true;
    }

    protected boolean b(ahD ahD2, ahD ahD3) {
        int n2;
        if (ahD2 == null || ahD3 == null) {
            return false;
        }
        int n3 = ahD2.d(agD.bdZ).orElse(0);
        return n3 != (n2 = ahD3.d(agD.bdZ).orElse(0).intValue());
    }
}

