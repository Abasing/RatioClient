/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.agT;
import net.badlion.a.ahC;
import net.badlion.a.ahE;
import net.badlion.a.ahH;
import net.badlion.a.ahL;
import net.badlion.a.ahg;
import net.badlion.a.ahq;
import net.badlion.a.aim;
import net.badlion.clientcommon.util.Pair;

public class ahs
implements ahH {
    private final List<ahE> paths = new ArrayList<ahE>();
    private Map<String, ahL> properties = new HashMap<String, ahL>();
    private Deque<ahg> bfw = new ArrayDeque<ahg>();
    private Deque<ahg> bfx = new ArrayDeque<ahg>();
    private List<ahC> bfy = new ArrayList<ahC>();
    private Set<Long> pauses = new HashSet<Long>();
    List<Pair<agT, agT>> bfz = new ArrayList<Pair<agT, agT>>();

    @Override
    public List<ahE> getPaths() {
        return this.paths;
    }

    @Override
    public ahE aBe() {
        ahq ahq2 = new ahq(this);
        this.paths.add(ahq2);
        return ahq2;
    }

    @Override
    public <T> aim<T> a(ahL<T> ahL2, long l2) {
        for (ahE ahE2 : this.paths) {
            aim<T> aim2;
            if (!ahE2.isActive() || !(aim2 = ahE2.a(ahL2, l2)).isPresent()) continue;
            return aim2;
        }
        return aim.aCm();
    }

    @Override
    public void a(long l2, Object object) {
        for (ahL ahL2 : this.properties.values()) {
            this.a(l2, object, ahL2);
        }
    }

    private <T> void a(long l2, Object object, ahL<T> ahL2) {
        aim<T> aim2 = this.a(ahL2, l2);
        if (aim2.isPresent()) {
            ahL2.b(aim2.get(), object);
        }
    }

    @Override
    public void f(ahL ahL2) {
        String string = (ahL2.aBu() == null ? "" : ahL2.aBu().getId() + ":") + ahL2.getId();
        this.properties.put(string, ahL2);
    }

    @Override
    public ahL gl(String string) {
        return this.properties.get(string);
    }

    @Override
    public void a(ahg ahg2) {
        ahg2.a(this);
        this.b(ahg2);
    }

    @Override
    public void b(ahg ahg2) {
        this.bfw.push(ahg2);
        this.bfx.clear();
    }

    @Override
    public void aBf() {
        ahg ahg2 = this.bfw.pop();
        ahg2.b(this);
        this.bfx.push(ahg2);
    }

    @Override
    public void aBg() {
        ahg ahg2 = this.bfx.pop();
        ahg2.a(this);
        this.bfw.push(ahg2);
    }

    @Override
    public ahg aBh() {
        return this.bfw.peek();
    }

    @Override
    public ahg aBi() {
        return this.bfw.peek();
    }

    @Override
    public ahC b(long l2, long l3) {
        ahC ahC2 = null;
        for (ahC ahC3 : this.bfy) {
            if (l2 > ahC3.getTime() || l3 < ahC3.getTime()) continue;
            ahC2 = ahC3;
            break;
        }
        return ahC2;
    }

    @Override
    public void a(ahC ahC2) {
        this.bfy.add(ahC2);
    }

    public List<ahC> aBj() {
        return this.bfy;
    }

    @Override
    public void c(Pair<agT, agT> pair) {
        this.bfz.add(pair);
    }

    public List<Pair<agT, agT>> aBk() {
        return this.bfz;
    }

    public /* synthetic */ Collection aBl() {
        return this.aBk();
    }

    public /* synthetic */ Collection aBm() {
        return this.aBj();
    }
}

