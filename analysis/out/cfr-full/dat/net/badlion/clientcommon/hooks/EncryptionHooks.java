/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.hooks;

import java.nio.ByteBuffer;
import net.badlion.a.aBP;
import net.badlion.clientcommon.redirect.GLTweaker;

@aBP
public class EncryptionHooks {
    @aBP
    public static byte[] hookDecryptedLoadClass(String string, ByteBuffer byteBuffer) {
        if (string != null && !string.equals("net/badlion/client/redirect/RenderThread")) {
            return GLTweaker.hookClass(byteBuffer, null);
        }
        byte[] byArray = new byte[byteBuffer.limit()];
        byteBuffer.get(byArray);
        return byArray;
    }
}

