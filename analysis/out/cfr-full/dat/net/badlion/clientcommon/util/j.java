/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.codec.digest.DigestUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.util;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.Channels;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.badlion.a.Ly;
import net.badlion.a.WJ;
import net.badlion.a.XG;
import net.badlion.a.db;
import net.badlion.a.dh;
import net.badlion.a.dx;
import net.badlion.a.gN;
import net.badlion.a.jI;
import net.badlion.a.jJ;
import net.badlion.a.jX;
import net.badlion.clientcommon.hooks.o;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import net.badlion.clientcommon.util.k;
import net.badlion.clientcommon.util.x;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public abstract class j {
    private static final d cCD = new d(-1, null);
    private static final ExecutorService cCE = Executors.newFixedThreadPool(XG.O(Runtime.getRuntime().availableProcessors() / 3, 2, 4), new ThreadFactoryBuilder().setNameFormat("Badlion Texture Thread %d").build());
    protected static final Logger LOGGER = LogManager.getLogger(j.class);
    private static final File cCF = new File(db.minecraft.UE(), "assets/images");
    private static final IntBuffer cCG = BufferUtils.createIntBuffer((int)250);
    private final AtomicInteger cCH = new AtomicInteger(0);
    protected final Map<String, d> cCI = new ConcurrentHashMap<String, d>(200, 0.75f, Ly.arN);
    protected final Map<String, dx> cCJ = new ConcurrentHashMap<String, dx>(200, 0.75f, Ly.arN);
    protected boolean lF = false;
    protected boolean cCK = true;
    private final Map<String, b> cCL = new ConcurrentHashMap<String, b>();
    private final Queue<c> cCM = new ConcurrentLinkedDeque<c>();
    private final Queue<Runnable> cCN = new ConcurrentLinkedDeque<Runnable>();
    private int cCO = 4;

    public void init() {
        GL11.glGenTextures((IntBuffer)cCG);
    }

    public void bAa() {
        Object object;
        int n2 = 0;
        int n3 = 1;
        if (db.getInstance().fI().p(jX.class) || db.getInstance().fI().p(jJ.class) || db.getInstance().fI().p(jI.class)) {
            n3 *= 4;
        }
        while (n2 < n3 * this.cCO && !this.cCM.isEmpty()) {
            object = this.cCM.poll();
            ++n2;
            if (((c)object).cCP) {
                this.a((c)object);
                continue;
            }
            cCE.execute(() -> this.c((c)object));
        }
        for (n2 = 0; n2 < n3 && !this.cCN.isEmpty(); ++n2) {
            object = this.cCN.poll();
            if (object == null) continue;
            object.run();
        }
    }

    public void id(int n2) {
        this.cCO = n2;
    }

    public boolean lZ(String string) {
        return this.mb(string) != -1;
    }

    public final boolean c(gN gN2) {
        return this.lZ(gN2.nz());
    }

    public final dx ma(String string) {
        return this.cCJ.get(string);
    }

    protected final int mb(String string) {
        int n2 = this.mc(string);
        if (n2 != -1) {
            db.iW.aem();
            db.iW.cw(n2);
            return n2;
        }
        return -1;
    }

    public int mc(String string) {
        d d2 = this.cCI.get(string);
        if (d2 != null && d2 != cCD) {
            return d2.Da();
        }
        dx dx2 = this.cCJ.get(string);
        if (dx2 != null) {
            return dx2.P(0);
        }
        return -1;
    }

    public boolean md(String string) {
        d d2 = this.cCI.get(string);
        if (d2 != null && d2 != cCD) {
            return true;
        }
        return this.cCJ.containsKey(string);
    }

    public boolean isRegistered(String string) {
        return this.cCI.containsKey(string);
    }

    public void e(String string, BufferedImage bufferedImage) {
        b b2 = this.cCL.get(string);
        if (b2 != null) {
            b2.deleted = false;
        } else {
            this.cCL.put(string, new b(null));
        }
        db.jp.l(() -> this.a(string, bufferedImage, bufferedImage.getWidth(), bufferedImage.getHeight(), true, true, true));
    }

    public long s(BufferedImage bufferedImage) {
        return 0L;
    }

    public void aD(long l2) {
    }

    private boolean me(String string) {
        b b2 = this.cCL.get(string);
        if (b2 != null && b2.deleted) {
            this.cCL.remove(string);
            return false;
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(String string, ByteBuffer[] byteBufferArray, AVIFInfo aVIFInfo, boolean bl2, boolean bl3, boolean bl4) {
        Object object;
        block9: {
            if (this.me(string)) break block9;
            dh dh2 = db.getInstance().getWrapper();
            for (ByteBuffer byteBuffer : byteBufferArray) {
                dh2.deleteResource(byteBuffer);
            }
            return;
        }
        try {
            object = new int[byteBufferArray.length];
            int n2 = aVIFInfo.getWidth();
            int n3 = aVIFInfo.getHeight();
            j.bAc();
            for (int i2 = 0; i2 < byteBufferArray.length; ++i2) {
                int n4 = GL11.glGenTextures();
                GL11.glBindTexture((int)3553, (int)n4);
                GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n2, (int)n3, (int)0, (int)6408, (int)5121, (ByteBuffer)byteBufferArray[i2]);
                if (bl4 && (db.iW.aeA() || SystemUtils.IS_OS_MAC_OSX)) {
                    GL30.glGenerateMipmap((int)3553);
                    GL11.glTexParameteri((int)3553, (int)10241, (int)(bl2 ? 9987 : 9984));
                } else {
                    GL11.glTexParameteri((int)3553, (int)10241, (int)(bl2 ? 9729 : 9728));
                }
                GL11.glTexParameteri((int)3553, (int)33085, (int)6);
                GL11.glTexParameteri((int)3553, (int)10240, (int)(bl3 ? 9729 : 9728));
                GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
                GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
                object[i2] = n4;
            }
            db.getInstance().fp().gj().b("image-allocation-avif", 4L * (long)n2 * (long)n3 * (long)byteBufferArray.length);
            db.iW.cw(0);
            this.cCJ.put(string, new dx((int[])object, new a(n2, n3)));
            this.cCL.remove(string);
        }
        catch (Throwable throwable) {
            dh dh3 = db.getInstance().getWrapper();
            for (ByteBuffer byteBuffer : byteBufferArray) {
                dh3.deleteResource(byteBuffer);
            }
            throw throwable;
        }
        object = db.getInstance().getWrapper();
        for (ByteBuffer byteBuffer : byteBufferArray) {
            object.deleteResource(byteBuffer);
        }
    }

    private void a(String string, BufferedImage bufferedImage, int n2, int n3, boolean bl2, boolean bl3, boolean bl4) {
        ByteBuffer byteBuffer;
        long l2;
        if (!this.me(string)) {
            return;
        }
        if (db.getInstance().fr().is1_14AndUp()) {
            l2 = this.s(bufferedImage);
            byteBuffer = null;
        } else {
            l2 = 0L;
            byteBuffer = ByteBuffer.allocateDirect(bufferedImage.getWidth() * bufferedImage.getHeight() * 4);
            j.a(byteBuffer, bufferedImage);
        }
        this.cCN.add(() -> {
            if (!this.me(string)) {
                this.aD(l2);
                return;
            }
            this.a(string, byteBuffer, n2, n3, bl2, bl3, bl4, l2);
        });
    }

    private void a(String string, ByteBuffer byteBuffer, int n2, int n3, boolean bl2, boolean bl3, boolean bl4, long l2) {
        j.bAc();
        int n4 = cCG.hasRemaining() ? cCG.get() : GL11.glGenTextures();
        db.iW.cw(n4);
        if (l2 != 0L) {
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n2, (int)n3, (int)0, (int)6408, (int)5121, (long)l2);
            this.aD(l2);
        } else {
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n2, (int)n3, (int)0, (int)6408, (int)5121, (ByteBuffer)byteBuffer);
        }
        if (bl4 && (db.iW.aeA() || SystemUtils.IS_OS_MAC_OSX)) {
            GL30.glGenerateMipmap((int)3553);
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl2 ? 9987 : 9984));
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl2 ? 9729 : 9728));
        }
        GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10240, (int)(bl3 ? 9729 : 9728));
        GL11.glTexParameteri((int)3553, (int)33085, (int)6);
        db.iW.cw(0);
        a a2 = new a(n2, n3);
        this.cCI.put(string, new d(n4, a2));
        this.cCL.remove(string);
        db.getInstance().fp().gj().b("image-allocation", 4L * (long)n2 * (long)n3);
    }

    public String bAb() {
        return "badlion_resource_" + this.cCH.getAndIncrement();
    }

    public String mf(String string) {
        return this.s(string, false);
    }

    public String s(String string, boolean bl2) {
        String string2 = this.bAb();
        return this.d(string2, string, bl2);
    }

    public String ad(String string, String string2) {
        return this.d(string, string2, false);
    }

    public String d(String string, String string2, boolean bl2) {
        return this.a(string, string2, true, true, true, bl2);
    }

    public String a(String string, String string2, boolean bl2, boolean bl3) {
        return this.a(string, string2, bl2, bl3, true);
    }

    public String a(String string, String string2, boolean bl2, boolean bl3, boolean bl4) {
        return this.a(string, string2, bl2, bl3, bl4, false);
    }

    public String a(String string, String string2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return this.a(string, "minecraft", string2, bl2, bl3, bl4, bl5);
    }

    public String a(String string, String string2, String string3, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return this.a(string, string2, string3, bl2, bl3, bl4, bl5, false);
    }

    public String a(String string, String string2, String string3, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        if (!this.cCI.containsKey(string)) {
            b b2;
            this.cCI.put(string, cCD);
            c c2 = new c(string, string2, string3, bl5, bl2, bl3, bl4);
            if (bl6) {
                c2.hy(true);
            }
            if ((b2 = this.cCL.get(c2.key)) != null) {
                b2.deleted = false;
            } else {
                this.cCL.put(c2.key, new b(null));
                this.cCM.add(c2);
            }
        }
        return string;
    }

    public void mg(String string) {
        d d2 = this.cCI.remove(string);
        if (d2 != null && d2 != cCD) {
            db.iW.df(d2.aaS);
            db.getInstance().fp().gj().c("image-allocation", 4L * (long)d2.hL.height * (long)d2.hL.width);
            return;
        }
        dx dx2 = this.cCJ.remove(string);
        long l2 = 0L;
        if (dx2 != null) {
            for (int n2 : dx2.gx()) {
                db.iW.df(n2);
                l2 += 4L * (long)dx2.eK().width * (long)dx2.eK().height;
            }
        }
        db.getInstance().fp().gj().c("image-allocation-avif", l2);
        b b2 = this.cCL.get(string);
        if (b2 != null) {
            b2.deleted = true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(c c2) {
        String string = c2.tg;
        try {
            BufferedImage bufferedImage = null;
            if (string.endsWith(".avif")) {
                if (c2.tk) {
                    throw new IllegalStateException("Cannot load avif from remote (or can we?)");
                }
                AVIFInfo aVIFInfo = new AVIFInfo();
                InputStream inputStream = x.ae(c2.domain, string);
                if (inputStream != null) {
                    ByteBuffer byteBuffer;
                    try {
                        byteBuffer = j.i(inputStream);
                    }
                    finally {
                        x.M(inputStream);
                    }
                    dh dh2 = db.getInstance().getWrapper();
                    ByteBuffer[] byteBufferArray = dh2.loadResource(byteBuffer, aVIFInfo);
                    db.jp.m(() -> this.a(c2.key, byteBufferArray, aVIFInfo, c2.th, c2.ti, c2.tj));
                    return;
                }
            } else if (c2.tk) {
                bufferedImage = j.kK(string);
            } else {
                InputStream inputStream = x.ae(c2.domain, string);
                if (inputStream != null) {
                    bufferedImage = o.readBufferedImage(inputStream);
                }
            }
            if (bufferedImage == null) {
                LOGGER.info("Failed to Load Resource: {} /assets/{}/{}", (Object)c2.key, (Object)c2.domain, (Object)string);
                this.cCI.remove(c2.key);
                this.cCL.remove(c2.key);
                return;
            }
            this.a(c2.key, bufferedImage, bufferedImage.getWidth(), bufferedImage.getHeight(), c2.th, c2.ti, c2.tj);
        }
        catch (Exception exception) {
            if (!c2.cCP || c2.bAf() >= 3) {
                this.cCI.remove(c2.key);
                this.cCL.remove(c2.key);
                LOGGER.warn("Something went wrong loading Badlion resource: {}", (Object)string, (Object)exception);
            }
            LOGGER.warn("Something went wrong loading Badlion resource: {}  but retrying! {}", (Object)string, (Object)exception);
            db.jp.b(() -> this.a(c2), 100L);
        }
    }

    public void a(String string, d d2) {
        this.cCI.put(string, d2);
    }

    public static int a(int n2, ByteBuffer byteBuffer, int n3, int n4, boolean bl2, boolean bl3) {
        j.a(n2, 0, n3, n4, 1.0f);
        return j.a(n2, byteBuffer, n3, n4, 0, 0, bl2, bl3);
    }

    public static int b(int n2, BufferedImage bufferedImage, boolean bl2, boolean bl3) {
        j.a(n2, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), 1.0f);
        return j.b(n2, bufferedImage, 0, 0, bl2, bl3);
    }

    private static void a(int n2, int n3, int n4, int n5, float f2) {
        db.iW.df(n2);
        db.iW.cw(n2);
        GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n4, (int)n5, (int)0, (int)32993, (int)33639, (IntBuffer)null);
    }

    private static int b(int n2, BufferedImage bufferedImage, int n3, int n4, boolean bl2, boolean bl3) {
        db.iW.cw(n2);
        j.b(bufferedImage, n3, n4, bl2, bl3);
        if (db.iW.aeA() || SystemUtils.IS_OS_MAC_OSX) {
            GL30.glGenerateMipmap((int)3553);
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
            GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        }
        return n2;
    }

    private static int a(int n2, ByteBuffer byteBuffer, int n3, int n4, int n5, int n6, boolean bl2, boolean bl3) {
        db.iW.cw(n2);
        j.a(byteBuffer, n3, n4, n5, n6, bl2, bl3);
        if (db.iW.aeA() || SystemUtils.IS_OS_MAC_OSX) {
            GL30.glGenerateMipmap((int)3553);
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
            GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        }
        return n2;
    }

    private static void b(BufferedImage bufferedImage, int n2, int n3, boolean bl2, boolean bl3) {
        int n4 = bufferedImage.getWidth();
        int n5 = bufferedImage.getHeight();
        int n6 = 0x400000 / n4;
        int[] nArray = new int[n6 * n4];
        GL11.glTexParameteri((int)3553, (int)10241, (int)9987);
        j.setTextureClamped(bl3);
        for (int i2 = 0; i2 < n4 * n5; i2 += n4 * n6) {
            int n7 = i2 / n4;
            int n8 = Math.min(n6, n5 - n7);
            int n9 = n4 * n8;
            bufferedImage.getRGB(0, n7, n4, n8, nArray, 0, n4);
            j.b(nArray, n9);
            GL11.glTexSubImage2D((int)3553, (int)0, (int)n2, (int)(n3 + n7), (int)n4, (int)n8, (int)32993, (int)33639, (IntBuffer)o.ape);
        }
    }

    private static void a(ByteBuffer byteBuffer, int n2, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        int n6 = 0x400000 / n2;
        GL11.glTexParameteri((int)3553, (int)10241, (int)9987);
        j.setTextureClamped(bl3);
        for (int i2 = 0; i2 < n2 * n3; i2 += n2 * n6) {
            int n7 = i2 / n2;
            int n8 = Math.min(n6, n3 - n7);
            GL11.glTexSubImage2D((int)3553, (int)0, (int)n4, (int)(n5 + n7), (int)n2, (int)n8, (int)32993, (int)33639, (ByteBuffer)byteBuffer);
        }
    }

    private static void hx(boolean bl2) {
        int n2;
        int n3;
        if (bl2) {
            n3 = 9987;
            n2 = 9729;
        } else {
            n3 = 9986;
            n2 = 9728;
        }
        GL11.glTexParameteri((int)3553, (int)10241, (int)n3);
        GL11.glTexParameteri((int)3553, (int)10240, (int)n2);
    }

    private static void setTextureClamped(boolean bl2) {
        if (bl2) {
            GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
        } else {
            GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
        }
    }

    private static void b(int[] nArray, int n2) {
        j.f(nArray, 0, n2);
    }

    private static void f(int[] nArray, int n2, int n3) {
        int[] nArray2 = nArray;
        if (db.minecraft.getGameSettings().ags()) {
            nArray2 = j.r(nArray);
        }
        o.ape.clear();
        o.ape.put(nArray2, n2, n3);
        o.ape.position(0).limit(n3);
    }

    private static int[] r(int[] nArray) {
        int[] nArray2 = new int[nArray.length];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n2 = nArray[i2] >> 24 & 0xFF;
            int n3 = nArray[i2] >> 16 & 0xFF;
            int n4 = nArray[i2] >> 8 & 0xFF;
            int n5 = nArray[i2] & 0xFF;
            int n6 = (n3 * 30 + n4 * 59 + n5 * 11) / 100;
            int n7 = (n3 * 30 + n4 * 70) / 100;
            int n8 = (n3 * 30 + n5 * 70) / 100;
            nArray2[i2] = n2 << 24 | n6 << 16 | n7 << 8 | n8;
        }
        return nArray2;
    }

    public static BufferedImage kK(String string) {
        BufferedImage bufferedImage = null;
        if (!cCF.exists() && !cCF.mkdirs()) {
            LOGGER.warn("Unable to create './assets/images/' directories");
        }
        File file = new File(cCF, DigestUtils.shaHex((String)string));
        try {
            if (file.exists()) {
                bufferedImage = ImageIO.read(file);
                return bufferedImage;
            }
        }
        catch (IOException iOException) {
            LOGGER.warn("Unable to load image from cache, but file exists", (Throwable)iOException);
        }
        try {
            URL uRL = new URL(string);
            bufferedImage = x.b(uRL);
            ImageIO.write((RenderedImage)bufferedImage, "png", file);
        }
        catch (IOException iOException) {
            LOGGER.warn("Unable to load image from URL", (Throwable)iOException);
        }
        return bufferedImage;
    }

    public abstract WJ eN();

    public abstract boolean a(WJ var1);

    public abstract boolean a(WJ var1, boolean var2);

    public abstract boolean b(WJ var1);

    public abstract void d(WJ var1);

    public abstract a c(WJ var1);

    public a mh(String string) {
        d d2 = this.cCI.get(string);
        if (d2 != null && d2 != cCD) {
            return d2.hL;
        }
        dx dx2 = this.cCJ.get(string);
        if (dx2 != null) {
            return dx2.eK();
        }
        return null;
    }

    private static void bAc() {
        GL11.glPixelStorei((int)3314, (int)0);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3317, (int)4);
    }

    public static void a(ByteBuffer byteBuffer, BufferedImage bufferedImage) {
        byteBuffer.clear();
        int n2 = bufferedImage.getWidth();
        int n3 = bufferedImage.getHeight();
        int[] nArray = o.getPixelData(bufferedImage);
        for (int i2 = 0; i2 < n3; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                int n4 = nArray[i2 * n2 + i3];
                byteBuffer.put((byte)(n4 >> 16 & 0xFF));
                byteBuffer.put((byte)(n4 >> 8 & 0xFF));
                byteBuffer.put((byte)(n4 & 0xFF));
                byteBuffer.put((byte)(n4 >> 24 & 0xFF));
            }
        }
        byteBuffer.flip();
    }

    public static ByteBuffer i(InputStream inputStream) {
        ByteBuffer byteBuffer = ByteBuffer.allocateDirect(inputStream.available());
        Channels.newChannel(inputStream).read(byteBuffer);
        return byteBuffer;
    }

    public WJ bAd() {
        return net.badlion.clientcommon.util.b.cCf;
    }

    public boolean bAe() {
        return !this.cCM.isEmpty() || !this.cCN.isEmpty() || !this.cCL.isEmpty();
    }

    private /* synthetic */ void c(c c2) {
        if (!this.me(c2.key)) {
            return;
        }
        this.a(c2);
    }

    private static final class b {
        private volatile boolean deleted;

        private b() {
        }

        /* synthetic */ b(k k2) {
            this();
        }
    }

    public static class a {
        private final int width;
        private final int height;

        public a(int n2, int n3) {
            this.width = n2;
            this.height = n3;
        }

        public int getWidth() {
            return this.width;
        }

        public int getHeight() {
            return this.height;
        }
    }

    public static final class d {
        private final int aaS;
        private final a hL;

        public d(int n2, a a2) {
            this.aaS = n2;
            this.hL = a2;
        }

        public int Da() {
            return this.aaS;
        }
    }

    private static class c {
        private final String key;
        private final String domain;
        private final String tg;
        private final boolean tk;
        private final boolean th;
        private final boolean ti;
        private final boolean tj;
        private boolean cCP = false;
        private int cCQ = 0;

        public c(String string, String string2, String string3, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
            this.key = string;
            this.domain = string2;
            this.tg = string3;
            this.tk = bl2;
            this.th = bl3;
            this.ti = bl4;
            this.tj = bl5;
        }

        public void hy(boolean bl2) {
            this.cCP = bl2;
        }

        public int bAf() {
            return this.cCQ++;
        }
    }
}

