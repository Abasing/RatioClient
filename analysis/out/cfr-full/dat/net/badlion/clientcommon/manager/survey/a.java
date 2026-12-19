/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package net.badlion.clientcommon.manager.survey;

import java.util.List;
import net.badlion.a.aBN;
import org.checkerframework.checker.nullness.qual.Nullable;

@aBN
public class a {
    public String id;
    public String title;
    public String description;
    public List<String> selectionOptions;
    public int selectionCount;
    public a selectionType;
    public long timeFrom;
    public long timeTo;
    public @Nullable String featureFlagId;

    public static enum a {
        RADIO,
        CHECKBOX;

    }
}

