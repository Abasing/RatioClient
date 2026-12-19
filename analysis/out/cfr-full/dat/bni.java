/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jy
 */
import java.io.InputStream;
import java.util.List;
import java.util.Set;

public interface bni {
    public Set<String> a();

    public bnh a(jy var1);

    public List<bnh> b(jy var1);

    public bnh getResourceImage(jy var1);

    public bnh getResourceIfExists(jy var1);

    public InputStream openStreamIfExists(jy var1);

    public List<InputStream> getAllStreams(jy var1);

    public List<bgm> getAllBlockDefinitions(jy var1);

    public bgl getModelBlock(jy var1);
}

