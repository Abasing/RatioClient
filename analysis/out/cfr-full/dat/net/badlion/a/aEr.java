/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import net.badlion.a.adT;
import net.badlion.a.adV;
import net.badlion.a.adW;
import net.badlion.a.adX;
import net.badlion.a.aeA;
import net.badlion.a.aeC;
import net.badlion.a.aeG;
import net.badlion.a.aen;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class aer {
    private static final Logger LOGGER = LogManager.getLogger(aer.class);
    private final aeC aYK;
    private final aeG aYL;
    private List<adW> aYM;

    public aer(aeC aeC2, aeG aeG2) {
        this.aYK = aeC2;
        this.aYL = aeG2;
    }

    public void d(Vector3dc vector3dc) {
        this.aYM = this.e(vector3dc);
    }

    public void avb() {
        Iterator<adW> iterator = this.aYM.iterator();
        while (iterator.hasNext()) {
            Semaphore semaphore = adT.aXo;
            if (!semaphore.tryAcquire()) {
                return;
            }
            adW adW2 = iterator.next();
            iterator.remove();
            aeA aeA3 = this.aYK.e(adW2.auV());
            int n2 = adW2.auW();
            int n3 = aeA3.getScale();
            aeA3.setScale(n2);
            boolean bl2 = this.aYL.b(db.minecraft.kA().ani().getId(), adW2.auV().auT(), adW2.auV().auU(), 10000L);
            ArrayList<aeA> arrayList = new ArrayList<aeA>();
            if (!bl2) {
                for (int i2 = -2; i2 <= 2; ++i2) {
                    for (int i3 = -2; i3 <= 2; ++i3) {
                        adV adV2;
                        aeA aeA4;
                        if (i2 == 0 && i3 == 0 || (aeA4 = this.aYK.e(adV2 = new adV(adW2.auV().auT() + i2, adW2.auV().auU() + i3))) == null || aeA4.getScale() != 0) continue;
                        arrayList.add(aeA4);
                    }
                }
                arrayList.sort(Comparator.comparingDouble(aeA2 -> adW2.auV().a(aeA2.avx().auV())));
            }
            adT.aXr.execute(() -> {
                try {
                    aen aen2 = new aen();
                    aeA3.a(n2, bl2, this.aYK.auJ(), aen2, this.aYL, 1, this.aYK::isShuttingDown);
                    for (aeA aeA3 : arrayList) {
                        if (this.aYK.isShuttingDown()) {
                            return;
                        }
                        int n4 = aeA3.getScale();
                        if (n4 != 0) continue;
                        try {
                            int n5 = aeA3.avx().auW();
                            aeA3.setScale(n5);
                            aeA3.a(n5, false, this.aYK.auJ(), aen2, this.aYL, 5, this.aYK::isShuttingDown);
                        }
                        catch (adX adX2) {
                            aeA3.setScale(n4);
                        }
                    }
                }
                catch (adX adX3) {
                    aeA3.setScale(n3);
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                finally {
                    semaphore.release();
                }
            });
        }
    }

    private List<adW> e(Vector3dc vector3dc) {
        ArrayList<adW> arrayList = new ArrayList<adW>();
        this.aYK.d((aeA aeA2) -> {
            if (this.a((aeA)aeA2)) {
                arrayList.add(aeA2.avx());
            }
        });
        arrayList.sort(Comparator.comparingDouble(adW2 -> adW2.c(vector3dc)));
        return arrayList;
    }

    private boolean a(aeA aeA2) {
        int n2;
        adW adW2 = aeA2.avx();
        int n3 = adW2.auW();
        if (n3 != (n2 = adW2.a(this.aYL))) {
            return true;
        }
        return this.aYL.b(adW2.kA().ani().getId(), adW2.auV().auT(), adW2.auV().auU(), 10000L);
    }
}

