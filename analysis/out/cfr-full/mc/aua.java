/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

public class aua {
    private atp b;
    protected Map<String, ate> a = Maps.newHashMap();
    private List<ate> c = Lists.newArrayList();
    private Map<String, Short> d = Maps.newHashMap();

    public aua(atp atp2) {
        this.b = atp2;
        this.b();
    }

    public ate a(Class<? extends ate> clazz, String string) {
        ate ate2;
        block7: {
            ate2 = this.a.get(string);
            if (ate2 != null) {
                return ate2;
            }
            if (this.b != null) {
                try {
                    File file = this.b.a(string);
                    if (file == null || !file.exists()) break block7;
                    try {
                        ate2 = clazz.getConstructor(String.class).newInstance(string);
                    }
                    catch (Exception exception) {
                        throw new RuntimeException("Failed to instantiate " + clazz.toString(), exception);
                    }
                    FileInputStream fileInputStream = new FileInputStream(file);
                    dn cfr_renamed_0 = dx.a(fileInputStream);
                    fileInputStream.close();
                    ate2.a(cfr_renamed_0.m("data"));
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
        if (ate2 != null) {
            this.a.put(string, ate2);
            this.c.add(ate2);
        }
        return ate2;
    }

    public void a(String string, ate ate2) {
        if (this.a.containsKey(string)) {
            this.c.remove(this.a.remove(string));
        }
        this.a.put(string, ate2);
        this.c.add(ate2);
    }

    public void a() {
        for (int i2 = 0; i2 < this.c.size(); ++i2) {
            ate ate2 = this.c.get(i2);
            if (!ate2.d()) continue;
            this.a(ate2);
            ate2.a(false);
        }
    }

    private void a(ate ate2) {
        if (this.b == null) {
            return;
        }
        try {
            File file = this.b.a(ate2.a);
            if (file != null) {
                dn dn2 = new dn();
                ate2.b(dn2);
                cfr_renamed_1 = new dn();
                cfr_renamed_1.a("data", dn2);
                FileOutputStream cfr_renamed_0 = new FileOutputStream(file);
                dx.a(cfr_renamed_1, cfr_renamed_0);
                cfr_renamed_0.close();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void b() {
        try {
            this.d.clear();
            if (this.b == null) {
                return;
            }
            File file = this.b.a("idcounts");
            if (file != null && file.exists()) {
                DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                dn cfr_renamed_0 = dx.a(dataInputStream);
                dataInputStream.close();
                for (String string : cfr_renamed_0.c()) {
                    eb eb2 = cfr_renamed_0.a(string);
                    if (!(eb2 instanceof dz)) continue;
                    dz cfr_renamed_2 = (dz)eb2;
                    String cfr_renamed_4 = string;
                    short cfr_renamed_5 = cfr_renamed_2.e();
                    this.d.put(cfr_renamed_4, cfr_renamed_5);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public int a(String string) {
        Short s2 = this.d.get(string);
        if (s2 == null) {
            s2 = 0;
        } else {
            Short s3 = s2;
            Short s4 = s2 = Short.valueOf((short)(s2 + 1));
        }
        this.d.put(string, s2);
        if (this.b == null) {
            return s2.shortValue();
        }
        try {
            File file = this.b.a("idcounts");
            if (file != null) {
                dn dn2 = new dn();
                for (String string2 : this.d.keySet()) {
                    short s5 = this.d.get(string2);
                    dn2.a(string2, s5);
                }
                DataOutputStream cfr_renamed_0 = new DataOutputStream(new FileOutputStream(file));
                dx.a(dn2, (DataOutput)cfr_renamed_0);
                cfr_renamed_0.close();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return s2.shortValue();
    }
}

