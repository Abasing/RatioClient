/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.Xv;
import net.badlion.a.aqg;
import net.badlion.a.aqh;
import net.badlion.a.aql;
import net.badlion.a.db;

public class aqm
extends aqh {
    private Map<String, List<aql>> bOj = new HashMap<String, List<aql>>();
    private Map<String, List<aql>> bOk = new HashMap<String, List<aql>>();

    public aqm(aqg aqg2) {
        super(aqg2);
    }

    @Override
    public void start() {
        this.bOj = this.bOk;
        this.bOk = new HashMap<String, List<aql>>();
    }

    public boolean isShiftDown() {
        return db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT);
    }

    public boolean a(String string, int n2, char c2, boolean bl2) {
        if (!this.bOk.containsKey(string)) {
            this.bOk.put(string, new ArrayList());
        }
        this.bOk.get(string).add(new aql(n2, c2, bl2));
        return this.aWm().jo(string);
    }

    public List<aql> aWw() {
        if (!this.bOj.containsKey(this.aWh())) {
            return new ArrayList<aql>();
        }
        return this.bOj.get(this.aWh());
    }
}

