/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ads
 *  cj
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.badlion.a.cA;
import net.badlion.a.cB;
import net.badlion.a.cX;

public class cz {
    public final ExecutorService hV = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("BLC-Lighting-Thread-%d").build());

    public boolean a(ads ads2, cj cj2, adm adm2) {
        cj cj3 = cX.J(cj2);
        this.hV.submit(new cA(this, adm2, ads2, cj3));
        return adm2.a(cj2, 17, false);
    }

    public void a(boolean bl2, amy amy2) {
        this.hV.submit(new cB(this, amy2, bl2));
    }
}

