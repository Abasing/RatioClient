/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.util;

import java.awt.Rectangle;
import java.nio.ByteBuffer;
import net.badlion.a.IP;
import net.badlion.a.db;
import org.lwjgl.opengl.GL11;

public class G {
    public static void a(Rectangle[] rectangleArray, ByteBuffer byteBuffer, int n2, int n3, IP iP2) {
        int n4 = iP2.Da();
        if (n4 == -1) {
            return;
        }
        int n5 = iP2.getWidth();
        int n6 = iP2.getHeight();
        db.iW.cw(n4);
        if (n5 != n2 || n6 != n3) {
            GL11.glPixelStorei((int)3315, (int)0);
            GL11.glPixelStorei((int)3316, (int)0);
            GL11.glPixelStorei((int)3314, (int)0);
            n5 = n2;
            n6 = n3;
            iP2.setWidth(n2);
            iP2.setHeight(n3);
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n5, (int)n6, (int)0, (int)32993, (int)33639, (ByteBuffer)byteBuffer);
        } else {
            GL11.glPixelStorei((int)3314, (int)n2);
            for (Rectangle rectangle : rectangleArray) {
                GL11.glPixelStorei((int)3315, (int)rectangle.y);
                GL11.glPixelStorei((int)3316, (int)rectangle.x);
                GL11.glTexSubImage2D((int)3553, (int)0, (int)rectangle.x, (int)rectangle.y, (int)rectangle.width, (int)rectangle.height, (int)32993, (int)33639, (ByteBuffer)byteBuffer);
            }
            GL11.glPixelStorei((int)3315, (int)0);
            GL11.glPixelStorei((int)3316, (int)0);
            GL11.glPixelStorei((int)3314, (int)0);
        }
        db.iW.cw(0);
    }
}

