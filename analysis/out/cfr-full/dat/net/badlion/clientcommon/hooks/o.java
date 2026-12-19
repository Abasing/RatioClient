/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.hooks;

import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.WritableRaster;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import javax.imageio.ImageIO;
import net.badlion.a.aBO;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

@aBO
public class o {
    private static final Logger LOGGER = LogManager.getLogger(o.class);
    public static IntBuffer ape = ByteBuffer.allocateDirect(0x1000000).order(ByteOrder.nativeOrder()).asIntBuffer();

    public static int[][] generateMipmapData(int n2, int n3, int[][] nArray) {
        int[][] nArrayArray = new int[n2 + 1][];
        nArrayArray[0] = nArray[0];
        if (n2 > 0) {
            for (int i2 = 1; i2 <= n2; ++i2) {
                if (nArray[i2] != null) {
                    nArrayArray[i2] = nArray[i2];
                    continue;
                }
                int[] nArray2 = nArrayArray[i2 - 1];
                int[] nArray3 = new int[nArray2.length >> 2];
                int n4 = n3 >> i2;
                int n5 = nArray3.length / n4;
                int n6 = n4 << 1;
                for (int i3 = 0; i3 < n4; ++i3) {
                    for (int i4 = 0; i4 < n5; ++i4) {
                        int n7 = 2 * (i3 + i4 * n6);
                        nArray3[i3 + i4 * n4] = o.blendLinear(nArray2[n7], nArray2[n7 + 1], nArray2[n7 + n6], nArray2[n7 + n6 + 1]);
                    }
                }
                nArrayArray[i2] = nArray3;
            }
        }
        return nArrayArray;
    }

    private static int blendLinear(int n2, int n3, int n4, int n5) {
        return o.blendColors(o.blendColors(n2, n3), o.blendColors(n4, n5));
    }

    private static int blendColors(int n2, int n3) {
        int n4 = n2 >>> 24 & 0xFF;
        int n5 = n3 >>> 24 & 0xFF;
        int n6 = n4 + n5 >>> 1;
        if (n4 == 0 && n5 == 0) {
            n4 = 1;
            n5 = 1;
        } else {
            if (n4 == 0) {
                n6 >>>= 1;
            }
            if (n5 == 0) {
                n6 >>>= 1;
            }
        }
        int n7 = (n2 >>> 16 & 0xFF) * n4;
        int n8 = (n2 >>> 8 & 0xFF) * n4;
        int n9 = (n2 & 0xFF) * n4;
        int n10 = (n3 >>> 16 & 0xFF) * n5;
        int n11 = (n3 >>> 8 & 0xFF) * n5;
        int n12 = (n3 & 0xFF) * n5;
        int n13 = n4 + n5;
        int n14 = (n7 + n10) / n13;
        int n15 = (n8 + n11) / n13;
        int n16 = (n9 + n12) / n13;
        return n6 << 24 | n14 << 16 | n15 << 8 | n16;
    }

