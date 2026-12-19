/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Queues
 */
package net.badlion.a;

import com.google.common.collect.Queues;
import java.util.Queue;
import net.badlion.a.aaN;
import net.badlion.a.acw;
import net.badlion.a.acx;
import net.badlion.a.adI;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cm;

public class acB {
    private static final String PREFIX = "&6A&eT &8> &7";
    private final Queue<String> aWh = Queues.newConcurrentLinkedQueue();
    private final Queue<String> aWi = Queues.newConcurrentLinkedQueue();

    public acw k(String string, Object ... objectArray) {
        return this.b(true, string, objectArray);
    }

    public acw b(boolean bl2, String string, Object ... objectArray) {
        return acw.a(bl2, string, objectArray);
    }

    public acx fv(String string) {
        return new acx(this, string);
    }

    public void m(String string, Object ... objectArray) {
        this.n(this.ab(string), objectArray);
    }

    public String ab(String string) {
        return aaN.aTI.ab(string);
    }

    public void n(String string, Object ... objectArray) {
        this.o(PREFIX + string, objectArray);
    }

    public void a(String string, String string2, String string3, Object ... objectArray) {
        adI.f(cm.q(PREFIX + string, objectArray), string2, cm.format(string3));
    }

    public void asZ() {
        this.o("&6&m&l----------------------------------", new Object[0]);
    }

    public void o(String string, Object ... objectArray) {
        string = cm.q(string, objectArray);
        if (this.atc()) {
            this.ata();
            adI.f(ab.mr(string));
        } else {
            this.aWh.add(string);
            aaN.LOGGER.info("Queued chat message: " + string);
        }
    }

    public void fw(String string) {
        if (string == null) {
            return;
        }
        if (this.atc()) {
            this.ata();
            db.minecraft.UP().dP(string);
        } else {
            this.aWi.add(string);
            aaN.LOGGER.info("Queued command: " + string);
        }
    }

    public void ata() {
        if (this.atc()) {
            while (!this.aWh.isEmpty()) {
                this.o(this.aWh.poll(), new Object[0]);
            }
            while (!this.aWi.isEmpty()) {
                this.fw(this.aWi.poll());
            }
        }
    }

    public void atb() {
        this.aWh.clear();
        this.aWi.clear();
    }

    private boolean atc() {
        return db.minecraft.UP() != null;
    }
}

