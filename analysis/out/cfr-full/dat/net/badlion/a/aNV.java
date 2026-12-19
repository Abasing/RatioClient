/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.aBP;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.aiR;
import net.badlion.a.anw;
import net.badlion.a.anz;
import net.badlion.a.fT;

public class anv
extends aiP {
    @aiR
    @aBP
    private final anz pathfindingPointGenerator = new anz();
    @aiR
    @aBP
    private final anw pathfindingPointRenderer = new anw();

    @aiG
    private void e(fT fT2) {
        this.pathfindingPointRenderer.a(this.pathfindingPointGenerator.aPW());
    }
}

