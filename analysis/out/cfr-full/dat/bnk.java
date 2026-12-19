/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bnw
 *  bny
 *  jy
 */
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.Set;
import net.badlion.clientcommon.util.aT;

public interface bnk {
    public InputStream a(jy var1);

    public boolean b(jy var1);

    public Set<String> c();

    public <T extends bnw> T a(bny var1, String var2);

    public BufferedImage a();

    public String b();

    public InputStream getInputStreamIfExists(jy var1);

    public bgm getBlockDefinitionIfExists(jy var1);

    public bgl getModelBlockIfExists(jy var1);

    public aT getImageDataIfExists(jy var1);
}

