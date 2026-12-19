/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.Ae;
import net.badlion.a.Ah;
import net.badlion.a.Ay;
import net.badlion.a.LC;
import net.badlion.a.afK;
import net.badlion.a.gP;
import net.badlion.a.zu;

public class or
extends Ay<or> {
    private final afK HR;

    public or(afK afK2) {
        this.HR = afK2;
        ((or)((or)this.Bc()).bT("quickplay-game")).d(new zu[]{new Ae(this.HR.axZ()).bT("quickplay-game-icon"), new Ah(this.HR.getName()).bT("quickplay-game-text")});
    }

    public or() {
        this.HR = null;
        ((or)((or)this.Bc()).bT("quickplay-game")).d(new zu[]{new Ae(gP.xr).bT("quickplay-game-icon"), new Ah(LC.cW("Party Mode")).bT("quickplay-game-text")});
    }

    public afK tq() {
        return this.HR;
    }
}

