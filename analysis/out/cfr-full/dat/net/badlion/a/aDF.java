/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.InstanceCreator
 */
package net.badlion.a;

import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;
import net.badlion.a.adF;

public class adf
implements InstanceCreator<adF> {
    public adF b(Type type) {
        return new adF();
    }

    public /* synthetic */ Object createInstance(Type type) {
        return this.b(type);
    }
}

