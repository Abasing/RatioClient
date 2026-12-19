/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bon
 *  jy
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.io.FileNotFoundException;
import java.io.StreamCorruptedException;
import net.badlion.clientcommon.util.aT;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bme
extends bly {
    private static final Logger g = LogManager.getLogger();
    protected final jy f;

    public bme(jy jy2) {
        this.f = jy2;
    }

    public void a(bni bni2) {
        this.c();
        bnh bnh2 = bni2.getResourceImage(this.f);
        int[] nArray = null;
        int n2 = 0;
        int n3 = 0;
        try {
            aT aT2 = bnh2.readImageData();
            n2 = aT2.getWidth();
            n3 = aT2.getHeight();
            nArray = aT2.bBL();
        }
        catch (FileNotFoundException fileNotFoundException) {
            // empty catch block
        }
        if (nArray == null) {
            throw new StreamCorruptedException();
        }
        boolean bl2 = false;
        boolean bl3 = false;
        if (bnh2.c()) {
            try {
                bon bon2 = (bon)bnh2.a("texture");
                if (bon2 != null) {
                    bl2 = bon2.a();
                    bl3 = bon2.b();
                }
            }
            catch (RuntimeException runtimeException) {
                g.warn("Failed reading metadata of: " + this.f, (Throwable)runtimeException);
            }
        }
        bml.uploadTextureImageAllocate(this.b(), nArray, n2, n3, bl2, bl3);
    }
}

