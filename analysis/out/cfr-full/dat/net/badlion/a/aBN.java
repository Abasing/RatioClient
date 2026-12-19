/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.aBo;

public class aBn
implements aBo {
    private final BufferedImage cqj;

    public aBn(BufferedImage bufferedImage) {
        this.cqj = bufferedImage;
    }

    @Override
    public int getWidth() {
        return this.cqj.getWidth();
    }

    @Override
    public int getHeight() {
        return this.cqj.getHeight();
    }

    @Override
    public int bN(int n2, int n3) {
        return this.cqj.getRGB(n2, n3);
    }

    @Override
    public void cleanUp() {
    }
}