    public static void uploadTextureSub(int n2, int[] nArray, int n3, int n4, int n5, int n6, boolean bl2, boolean bl3, boolean bl4) {
        if (nArray == null) {
            LOGGER.warn("Tried to load empty sub texture buffer!");
            return;
        }
        IntBuffer intBuffer = ape;
        if (nArray.length > intBuffer.limit()) {
            ape = intBuffer = ByteBuffer.allocateDirect(nArray.length * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        }
        intBuffer.clear();
        o.setTextureBlurMipmap(bl2, bl4);
        o.setTextureClamped(bl3);
        intBuffer.put(nArray);
        intBuffer.flip();
        GL11.glTexSubImage2D((int)3553, (int)n2, (int)n5, (int)n6, (int)n3, (int)n4, (int)32993, (int)33639, (IntBuffer)intBuffer);
        intBuffer.clear();
    }

    public static void uploadTextureImageSubImpl(BufferedImage bufferedImage, int n2, int n3, boolean bl2, boolean bl3) {
        IntBuffer intBuffer = ape;
        if (intBuffer.limit() < bufferedImage.getWidth() * bufferedImage.getHeight()) {
            intBuffer = ByteBuffer.allocateDirect(bufferedImage.getWidth() * bufferedImage.getHeight() * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        }
        intBuffer.clear();
        o.setTextureBlurred(bl2);
        o.setTextureClamped(bl3);
        int n4 = bufferedImage.getWidth();
        int n5 = bufferedImage.getHeight();
        if (!o.extractPixelsDirect(bufferedImage, intBuffer)) {
            Object[] objectArray;
            WritableRaster writableRaster = bufferedImage.getRaster();
            ColorModel colorModel = bufferedImage.getColorModel();
            int n6 = 0;
            int n7 = writableRaster.getNumBands();
            int n8 = writableRaster.getDataBuffer().getDataType();
            switch (n8) {
                case 0: {
                    objectArray = new byte[n7];
                    break;
                }
                case 1: {
                    objectArray = new short[n7];
                    break;
                }
                case 3: {
                    objectArray = new int[n7];
                    break;
                }
                case 4: {
                    objectArray = new float[n7];
                    break;
                }
                case 5: {
                    objectArray = new double[n7];
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Unknown data buffer type: " + n8);
                }
            }
            int n9 = 0;
            while (n9 < n5) {
                int n10 = n6;
                for (int i2 = 0; i2 < n4; ++i2) {
                    intBuffer.put(n10++, colorModel.getRGB(writableRaster.getDataElements(i2, n9, objectArray)));
                }
                ++n9;
                n6 += n4;
            }
        }
        intBuffer.flip();
        GL11.glTexSubImage2D((int)3553, (int)0, (int)n2, (int)n3, (int)n4, (int)n5, (int)32993, (int)33639, (IntBuffer)intBuffer);
        intBuffer.clear();
    }

    public static void uploadTextureImageSubImpl(int[] nArray, int n2, int n3, int n4, int n5, boolean bl2, boolean bl3) {
        IntBuffer intBuffer = ape;
        if (intBuffer.limit() < nArray.length) {
            intBuffer = ByteBuffer.allocateDirect(nArray.length * 4).order(ByteOrder.nativeOrder()).asIntBuffer();
        }
        intBuffer.clear();
        o.setTextureBlurred(bl2);
        o.setTextureClamped(bl3);
        intBuffer.put(nArray);
        intBuffer.flip();
        GL11.glTexSubImage2D((int)3553, (int)0, (int)n4, (int)n5, (int)n2, (int)n3, (int)32993, (int)33639, (IntBuffer)intBuffer);
        intBuffer.clear();
    }

    public static BufferedImage readBufferedImage(InputStream inputStream) {
        BufferedImage bufferedImage;
        try {
            bufferedImage = ImageIO.read(inputStream);
        }
        finally {
            IOUtils.closeQuietly((InputStream)inputStream);
        }
        return bufferedImage;
    }

    public static BufferedImage copyImage(BufferedImage bufferedImage) {
        ColorModel colorModel = bufferedImage.getColorModel();
        boolean bl2 = colorModel.isAlphaPremultiplied();
        WritableRaster writableRaster = bufferedImage.copyData(null);
        return new BufferedImage(colorModel, writableRaster, bl2, null);
    }

    public static int[] getPixelData(BufferedImage bufferedImage) {
        DataBuffer dataBuffer = bufferedImage.getRaster().getDataBuffer();
        if (dataBuffer instanceof DataBufferInt) {
            return ((DataBufferInt)dataBuffer).getData();
        }
        switch (bufferedImage.getType()) {
            case 5: 
            case 6: {
                return o.extractBytePixels(((DataBufferByte)dataBuffer).getData(), bufferedImage.getWidth(), bufferedImage.getHeight(), bufferedImage.getColorModel().hasAlpha());
            }
        }
        int n2 = bufferedImage.getWidth();
        int n3 = bufferedImage.getHeight();
        int[] nArray = new int[n2 * n3];
        bufferedImage.getRGB(0, 0, n2, n3, nArray, 0, n2);
        return nArray;
    }

    private static void setTextureClamped(boolean bl2) {
        int n2 = bl2 ? 10496 : 10497;
        GL11.glTexParameteri((int)3553, (int)10242, (int)n2);
        GL11.glTexParameteri((int)3553, (int)10243, (int)n2);
    }

    private static void setTextureBlurred(boolean bl2) {
        o.setTextureBlurMipmap(bl2, false);
    }

    private static void setTextureBlurMipmap(boolean bl2, boolean bl3) {
        if (bl2) {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl3 ? 9987 : 9729));
            GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl3 ? 9986 : 9728));
            GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        }
    }

    private static boolean extractPixelsDirect(BufferedImage bufferedImage, IntBuffer intBuffer) {
        DataBuffer dataBuffer = bufferedImage.getRaster().getDataBuffer();
        if (dataBuffer instanceof DataBufferInt) {
            int n2 = intBuffer.position();
            intBuffer.put(((DataBufferInt)dataBuffer).getData());
            intBuffer.position(n2);
            return true;
        }
        switch (bufferedImage.getType()) {
            case 5: 
            case 6: {
                o.extractBytePixels(intBuffer, ((DataBufferByte)dataBuffer).getData(), bufferedImage.getWidth(), bufferedImage.getColorModel().hasAlpha());
                return true;
            }
        }
        return false;
    }

    private static void extractBytePixels(IntBuffer intBuffer, byte[] byArray, int n2, boolean bl2) {
        if (bl2) {
            o.readAlphaImageARGB(intBuffer, byArray, n2);
        } else {
            o.readNonAlphaImage(intBuffer, byArray, n2);
        }
    }

    private static void readAlphaImageARGB(IntBuffer intBuffer, byte[] byArray, int n2) {
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = byArray.length;
        while (n3 + 3 < n6) {
            intBuffer.put(n4 * n2 + n5, (byArray[n3] & 0xFF) << 24 | byArray[n3 + 1] & 0xFF | (byArray[n3 + 2] & 0xFF) << 8 | (byArray[n3 + 3] & 0xFF) << 16);
            if (++n5 == n2) {
                n5 = 0;
                ++n4;
            }
            n3 += 4;
        }
    }

    private static void readNonAlphaImage(IntBuffer intBuffer, byte[] byArray, int n2) {
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = byArray.length;
        while (n3 + 2 < n6) {
            intBuffer.put(n4 * n2 + n5, 0xFF000000 | byArray[n3] & 0xFF | (byArray[n3 + 1] & 0xFF) << 8 | (byArray[n3 + 2] & 0xFF) << 16);
            if (++n5 == n2) {
                n5 = 0;
                ++n4;
            }
            n3 += 3;
        }
    }

    private static int[] extractBytePixels(byte[] byArray, int n2, int n3, boolean bl2) {
        int[] nArray = new int[n2 * n3];
        if (bl2) {
            o.readAlphaImageARGB(nArray, byArray, n2);
        } else {
            o.readNonAlphaImage(nArray, byArray, n2);
        }
        return nArray;
    }

    private static void readAlphaImageARGB(int[] nArray, byte[] byArray, int n2) {
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = byArray.length;
        while (n3 + 3 < n6) {
            nArray[n4 * n2 + n5] = (byArray[n3] & 0xFF) << 24 | byArray[n3 + 1] & 0xFF | (byArray[n3 + 2] & 0xFF) << 8 | (byArray[n3 + 3] & 0xFF) << 16;
            if (++n5 == n2) {
                n5 = 0;
                ++n4;
            }
            n3 += 4;
        }
    }

    private static void readNonAlphaImage(int[] nArray, byte[] byArray, int n2) {
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = byArray.length;
        while (n3 + 2 < n6) {
            nArray[n4 * n2 + n5] = 0xFF000000 | byArray[n3] & 0xFF | (byArray[n3 + 1] & 0xFF) << 8 | (byArray[n3 + 2] & 0xFF) << 16;
            if (++n5 == n2) {
                n5 = 0;
                ++n4;
            }
            n3 += 3;
        }
    }

    public static void setDataBuffer(IntBuffer intBuffer) {
        ape = intBuffer;
    }
}

