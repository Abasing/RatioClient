/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.LC;
import net.badlion.a.db;
import net.badlion.a.qE;
import net.badlion.a.qF;
import net.badlion.a.qG;
import net.badlion.a.qH;
import net.badlion.a.yM;
import net.badlion.a.zu;
import org.lwjgl.opengl.GL11;

public class qD
extends qH {
    public qD(yM yM2) {
        this.b(yM2);
        this.aN(true);
        this.aM(true);
        Object t2 = ((Ab)new Ab().bT("product-popup-main")).d(new zu[]{((Ab)new Ab().bT("product-popup-header")).d(new zu[]{new Ah(LC.b("NVIDIA Driver Update", new Object[0])).bT("product-popup-header-text"), new AB("product").f(new qE(this))}), ((Ab)new Ab().bT("product-popup-content")).d(new zu[]{(zu)((Ah)((Ah)new Ah(LC.b("Please update your NVIDIA drivers to the latest version. As this will fix Minecraft related rendering issues present on older drivers.", new Object[0])).N(true)).aa(600.0f)).t(4.0f, 0.0f), new Ah(LC.b("You are on {0}, the latest is 535.98", GL11.glGetString((int)7938))).bT("product-popup-content-text")}), ((Ab)new Ab().bT("product-popup-footer")).d(new zu[]{new AO("product-submit", LC.b("Download", new Object[0])).f(new qF(this)), new AO("product-skip", LC.b("Skip", new Object[0])).f(new qG(this))})});
        this.p((zu<?>)t2);
        this.init();
        this.I(db.minecraft.UH(), db.minecraft.UI());
    }
}

