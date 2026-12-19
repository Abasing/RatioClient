/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  et
 *  et$a
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class avj {
    private static Class<?> configClass;
    private static final Logger a;
    private static final DateFormat b;
    private static IntBuffer c;
    private static int[] d;

    public static eu a(File file, int n2, int n3, bfw bfw2) {
        return avj.a(file, null, n2, n3, bfw2);
    }

    public static eu a(File file, String string, int n2, int n3, bfw bfw2) {
        return avj.saveScreenshot(file, string, n2, n3, bfw2, true);
    }

    public static eu saveScreenshot(File file, String string, int n2, int n3, bfw bfw2, boolean bl2) {
        try {
            boolean bl3;
            int n4;
            int n5;
            File file2 = new File(file, "screenshots");
            file2.mkdir();
            ave ave2 = ave.A();
            avr avr2 = new avr(ave2);
            int n6 = avr2.e();
            if (Launch.OPTIFINE_LOADED && (Launch.OPTIFINE_VERSION.equals("L5") || Launch.OPTIFINE_VERSION.equals("M5"))) {
                Method method = configClass.getDeclaredMethod("getScreenshotSize", new Class[0]);
                n5 = (Integer)method.invoke(null, new Object[0]);
                n4 = avj.getOptifineGuiScale();
            } else {
                n5 = 1;
                n4 = n6;
            }
            boolean bl4 = bl3 = bqs.i() && n5 > 1;
            if (bl3) {
                avj.setOptifineGuiScale(n6 * n5);
                ave2.frameResize(n2 * n5, n3 * n5);
                bfl.E();
                bfl.m(16640);
                ave2.b().a(true);
                Field field = configClass.getDeclaredField("renderPartialTicks");
                float f2 = ((Float)field.get(null)).floatValue();
                ave2.o.a(f2, System.nanoTime());
            }
            if (bqs.i()) {
                n2 = bfw2.a;
                n3 = bfw2.b;
            }
            int n7 = n2 * n3;
            if (c == null || c.capacity() < n7) {
                c = BufferUtils.createIntBuffer((int)n7);
                d = new int[n7];
            }
            GL11.glPixelStorei((int)3333, (int)1);
            GL11.glPixelStorei((int)3317, (int)1);
            c.clear();
            if (bqs.i()) {
                bfl.i(bfw2.g);
                GL11.glGetTexImage((int)3553, (int)0, (int)32993, (int)33639, (IntBuffer)c);
            } else {
                GL11.glReadPixels((int)0, (int)0, (int)n2, (int)n3, (int)32993, (int)33639, (IntBuffer)c);
            }
            c.get(d);
            bml.a(d, n2, n3);
            BufferedImage bufferedImage = null;
            if (bqs.i()) {
                int n8;
                bufferedImage = new BufferedImage(bfw2.c, bfw2.d, 1);
                for (int i2 = n8 = bfw2.b - bfw2.d; i2 < bfw2.b; ++i2) {
                    for (int i3 = 0; i3 < bfw2.c; ++i3) {
                        bufferedImage.setRGB(i3, i2 - n8, d[i2 * bfw2.a + i3]);
                    }
                }
            } else {
                bufferedImage = new BufferedImage(n2, n3, 1);
                bufferedImage.setRGB(0, 0, n2, n3, d, 0, n2);
            }
            if (bl3) {
                ave2.b().e();
                bfl.F();
                avj.setOptifineGuiScale(n4);
                ave2.frameReset();
            }
            File file3 = string == null ? avj.a(file2) : new File(file2, string);
            ImageIO.write((RenderedImage)bufferedImage, "png", file3);
            fa fa2 = new fa(file3.getName());
            fa2.b().a(new et(et.a.b, file3.getAbsolutePath()));
            fa2.b().d(Boolean.valueOf(true));
            return new fb("screenshot.success", new Object[]{fa2});
        }
        catch (Exception exception) {
            a.warn("Couldn't save screenshot", (Throwable)exception);
            return new fb("screenshot.failure", exception.getMessage());
        }
    }

    public static String getHexString(byte[] byArray) {
        String string = "";
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            string = string + Integer.toString((byArray[i2] & 0xFF) + 256, 16).substring(1);
        }
        return string;
    }

    private static File a(File file) {
        String string = b.format(new Date()).toString();
        int n2 = 1;
        File file2;
        while ((file2 = new File(file, string + (n2 == 1 ? "" : "_" + n2) + ".png")).exists()) {
            ++n2;
        }
        return file2;
    }

    private static int getOptifineGuiScale() {
        Method method = configClass.getDeclaredMethod("getGameSettings", new Class[0]);
        Object object = method.invoke(null, new Object[0]);
        return (Integer)object.getClass().getDeclaredField("aL").get(object);
    }

    private static void setOptifineGuiScale(int n2) {
        Method method = configClass.getDeclaredMethod("getGameSettings", new Class[0]);
        Object object = method.invoke(null, new Object[0]);
        Field field = object.getClass().getDeclaredField("aL");
        field.set(object, n2);
    }

    static {
        if (Launch.OPTIFINE_LOADED) {
            try {
                configClass = Class.forName("Config");
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        a = LogManager.getLogger();
        b = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
    }
}

