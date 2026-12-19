/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bme
extends bly {
    private static final Logger g = LogManager.getLogger();
    protected final jy f;

    public bme(jy jy2) {
        this.f = jy2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void a(bni bni2) throws IOException {
        this.c();
        InputStream cfr_renamed_0 = null;
        try {
            bnh bnh2 = bni2.a(this.f);
            cfr_renamed_0 = bnh2.b();
            BufferedImage cfr_renamed_2 = bml.a(cfr_renamed_0);
            boolean cfr_renamed_4 = false;
            boolean cfr_renamed_5 = false;
            if (bnh2.c()) {
                try {
                    bon bon2 = (bon)bnh2.a("texture");
                    if (bon2 != null) {
                        cfr_renamed_4 = bon2.a();
                        cfr_renamed_5 = bon2.b();
                    }
                }
                catch (RuntimeException runtimeException) {
                    g.warn("Failed reading metadata of: " + this.f, (Throwable)runtimeException);
                }
            }
            bml.a(this.b(), cfr_renamed_2, cfr_renamed_4, cfr_renamed_5);
        }
        finally {
            if (cfr_renamed_0 != null) {
                cfr_renamed_0.close();
            }
        }
    }
}

