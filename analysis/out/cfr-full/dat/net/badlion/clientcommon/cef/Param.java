/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.cef;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.badlion.a.aBO;
import net.badlion.a.aBP;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.PARAMETER})
@aBP
@aBO
public @interface Param {
    public String value();

    public boolean nullable() default false;
}

