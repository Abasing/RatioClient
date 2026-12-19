/*
 * Decompiled with CFR 0.152.
 */
package net.hypixel.modapi.error;

import net.hypixel.modapi.error.BuiltinErrorReason;
import net.hypixel.modapi.error.UnknownErrorReason;

public interface ErrorReason {
    public int getId();

    public static ErrorReason getById(int n2) {
        BuiltinErrorReason builtinErrorReason = BuiltinErrorReason.getById(n2);
        if (builtinErrorReason != null) {
            return builtinErrorReason;
        }
        return new UnknownErrorReason(n2);
    }
}

