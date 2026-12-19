/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.agC;
import net.badlion.a.age;
import net.badlion.a.ahC;
import net.badlion.a.db;
import net.badlion.a.sA;

public class aho
implements ahC {
    private long time;
    private String aiS;

    public aho(long l2, String string) {
        this.time = l2;
        this.aiS = string;
    }

    @Override
    public String getTarget() {
        return this.aiS;
    }

    @Override
    public void setTarget(String string) {
        this.aiS = string;
    }

    @Override
    public long getTime() {
        return this.time;
    }

    @Override
    public void setTime(long l2) {
        this.time = l2;
    }

    @Override
    public void c(age age2) {
        agC agC2 = age2.gc(this.aiS);
        age2.gb(this.aiS);
        age2.a(agC2);
        sA sA2 = db.getInstance().fI().r(sA.class);
        if (sA2 != null) {
            sA2.bs(this.aiS);
        }
    }
}

