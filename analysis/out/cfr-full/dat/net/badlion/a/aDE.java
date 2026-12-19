/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.InstanceCreator
 */
package net.badlion.a;

import com.google.gson.InstanceCreator;
import java.lang.reflect.Type;
import net.badlion.a.acG;

public class ade
implements InstanceCreator<acG> {
    public acG a(Type type) {
        return new acG();
    }

    public /* synthetic */ Object createInstance(Type type) {
        return this.a(type);
    }
}

