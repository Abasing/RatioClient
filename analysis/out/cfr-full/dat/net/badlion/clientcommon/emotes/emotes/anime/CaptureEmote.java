/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.clientcommon.emotes.emotes.anime;

import net.badlion.a.UI;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector3d;

@aBP
public class CaptureEmote
extends PropEmote {
    private transient boolean spawnedPig = false;
    private transient UI pig;

    public CaptureEmote() {
        this.props("prop_pokeball");
    }

    @Override
    public void startAnimation(eH eH2) {
        UI uI2 = eH2.cF();
        Vector3d vector3d = uI2.WJ().normalize(new Vector3d());
        vector3d = vector3d.add(vector3d.x() * 2.0, 0.0, vector3d.z() * 2.0, new Vector3d());
        this.spawnPig((float)(uI2.lO() + vector3d.x()), (float)uI2.lP(), (float)(uI2.lQ() + vector3d.z()));
        super.startAnimation(eH2);
    }

    @Override
    public void stopAnimation(eH eH2) {
        this.despawnPig();
        super.stopAnimation(eH2);
    }

    @Override
    public void progressAnimation(eH eH2, eA eA2, int n2, float f2) {
        if (n2 == 22) {
            for (int i2 = 0; i2 < 3; ++i2) {
                eH2.a(aOk.SMOKE, Math.random() + this.pig.lO() - 0.5, Math.random() + this.pig.lP() - 0.5, Math.random() + this.pig.lQ() - 0.5, 0.0, 0.0, 0.0);
            }
            this.despawnPig();
        }
    }

    private void spawnPig(float f2, float f3, float f4) {
        if (!this.spawnedPig) {
            this.pig = db.minecraft.kA().z(f2, f3, f4);
            this.spawnedPig = true;
        }
    }

    private void despawnPig() {
        if (this.spawnedPig) {
            db.minecraft.kA().m(this.pig);
            this.spawnedPig = false;
        }
    }
}

