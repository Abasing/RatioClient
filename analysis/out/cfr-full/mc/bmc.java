/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bmc
extends bly {
    private static final Logger f = LogManager.getLogger();
    private final jy g;
    private final List<String> h;
    private final List<zd> i;

    public bmc(jy jy2, List<String> list, List<zd> list2) {
        this.g = jy2;
        this.h = list;
        this.i = list2;
    }

    @Override
    public void a(bni bni2) throws IOException {
        this.c();
        try {
            BufferedImage bufferedImage = bml.a(bni2.a(this.g).b());
            int cfr_renamed_0 = bufferedImage.getType();
            if (cfr_renamed_0 == 0) {
                cfr_renamed_0 = 6;
            }
            bufferedImage2 = new BufferedImage(bufferedImage.getWidth(), bufferedImage.getHeight(), cfr_renamed_0);
            Graphics cfr_renamed_2 = bufferedImage2.getGraphics();
            cfr_renamed_2.drawImage(bufferedImage, 0, 0, null);
            for (int i2 = 0; i2 < 17 && i2 < this.h.size() && i2 < this.i.size(); ++i2) {
                BufferedImage bufferedImage2;
                String string = this.h.get(i2);
                arn cfr_renamed_4 = this.i.get(i2).e();
                if (string == null || (cfr_renamed_1 = bml.a(cfr_renamed_1 = bni2.a(new jy(string)).b())).getWidth() != bufferedImage2.getWidth() || cfr_renamed_1.getHeight() != bufferedImage2.getHeight() || cfr_renamed_1.getType() != 6) continue;
                for (int i3 = 0; i3 < cfr_renamed_1.getHeight(); ++i3) {
                    for (cfr_renamed_1 = 0; cfr_renamed_1 < cfr_renamed_1.getWidth(); ++cfr_renamed_1) {
                        cfr_renamed_1 = cfr_renamed_1.getRGB(cfr_renamed_1, i3);
                        if ((cfr_renamed_1 & 0xFF000000) == 0) continue;
                        cfr_renamed_1 = (cfr_renamed_1 & 0xFF0000) << 8 & 0xFF000000;
                        cfr_renamed_1 = bufferedImage.getRGB(cfr_renamed_1, i3);
                        cfr_renamed_1 = ns.d(cfr_renamed_1, cfr_renamed_4.L) & 0xFFFFFF;
                        cfr_renamed_1.setRGB(cfr_renamed_1, i3, cfr_renamed_1 | cfr_renamed_1);
                    }
                }
                bufferedImage2.getGraphics().drawImage(cfr_renamed_1, 0, 0, null);
            }
        }
        catch (IOException iOException) {
            f.error("Couldn't load layered image", (Throwable)iOException);
            return;
        }
        bml.a(this.b(), bufferedImage2);
    }
}

