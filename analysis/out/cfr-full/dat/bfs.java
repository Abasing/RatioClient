/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bfm
 */
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;

public class bfs
implements bfm {
    private int[] a;
    private int b;
    private int c;

    public BufferedImage a(BufferedImage bufferedImage) {
        boolean bl2;
        if (bufferedImage == null) {
            return null;
        }
        this.b = 64;
        this.c = 64;
        int n2 = bufferedImage.getWidth();
        int n3 = bufferedImage.getHeight();
        int n4 = 1;
        while (this.b < n2 || this.c < n3) {
            this.b *= 2;
            this.c *= 2;
            n4 *= 2;
        }
        BufferedImage bufferedImage2 = new BufferedImage(this.b, this.c, 2);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.drawImage(bufferedImage, 0, 0, null);
        boolean bl3 = bl2 = bufferedImage.getHeight() == 32 * n4;
        if (bl2) {
            graphics.drawImage(bufferedImage2, 24 * n4, 48 * n4, 20 * n4, 52 * n4, 4 * n4, 16 * n4, 8 * n4, 20 * n4, null);
            graphics.drawImage(bufferedImage2, 28 * n4, 48 * n4, 24 * n4, 52 * n4, 8 * n4, 16 * n4, 12 * n4, 20 * n4, null);
            graphics.drawImage(bufferedImage2, 20 * n4, 52 * n4, 16 * n4, 64 * n4, 8 * n4, 20 * n4, 12 * n4, 32 * n4, null);
            graphics.drawImage(bufferedImage2, 24 * n4, 52 * n4, 20 * n4, 64 * n4, 4 * n4, 20 * n4, 8 * n4, 32 * n4, null);
            graphics.drawImage(bufferedImage2, 28 * n4, 52 * n4, 24 * n4, 64 * n4, 0 * n4, 20 * n4, 4 * n4, 32 * n4, null);
            graphics.drawImage(bufferedImage2, 32 * n4, 52 * n4, 28 * n4, 64 * n4, 12 * n4, 20 * n4, 16 * n4, 32 * n4, null);
            graphics.drawImage(bufferedImage2, 40 * n4, 48 * n4, 36 * n4, 52 * n4, 44 * n4, 16 * n4, 48 * n4, 20 * n4, null);
            graphics.drawImage(bufferedImage2, 44 * n4, 48 * n4, 40 * n4, 52 * n4, 48 * n4, 16 * n4, 52 * n4, 20 * n4, null);
            graphics.drawImage(bufferedImage2, 36 * n4, 52 * n4, 32 * n4, 64 * n4, 48 * n4, 20 * n4, 52 * n4, 32 * n4, null);
            graphics.drawImage(bufferedImage2, 40 * n4, 52 * n4, 36 * n4, 64 * n4, 44 * n4, 20 * n4, 48 * n4, 32 * n4, null);
            graphics.drawImage(bufferedImage2, 44 * n4, 52 * n4, 40 * n4, 64 * n4, 40 * n4, 20 * n4, 44 * n4, 32 * n4, null);
            graphics.drawImage(bufferedImage2, 48 * n4, 52 * n4, 44 * n4, 64 * n4, 52 * n4, 20 * n4, 56 * n4, 32 * n4, null);
        }
        graphics.dispose();
        this.a = ((DataBufferInt)bufferedImage2.getRaster().getDataBuffer()).getData();
        this.b(0, 0, 32 * n4, 16 * n4);
        if (bl2) {
            this.a(32 * n4, 0, 64 * n4, 32 * n4);
        }
        this.b(0, 16 * n4, 64 * n4, 32 * n4);
        this.b(16 * n4, 48 * n4, 48 * n4, 64 * n4);
        return bufferedImage2;
    }

    public void a() {
    }

    private void a(int n2, int n3, int n4, int n5) {
        if (!this.c(n2, n3, n4, n5)) {
            for (int i2 = n2; i2 < n4; ++i2) {
                for (int i3 = n3; i3 < n5; ++i3) {
                    int n6 = i2 + i3 * this.b;
                    this.a[n6] = this.a[n6] & 0xFFFFFF;
                }
            }
        }
    }

    private void b(int n2, int n3, int n4, int n5) {
        for (int i2 = n2; i2 < n4; ++i2) {
            for (int i3 = n3; i3 < n5; ++i3) {
                int n6 = i2 + i3 * this.b;
                this.a[n6] = this.a[n6] | 0xFF000000;
            }
        }
    }

    private boolean c(int n2, int n3, int n4, int n5) {
        for (int i2 = n2; i2 < n4; ++i2) {
            for (int i3 = n3; i3 < n5; ++i3) {
                int n6 = this.a[i2 + i3 * this.b];
                if ((n6 >> 24 & 0xFF) >= 128) continue;
                return true;
            }
        }
        return false;
    }
}

