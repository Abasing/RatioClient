/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.aQR;
import net.badlion.a.db;
import org.apache.commons.codec.binary.Base64;

public class anr
implements aQR {
    @Override
    public Object ia(String string) {
        try {
            return db.minecraft.Vp().f(new ByteArrayInputStream(Base64.decodeBase64((String)string)));
        }
        catch (IOException iOException) {
            return null;
        }
    }

    @Override
    public Object e(byte[] byArray) {
        try {
            return db.minecraft.Vp().f(new ByteArrayInputStream(byArray));
        }
        catch (IOException iOException) {
            return null;
        }
    }

    @Override
    public Set<String> J(Object object) {
        VN vN2 = (VN)object;
        return vN2.ady();
    }

    @Override
    public Object a(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 10)) {
            return null;
        }
        return vN2.en(string);
    }

    @Override
    public List<Object> b(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 9)) {
            return null;
        }
        VO vO2 = vN2.em(string);
        if (vO2 == null) {
            return null;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (int i2 = 0; i2 < vO2.adA(); ++i2) {
            Object object2 = vO2.da(i2);
            if (object2 == null) {
                object2 = vO2.cZ(i2);
            }
            arrayList.add(object2);
        }
        return arrayList;
    }

    @Override
    public String c(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 8)) {
            return null;
        }
        return vN2.getString(string);
    }

    @Override
    public Integer d(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 3)) {
            return null;
        }
        return vN2.ek(string);
    }

    @Override
    public Long e(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 4)) {
            return null;
        }
        return vN2.getLong(string);
    }

    @Override
    public Double f(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 6)) {
            return null;
        }
        return vN2.getDouble(string);
    }

    @Override
    public Boolean g(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 1)) {
            return null;
        }
        return vN2.getByte(string) == 1;
    }

    @Override
    public byte[] h(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 7)) {
            return null;
        }
        return vN2.getByteArray(string);
    }

    @Override
    public boolean i(Object object, String string) {
        VN vN2 = (VN)object;
        return vN2.ej(string);
    }

    @Override
    public Byte j(Object object, String string) {
        VN vN2 = (VN)object;
        if (!vN2.m(string, 1)) {
            return null;
        }
        return vN2.getByte(string);
    }
}

