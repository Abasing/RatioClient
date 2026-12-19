/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class avj {
    private static final Logger a = LogManager.getLogger();
    private static final DateFormat b = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
    private static IntBuffer c;
    private static int[] d;

    public static eu a(File file, int n2, int n3, bfw bfw2) {
        return avj.a(file, null, n2, n3, bfw2);
    }

    public static eu a(File file, String string, int n22, int n3, bfw bfw2) {
        try {
            int n22;
            File file2 = new File(file, "screenshots");
            file2.mkdir();
            if (bqs.i()) {
                n22 = bfw2.a;
                n3 = bfw2.b;
            }
            cfr_renamed_1 = n22 * n3;
            if (c == null || c.capacity() < cfr_renamed_1) {
                c = BufferUtils.createIntBuffer((int)cfr_renamed_1);
                d = new int[cfr_renamed_1];
            }
            GL11.glPixelStorei((int)3333, (int)1);
            GL11.glPixelStorei((int)3317, (int)1);
            c.clear();
            if (bqs.i()) {
                bfl.i(bfw2.g);
                GL11.glGetTexImage((int)3553, (int)0, (int)32993, (int)33639, (IntBuffer)c);
            } else {
                GL11.glReadPixels((int)0, (int)0, (int)n22, (int)n3, (int)32993, (int)33639, (IntBuffer)c);
            }
            c.get(d);
            bml.a(d, n22, n3);
            BufferedImage cfr_renamed_0 = null;
            if (bqs.i()) {
                cfr_renamed_0 = new BufferedImage(bfw2.c, bfw2.d, 1);
                for (cfr_renamed_1 = cfr_renamed_1 = bfw2.b - bfw2.d; cfr_renamed_1 < bfw2.b; ++cfr_renamed_1) {
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < bfw2.c; ++cfr_renamed_1) {
                        cfr_renamed_0.setRGB(cfr_renamed_1, cfr_renamed_1 - cfr_renamed_1, d[cfr_renamed_1 * bfw2.a + cfr_renamed_1]);
                    }
                }
            } else {
                cfr_renamed_0 = new BufferedImage(n22, n3, 1);
                cfr_renamed_0.setRGB(0, 0, n22, n3, d, 0, n22);
            }
            File cfr_renamed_2 = string == null ? avj.a(file2) : new File(file2, string);
            ImageIO.write((RenderedImage)cfr_renamed_0, "png", cfr_renamed_2);
            fa cfr_renamed_4 = new fa(cfr_renamed_2.getName());
            cfr_renamed_4.b().a(new et(et.a.b, cfr_renamed_2.getAbsolutePath()));
            cfr_renamed_4.b().d(true);
            return new fb("screenshot.success", cfr_renamed_4);
        }
        catch (Exception exception) {
            a.warn("Couldn't save screenshot", (Throwable)exception);
            return new fb("screenshot.failure", exception.getMessage());
        }
    }

    private static File a(File file) {
        String string = b.format(new Date()).toString();
        int cfr_renamed_0 = 1;
        while ((cfr_renamed_1 = new File(file, string + (cfr_renamed_0 == 1 ? "" : "_" + cfr_renamed_0) + ".png")).exists()) {
            ++cfr_renamed_0;
        }
        return cfr_renamed_1;
    }
}

