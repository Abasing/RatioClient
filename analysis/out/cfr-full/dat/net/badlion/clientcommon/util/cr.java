/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL12
 *  org.lwjgl.opengl.GL43
 */
package net.badlion.clientcommon.util;

import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL43;

public class cr {
    int aAT;
    int size;
    int width;
    int height;

    public cr(int n2, int n3, int n4) {
        this.size = n2;
        this.width = n3;
        this.height = n4;
        this.aAT = GL11.glGenTextures();
        GL11.glBindTexture((int)35866, (int)this.aAT);
        GL11.glTexParameteri((int)35866, (int)10241, (int)9728);
        GL11.glTexParameteri((int)35866, (int)10240, (int)9728);
        GL11.glTexParameterf((int)35866, (int)33082, (float)0.0f);
        GL11.glTexParameterf((int)35866, (int)34049, (float)0.0f);
        GL11.glTexParameteri((int)35866, (int)33085, (int)0);
        GL12.glTexImage3D((int)35866, (int)0, (int)32856, (int)n3, (int)n4, (int)n2, (int)0, (int)32993, (int)5121, (ByteBuffer)null);
        GL11.glBindTexture((int)35866, (int)0);
    }

    public void ce(int n2, int n3) {
        GL43.glCopyImageSubData((int)n2, (int)3553, (int)0, (int)0, (int)0, (int)0, (int)this.aAT, (int)35866, (int)0, (int)0, (int)0, (int)n3, (int)this.width, (int)this.height, (int)1);
    }

    public void bind() {
        GL11.glBindTexture((int)35866, (int)this.aAT);
    }

    public int getSize() {
        return this.size;
    }
}

