/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.InstanceCreator
 */
package net.badlion.a;

import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;
import net.badlion.a.adl;

public class adg
implements InstanceCreator<adl> {
    public adl c(Type type) {
        return new adl();
    }

    public /* synthetic */ Object createInstance(Type type) {
        return this.c(type);
    }
}

