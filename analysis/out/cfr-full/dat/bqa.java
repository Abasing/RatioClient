/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  bpy
 *  com.google.common.collect.Maps
 *  dd
 *  jy
 */
import com.google.common.collect.Maps;
import java.util.Map;

public class bqa
extends dd<jy, bpy> {
    public Map<jy, bpy> a;

    protected Map<jy, bpy> b() {
        this.a = Maps.newHashMap();
        return this.a;
    }

    public void a(bpy bpy2) {
        this.a(bpy2.c(), bpy2);
    }

    public void a() {
        this.a.clear();
    }
}

