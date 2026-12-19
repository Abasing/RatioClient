/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.b;
import net.badlion.a.d;
import net.badlion.a.f;
import net.badlion.a.h;
import net.badlion.a.k;
import net.badlion.a.l;

public class a {
    private final Set<f> boxes = new HashSet<f>();
    private int ca;
    private int cb;

    public boolean a(f f2) {
        boolean bl2 = this.boxes.add(f2);
        if (bl2) {
            f2.handleResize(this.ca, this.cb);
        }
        return bl2;
    }

    public void d(Collection<f> collection) {
        for (f f2 : collection) {
            this.a(f2);
        }
    }

    public boolean b(f f2) {
        return this.boxes.remove(f2);
    }

    public void aF() {
        this.boxes.clear();
    }

    public List<f> cr() {
        return new ArrayList<f>(this.boxes);
    }

    public void j(int n2, int n3) {
        int n4 = (int)Math.ceil((float)n2 / 3.0f);
        int n5 = (int)Math.ceil((float)n3 / 3.0f);
        for (l l2 : l.values()) {
            l2.handleResize(n4, n5);
        }
        for (f f2 : this.boxes) {
            f2.handleResize(n4, n5);
        }
        this.ca = n4;
        this.cb = n5;
    }

    public static k<?> cs() {
        return new k<b>().a("box", b.class).a("grouped", h.class).a("computed", d.class);
    }
}

