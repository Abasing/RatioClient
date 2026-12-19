/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.db;

public class ce
implements Runnable {
    public int ccd;

    @Override
    public void run() {
        try {
            this.ccd = db.minecraft.Vz();
        }
        finally {
            if (db.minecraft.Vy().equals("Not Connected")) {
                this.ccd = 0;
            }
        }
    }
}

