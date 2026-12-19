/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import javax.imageio.ImageIO;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class bml {
    private static final Logger c = LogManager.getLogger();
    private static final IntBuffer d = avd.f(0x400000);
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
        int[][] nArrayArray = new int[n2 + 1][];
        nArrayArray[0] = nArray[0];
        if (n2 > 0) {
            int n4;
            boolean bl2 = false;
            for (n4 = 0; n4 < nArray.length; ++n4) {
                if (nArray[0][n4] >> 24 != 0) continue;
                bl2 = true;
                break;
            }
            for (n4 = 1; n4 <= n2; ++n4) {
                int[] nArray2;
                if (nArray[n4] != null) {
                    nArrayArray[n4] = nArray[n4];
                    continue;
                }
                int[] nArray3 = nArrayArray[n4 - 1];
                nArray2 = new int[nArray3.length >> 2];
                int cfr_renamed_0 = n3 >> n4;
                int cfr_renamed_2 = nArray2.length / cfr_renamed_0;
                int cfr_renamed_4 = cfr_renamed_0 << 1;
                for (int i2 = 0; i2 < cfr_renamed_0; ++i2) {
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_2; ++cfr_renamed_1) {
                        cfr_renamed_1 = 2 * (i2 + cfr_renamed_1 * cfr_renamed_4);
                        nArray2[i2 + cfr_renamed_1 * cfr_renamed_0] = bml.a(nArray3[cfr_renamed_1 + 0], nArray3[cfr_renamed_1 + 1], nArray3[cfr_renamed_1 + 0 + cfr_renamed_4], nArray3[cfr_renamed_1 + 1 + cfr_renamed_4], bl2);
                    }
                }
                nArrayArray[n4] = nArray2;
            }
        }
        return nArrayArray;
    }

    private static int a(int n22, int n3, int n4, int n5, boolean bl2) {
        int n22;
        if (!bl2) {
            int n6 = bml.a(n22, n3, n4, n5, 24);
            cfr_renamed_1 = bml.a(n22, n3, n4, n5, 16);
            cfr_renamed_1 = bml.a(n22, n3, n4, n5, 8);
            cfr_renamed_1 = bml.a(n22, n3, n4, n5, 0);
            return n6 << 24 | cfr_renamed_1 << 16 | cfr_renamed_1 << 8 | cfr_renamed_1;
        }
        bml.e[0] = n22;
        bml.e[1] = n3;
        bml.e[2] = n4;
        bml.e[3] = n5;
        float cfr_renamed_0 = 0.0f;
        float cfr_renamed_2 = 0.0f;
        float cfr_renamed_4 = 0.0f;
        float cfr_renamed_5 = 0.0f;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 4; ++cfr_renamed_1) {
            if (e[cfr_renamed_1] >> 24 == 0) continue;
            cfr_renamed_0 += (float)Math.pow((float)(e[cfr_renamed_1] >> 24 & 0xFF) / 255.0f, 2.2);
            cfr_renamed_2 += (float)Math.pow((float)(e[cfr_renamed_1] >> 16 & 0xFF) / 255.0f, 2.2);
            cfr_renamed_4 += (float)Math.pow((float)(e[cfr_renamed_1] >> 8 & 0xFF) / 255.0f, 2.2);
            cfr_renamed_5 += (float)Math.pow((float)(e[cfr_renamed_1] >> 0 & 0xFF) / 255.0f, 2.2);
        }
        cfr_renamed_1 = (int)(Math.pow(cfr_renamed_0 /= 4.0f, 0.45454545454545453) * 255.0);
        cfr_renamed_1 = (int)(Math.pow(cfr_renamed_2 /= 4.0f, 0.45454545454545453) * 255.0);
        cfr_renamed_1 = (int)(Math.pow(cfr_renamed_4 /= 4.0f, 0.45454545454545453) * 255.0);
        cfr_renamed_1 = (int)(Math.pow(cfr_renamed_5 /= 4.0f, 0.45454545454545453) * 255.0);
        if (cfr_renamed_1 < 96) {
            cfr_renamed_1 = 0;
        }
        return cfr_renamed_1 << 24 | cfr_renamed_1 << 16 | cfr_renamed_1 << 8 | cfr_renamed_1;
    }

    private static int a(int n2, int n3, int n4, int n5, int n6) {
        float f2 = (float)Math.pow((float)(n2 >> n6 & 0xFF) / 255.0f, 2.2);
        cfr_renamed_1 = (float)Math.pow((float)(n3 >> n6 & 0xFF) / 255.0f, 2.2);
        cfr_renamed_1 = (float)Math.pow((float)(n4 >> n6 & 0xFF) / 255.0f, 2.2);
        cfr_renamed_1 = (float)Math.pow((float)(n5 >> n6 & 0xFF) / 255.0f, 2.2);
        cfr_renamed_1 = (float)Math.pow((double)(f2 + cfr_renamed_1 + cfr_renamed_1 + cfr_renamed_1) * 0.25, 0.45454545454545453);
        return (int)((double)cfr_renamed_1 * 255.0);
    }

    public static void a(int[][] nArray, int n2, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int[] nArray2 = nArray[i2];
            bml.a(i2, nArray2, n2 >> i2, n3 >> i2, n4 >> i2, n5 >> i2, bl2, bl3, nArray.length > 1);
        }
    }

    private static void a(int n2, int[] nArray, int n3, int n4, int n5, int n6, boolean bl2, boolean bl3, boolean bl4) {
        int n7 = 0x400000 / n3;
        bml.a(bl2, bl4);
        bml.a(bl3);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n3 * n4; cfr_renamed_1 += n3 * cfr_renamed_1) {
            cfr_renamed_1 = cfr_renamed_1 / n3;
            cfr_renamed_1 = Math.min(n7, n4 - cfr_renamed_1);
            cfr_renamed_1 = n3 * cfr_renamed_1;
            bml.b(nArray, cfr_renamed_1, cfr_renamed_1);
            GL11.glTexSubImage2D((int)3553, (int)n2, (int)n5, (int)(n6 + cfr_renamed_1), (int)n3, (int)cfr_renamed_1, (int)32993, (int)33639, (IntBuffer)d);
        }
    }

    public static int a(int n2, BufferedImage bufferedImage, boolean bl2, boolean bl3) {
        bml.a(n2, bufferedImage.getWidth(), bufferedImage.getHeight());
        return bml.a(n2, bufferedImage, 0, 0, bl2, bl3);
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
        for (cfr_renamed_1 = 0; cfr_renamed_1 <= n3; ++cfr_renamed_1) {
            GL11.glTexImage2D((int)3553, (int)cfr_renamed_1, (int)6408, (int)(n4 >> cfr_renamed_1), (int)(n5 >> cfr_renamed_1), (int)0, (int)32993, (int)33639, (IntBuffer)null);
        }
    }

    public static int a(int n2, BufferedImage bufferedImage, int n3, int n4, boolean bl2, boolean bl3) {
        bml.b(n2);
        bml.a(bufferedImage, n3, n4, bl2, bl3);
        return n2;
    }

    private static void a(BufferedImage bufferedImage, int n2, int n3, boolean bl2, boolean bl3) {
        int n4 = bufferedImage.getWidth();
        cfr_renamed_1 = bufferedImage.getHeight();
        cfr_renamed_1 = 0x400000 / n4;
        int[] cfr_renamed_0 = new int[cfr_renamed_1 * n4];
        bml.b(bl2);
        bml.a(bl3);
        for (cfr_renamed_1 = 0; cfr_renamed_1 < n4 * cfr_renamed_1; cfr_renamed_1 += n4 * cfr_renamed_1) {
            cfr_renamed_1 = cfr_renamed_1 / n4;
            cfr_renamed_1 = Math.min(cfr_renamed_1, cfr_renamed_1 - cfr_renamed_1);
            cfr_renamed_1 = n4 * cfr_renamed_1;
            bufferedImage.getRGB(0, cfr_renamed_1, n4, cfr_renamed_1, cfr_renamed_0, 0, n4);
            bml.a(cfr_renamed_0, cfr_renamed_1);
            GL11.glTexSubImage2D((int)3553, (int)0, (int)n2, (int)(n3 + cfr_renamed_1), (int)n4, (int)cfr_renamed_1, (int)32993, (int)33639, (IntBuffer)d);
        }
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

    public static int[] a(bni bni2, jy jy2) throws IOException {
        BufferedImage bufferedImage = bml.a(bni2.a(jy2).b());
        int cfr_renamed_0 = bufferedImage.getWidth();
        int cfr_renamed_2 = bufferedImage.getHeight();
        int[] cfr_renamed_4 = new int[cfr_renamed_0 * cfr_renamed_2];
        bufferedImage.getRGB(0, 0, cfr_renamed_0, cfr_renamed_2, cfr_renamed_4, 0, cfr_renamed_0);
        return cfr_renamed_4;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static BufferedImage a(InputStream inputStream) throws IOException {
        try {
            BufferedImage bufferedImage = ImageIO.read(inputStream);
            return bufferedImage;
        }
        finally {
            IOUtils.closeQuietly((InputStream)inputStream);
        }
    }

    public static int[] a(int[] nArray) {
        int[] nArray2;
        nArray2 = new int[nArray.length];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray2[i2] = bml.c(nArray[i2]);
        }
        return nArray2;
    }

    public static int c(int n2) {
        cfr_renamed_1 = n2 >> 24 & 0xFF;
        cfr_renamed_1 = n2 >> 16 & 0xFF;
        cfr_renamed_1 = n2 >> 8 & 0xFF;
        cfr_renamed_1 = n2 & 0xFF;
        cfr_renamed_1 = (cfr_renamed_1 * 30 + cfr_renamed_1 * 59 + cfr_renamed_1 * 11) / 100;
        cfr_renamed_1 = (cfr_renamed_1 * 30 + cfr_renamed_1 * 70) / 100;
        cfr_renamed_1 = (cfr_renamed_1 * 30 + cfr_renamed_1 * 70) / 100;
        return cfr_renamed_1 << 24 | cfr_renamed_1 << 16 | cfr_renamed_1 << 8 | cfr_renamed_1;
    }

    public static void a(int[] nArray, int n2, int n3) {
        int[] nArray2 = new int[n2];
        int cfr_renamed_0 = n3 / 2;
        for (int i2 = 0; i2 < cfr_renamed_0; ++i2) {
            System.arraycopy(nArray, i2 * n2, nArray2, 0, n2);
            System.arraycopy(nArray, (n3 - 1 - i2) * n2, nArray, i2 * n2, n2);
            System.arraycopy(nArray2, 0, nArray, (n3 - 1 - i2) * n2, n2);
        }
    }

    static {
        int n2 = -16777216;
        cfr_renamed_1 = -524040;
        int[] cfr_renamed_0 = new int[]{-524040, -524040, -524040, -524040, -524040, -524040, -524040, -524040};
        int[] cfr_renamed_2 = new int[]{-16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216, -16777216};
        cfr_renamed_1 = cfr_renamed_0.length;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < 16; ++cfr_renamed_1) {
            System.arraycopy(cfr_renamed_1 < cfr_renamed_1 ? cfr_renamed_0 : cfr_renamed_2, 0, b, 16 * cfr_renamed_1, cfr_renamed_1);
            System.arraycopy(cfr_renamed_1 < cfr_renamed_1 ? cfr_renamed_2 : cfr_renamed_0, 0, b, 16 * cfr_renamed_1 + cfr_renamed_1, cfr_renamed_1);
        }
        a.d();
        e = new int[4];
    }
}

