/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.IntBuffer;
import net.badlion.clientcommon.hooks.o;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class bml {
    private static final Logger c = LogManager.getLogger();
    private static final IntBuffer d = o.ape;
    public static final blz a = new blz(16, 16);
    public static final int[] b = a.e();
    private static final int[] e;

    public static int a() {
        return bfl.y();
    }

    public static void a(int n2) {
        bfl.h(n2);
    }

    public static int a(int n2, BufferedImage bufferedImage) {
        return bml.a(n2, bufferedImage, false, false);
    }

    public static void a(int n2, int[] nArray, int n3, int n4) {
        bml.b(n2);
        bml.a(0, nArray, n3, n4, 0, 0, false, false, false);
    }

    public static int[][] a(int n2, int n3, int[][] nArray) {
        return o.generateMipmapData(n2, n3, nArray);
    }

    private static int a(int n2, int n3, int n4, int n5, boolean bl2) {
        int n6;
        if (!bl2) {
            int n7 = bml.a(n2, n3, n4, n5, 24);
            int n8 = bml.a(n2, n3, n4, n5, 16);
            int n9 = bml.a(n2, n3, n4, n5, 8);
            int n10 = bml.a(n2, n3, n4, n5, 0);
            return n7 << 24 | n8 << 16 | n9 << 8 | n10;
        }
        bml.e[0] = n2;
        bml.e[1] = n3;
        bml.e[2] = n4;
        bml.e[3] = n5;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        for (n6 = 0; n6 < 4; ++n6) {
            if (e[n6] >> 24 == 0) continue;
            f2 += (float)Math.pow((float)(e[n6] >> 24 & 0xFF) / 255.0f, 2.2);
            f3 += (float)Math.pow((float)(e[n6] >> 16 & 0xFF) / 255.0f, 2.2);
            f4 += (float)Math.pow((float)(e[n6] >> 8 & 0xFF) / 255.0f, 2.2);
            f5 += (float)Math.pow((float)(e[n6] >> 0 & 0xFF) / 255.0f, 2.2);
        }
        n6 = (int)(Math.pow(f2 /= 4.0f, 0.45454545454545453) * 255.0);
        int n11 = (int)(Math.pow(f3 /= 4.0f, 0.45454545454545453) * 255.0);
        int n12 = (int)(Math.pow(f4 /= 4.0f, 0.45454545454545453) * 255.0);
        int n13 = (int)(Math.pow(f5 /= 4.0f, 0.45454545454545453) * 255.0);
        if (n6 < 96) {
            n6 = 0;
        }
        return n6 << 24 | n11 << 16 | n12 << 8 | n13;
    }

    private static int a(int n2, int n3, int n4, int n5, int n6) {
        float f2 = (float)Math.pow((float)(n2 >> n6 & 0xFF) / 255.0f, 2.2);
        float f3 = (float)Math.pow((float)(n3 >> n6 & 0xFF) / 255.0f, 2.2);
        float f4 = (float)Math.pow((float)(n4 >> n6 & 0xFF) / 255.0f, 2.2);
        float f5 = (float)Math.pow((float)(n5 >> n6 & 0xFF) / 255.0f, 2.2);
        float f6 = (float)Math.pow((double)(f2 + f3 + f4 + f5) * 0.25, 0.45454545454545453);
        return (int)((double)f6 * 255.0);
    }

    public static void a(int[][] nArray, int n2, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int[] nArray2 = nArray[i2];
            bml.a(i2, nArray2, n2 >> i2, n3 >> i2, n4 >> i2, n5 >> i2, bl2, bl3, nArray.length > 1);
        }
    }

    private static void a(int n2, int[] nArray, int n3, int n4, int n5, int n6, boolean bl2, boolean bl3, boolean bl4) {
        o.uploadTextureSub(n2, nArray, n3, n4, n5, n6, bl2, bl3, bl4);
    }

    public static int a(int n2, BufferedImage bufferedImage, boolean bl2, boolean bl3) {
        bml.a(n2, bufferedImage.getWidth(), bufferedImage.getHeight());
        return bml.a(n2, bufferedImage, 0, 0, bl2, bl3);
    }

    public static int uploadTextureImageAllocate(int n2, int[] nArray, int n3, int n4, boolean bl2, boolean bl3) {
        bml.a(n2, n3, n4);
        return bml.uploadTextureImageSub(n2, nArray, n3, n4, 0, 0, bl2, bl3);
    }

    public static void a(int n2, int n3, int n4) {
        bml.a(n2, 0, n3, n4);
    }

    public static void a(int n2, int n3, int n4, int n5) {
        bml.a(n2);
        bml.b(n2);
        if (n3 >= 0) {
            GL11.glTexParameteri((int)3553, (int)33085, (int)n3);
            GL11.glTexParameterf((int)3553, (int)33082, (float)0.0f);
            GL11.glTexParameterf((int)3553, (int)33083, (float)n3);
            GL11.glTexParameterf((int)3553, (int)34049, (float)0.0f);
        }
        for (int i2 = 0; i2 <= n3; ++i2) {
            GL11.glTexImage2D((int)3553, (int)i2, (int)6408, (int)(n4 >> i2), (int)(n5 >> i2), (int)0, (int)32993, (int)33639, (IntBuffer)null);
        }
    }

    public static int a(int n2, BufferedImage bufferedImage, int n3, int n4, boolean bl2, boolean bl3) {
        bml.b(n2);
        bml.a(bufferedImage, n3, n4, bl2, bl3);
        return n2;
    }

    public static int uploadTextureImageSub(int n2, int[] nArray, int n3, int n4, int n5, int n6, boolean bl2, boolean bl3) {
        bml.b(n2);
        bml.uploadTextureImageSubImpl(nArray, n3, n4, n5, n6, bl2, bl3);
        return n2;
    }

    private static void uploadTextureImageSubImpl(int[] nArray, int n2, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        o.uploadTextureImageSubImpl(nArray, n2, n3, n4, n5, bl2, bl3);
    }

    private static void a(BufferedImage bufferedImage, int n2, int n3, boolean bl2, boolean bl3) {
        o.uploadTextureImageSubImpl(bufferedImage, n2, n3, bl2, bl3);
    }

    private static void a(boolean bl2) {
        if (bl2) {
            GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
        } else {
            GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
        }
    }

    private static void b(boolean bl2) {
        bml.a(bl2, false);
    }

    private static void a(boolean bl2, boolean bl3) {
        if (bl2) {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl3 ? 9987 : 9729));
            GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl3 ? 9986 : 9728));
            GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        }
    }

    private static void a(int[] nArray, int n2) {
        bml.b(nArray, 0, n2);
    }

    private static void b(int[] nArray, int n2, int n3) {
        int[] nArray2 = nArray;
        if (ave.A().t.e) {
            nArray2 = bml.a(nArray);
        }
        d.clear();
        d.put(nArray2, n2, n3);
        d.position(0).limit(n3);
    }

    static void b(int n2) {
        bfl.i(n2);
    }

    public static int[] a(bni bni2, jy jy2) {
        return bni2.getResourceImage(jy2).readImageData().bBL();
    }

    public static BufferedImage a(InputStream inputStream) {
        return o.readBufferedImage(inputStream);
    }

    public static int[] a(int[] nArray) {
        int[] nArray2 = new int[nArray.length];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray2[i2] = bml.c(nArray[i2]);
        }
        return nArray2;
    }

    public static int c(int n2) {
        int n3 = n2 >> 24 & 0xFF;
        int n4 = n2 >> 16 & 0xFF;
        int n5 = n2 >> 8 & 0xFF;
        int n6 = n2 & 0xFF;
        int n7 = (n4 * 30 + n5 * 59 + n6 * 11) / 100;
        int n8 = (n4 * 30 + n5 * 70) / 100;
        int n9 = (n4 * 30 + n6 * 70) / 100;
        return n3 << 24 | n7 << 16 | n8 << 8 | n9;
    }

    public static void a(int[] nArray, int n2, int n3) {
        int[] nArray2 = new int[n2];
        int n4 = n3 / 2;
        for (int i2 = 0; i2 < n4; ++i2) {
            System.arraycopy(nArray, i2 * n2, nArray2, 0, n2);
            System.arraycopy(nArray, (n3 - 1 - i2) * n2, nArray, i2 * n2, n2);
            System.arraycopy(nArray2, 0, nArray, (n3 - 1 - i2) * n2, n2);
        }
    }

    static {
        int n2 = -16777216;
        int n3 = -524040;
        int[] nArray = new int[]{-524040, -524040, -524040, -524040, -524040, -524040, -524040, -524040};
        int[] nArray2 = new int[]{-16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216};
        int n4 = nArray.length;
        for (int i2 = 0; i2 < 16; ++i2) {
            System.arraycopy(i2 < n4 ? nArray : nArray2, 0, b, 16 * i2, n4);
            System.arraycopy(i2 < n4 ? nArray2 : nArray, 0, b, 16 * i2 + n4, n4);
        }
        a.d();
        e = new int[4];
    }
}

