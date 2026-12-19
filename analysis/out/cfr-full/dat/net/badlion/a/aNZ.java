/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.anC;
import net.badlion.a.anD;
import net.badlion.a.anG;
import net.badlion.a.fT;
import net.badlion.a.fX;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class anz
extends aiP {
    private static final Logger LOGGER = LogManager.getLogger(anz.class);
    private transient anD bBr = new anD();

    public anD aPW() {
        return this.bBr;
    }

    public void aPX() {
        this.bBr = new anD();
    }

    @aiG
    private void a(fX fX2) {
        this.aPX();
    }

    @aiG
    private void j(fT fT2) {
    }

    private static /* synthetic */ void a(anG anG2, int n2, int n3, int n4, anC anC2, anC anC3) {
        if (anG2.a(n2, n3, n4, anC3.getX(), anC3.getY(), anC3.getZ(), 15.0).isSuccess()) {
            anC2.a(anC3);
            anC3.a(anC2);
        }
    }
}

