/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.aqo;
import net.badlion.a.db;

public class aqn
extends aqh {
    private Map<String, List<aqo>> bOl = new HashMap<String, List<aqo>>();
    private Map<String, List<aqo>> bOm = new HashMap<String, List<aqo>>();
    private boolean bOn = false;
    private int hn = 0;
    private int ho = 0;

    public aqn(aqg aqg2) {
        super(aqg2);
    }

    @Override
    public void start() {
        this.bOl = this.bOm;
        this.bOm = new HashMap<String, List<aqo>>();
        if (!this.bOl.isEmpty()) {
            this.aWm().aWA();
        }
    }

    public void bx(int n2, int n3) {
        this.hn = n2;
        this.ho = n3;
    }

    public void c(String string, int n2, int n3, int n4) {
        if (n4 > 1) {
            return;
        }
        this.bOn = true;
    }

    public void d(String string, int n2, int n3, int n4) {
        if (n4 > 1) {
            return;
        }
        if (!this.bOn) {
            return;
        }
        this.bOn = false;
        if (!this.bOm.containsKey(string)) {
            this.bOm.put(string, new ArrayList());
        }
        this.bOm.get(string).add(new aqo(n2, n3, n4));
        this.aWo().ga(true);
    }

    public aqo B(int n2, int n3, int n4, int n5) {
        if (!this.aWd().bNU) {
            return null;
        }
        if (!this.bOl.containsKey(this.aWh())) {
            return null;
        }
        Iterator<aqo> iterator = this.bOl.get(this.aWh()).iterator();
        while (iterator.hasNext()) {
            aqo aqo2 = iterator.next();
            if (!aqo2.E(n2, n3, n4, n5) || !this.aWj().by(aqo2.x, aqo2.y)) continue;
            iterator.remove();
            return aqo2;
        }
        return null;
    }

    public boolean D(int n2, int n3, int n4, int n5) {
        return this.hn >= n2 && this.hn <= n2 + n4 && this.ho >= n3 && this.ho <= n3 + n5 && this.aWj().by(this.hn, this.ho);
    }

    public boolean mT() {
        return db.minecraft.cG(0) || db.minecraft.cG(1);
    }

    public int kY() {
        return this.hn;
    }

    public int kZ() {
        return this.ho;
    }
}

