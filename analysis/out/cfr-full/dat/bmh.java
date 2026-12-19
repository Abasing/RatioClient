/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bmb
 *  bmn
 *  c
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  e
 *  jy
 *  ns
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Phaser;
import net.badlion.a.Mb;
import net.badlion.a.Y;
import net.badlion.a.aQp;
import net.badlion.a.abq;
import net.badlion.a.ad;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmh
extends bly
implements bmn {
    private static final Logger h = LogManager.getLogger();
    public static final jy f = new jy("missingno");
    public static final jy g = new jy("textures/atlas/blocks.png");
    private final List<bmi> i = Lists.newArrayList();
    private final Map<String, bmi> j = Maps.newHashMap();
    private final Map<String, bmi> k = Maps.newHashMap();
    private final String l;
    private final bmb m;
    public int n;
    private final bmi o = new bmi("missingno");

    public bmh(String string) {
        this(string, null);
    }

    public bmh(String string, bmb bmb2) {
        this.l = string;
        this.m = bmb2;
    }

    private void g() {
        int[] nArray = bml.b;
        this.o.b(16);
        this.o.c(16);
        int[][] nArrayArray = new int[this.n + 1][];
        nArrayArray[0] = nArray;
        this.o.a(Lists.newArrayList((Object[])new int[][][]{nArrayArray}));
    }

    public void a(bni bni2) {
        if (this.m != null) {
            this.a(bni2, this.m);
        }
    }

    public void a(bni bni2, bmb bmb2) {
        this.j.clear();
        bmb2.a(this);
        this.g();
        this.c();
        this.b(bni2);
    }

    public void b(bni bni2) {
        Object object;
        int n2 = ave.C();
        bmf bmf2 = new bmf(n2, n2, true, 0, this.n);
        this.k.clear();
        this.i.clear();
        int n3 = Integer.MAX_VALUE;
        int n4 = 1 << this.n;
        for (jy object22 : aQp.cXf) {
            bmi bmi2 = this.a(object22);
            this.k.put(bmi2.i(), bmi2);
        }
        try {
            if (this == ave.A().T() && abq.arA().ary()) {
                abq.aUS = null;
                object = abq.arA().arz();
                bmi bmi3 = new bmi("pt_barrier_outline");
                this.k.put(bmi3.i(), bmi3);
                BufferedImage[] bufferedImageArray = new BufferedImage[this.n + 1];
                bufferedImageArray[0] = object;
                bmi3.a(bufferedImageArray, null);
                bmf2.a(bmi3);
                bmi3.d(this.n);
            }
        }
        catch (Exception exception) {
            h.throwing((Throwable)exception);
        }
        object = new CountDownLatch(this.j.size());
        for (Map.Entry<String, bmi> entry : this.j.entrySet()) {
            ad.a(this, bni2, entry, bmf2, (CountDownLatch)object);
        }
        try {
            ((CountDownLatch)object).await();
        }
        catch (InterruptedException interruptedException) {
            h.error("Thread got interrupted");
            Thread.currentThread().interrupt();
        }
        for (bmf.a a2 : bmf2.b) {
            bmi bmi3 = a2.a();
            n3 = Math.min(n3, Math.min(bmi3.c(), bmi3.d()));
            int n5 = Math.min(Integer.lowestOneBit(bmi3.c()), Integer.lowestOneBit(bmi3.d()));
            if (n5 >= n4) continue;
            h.warn("Texture {} with size {}x{} limits mip level from {} to {}", new Object[]{bmi3.i(), bmi3.c(), bmi3.d(), ns.c((int)n4), ns.c((int)n5)});
            n4 = n5;
        }
        int n6 = Math.min(n3, n4);
        int n7 = ns.c((int)n6);
        if (n7 < this.n) {
            h.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.l, this.n, n7, n6});
            this.n = n7;
        }
        Phaser phaser = new Phaser(1);
        for (final bmi bmi4 : this.j.values()) {
            try {
                Y.generateMipmap(phaser, bmi4, this.n);
            }
            catch (Throwable throwable) {
                b b2 = b.a(throwable, "Applying mipmap");
                c c2 = b2.a("Sprite being mipmapped");
                c2.a("Sprite name", (Callable)new Callable<String>(){

                    public String a() {
                        return bmi4.i();
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.a();
                    }
                });
                c2.a("Sprite size", (Callable)new Callable<String>(){

                    public String a() {
                        return bmi4.c() + " x " + bmi4.d();
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.a();
                    }
                });
                c2.a("Sprite frames", (Callable)new Callable<String>(){

                    public String a() {
                        return bmi4.k() + " frames";
                    }

                    @Override
                    public /* synthetic */ Object call() {
                        return this.a();
                    }
                });
                c2.a("Mipmap levels", (Object)this.n);
                throw new e(b2);
            }
        }
        phaser.arriveAndAwaitAdvance();
        this.o.d(this.n);
        bmf2.a(this.o);
        bmf2.c();
        h.info("Created: {}x{} {}-atlas", new Object[]{bmf2.a(), bmf2.b(), this.l});
        bml.a(this.b(), this.n, bmf2.a(), bmf2.b());
        HashMap hashMap = Maps.newHashMap(this.j);
        for (bmi bmi5 : bmf2.d()) {
            String string = bmi5.i();
            hashMap.remove(string);
            this.k.put(string, bmi5);
            try {
                bml.a(bmi5.a(0), bmi5.c(), bmi5.d(), bmi5.a(), bmi5.b(), false, false);
            }
            catch (Throwable throwable) {
                b b3 = b.a(throwable, "Stitching texture atlas");
                c c3 = b3.a("Texture being stitched together");
                c3.a("Atlas path", (Object)this.l);
                c3.a("Sprite", (Object)bmi5);
                throw new e(b3);
            }
            if (!bmi5.m()) continue;
            this.i.add(bmi5);
        }
        for (bmi bmi5 : hashMap.values()) {
            bmi5.a(this.o);
        }
    }

    public jy a(jy jy2, int n2) {
        if (jy2.a().contains("textures/entity/bed/")) {
            return jy2;
        }
        return ad.a(this.l, jy2, n2);
    }

    public bmi a(String string) {
        bmi bmi2 = this.k.get(string);
        if (bmi2 == null) {
            bmi2 = this.o;
        }
        return bmi2;
    }

    public void d() {
        bml.b(this.b());
        for (bmi bmi2 : this.i) {
            bmi2.j();
        }
    }

    public bmi a(jy jy2) {
        if (jy2 == null) {
            throw new IllegalArgumentException("Location cannot be null!");
        }
        bmi bmi2 = this.j.get(jy2);
        if (bmi2 == null) {
            bmi2 = bmi.a(jy2);
            this.j.put(jy2.toString(), bmi2);
        }
        return bmi2;
    }

    public void e() {
        this.d();
    }

    public void a(int n2) {
        Mb.Nb().bG(n2);
        this.n = n2;
    }

    public bmi f() {
        return this.o;
    }
}

