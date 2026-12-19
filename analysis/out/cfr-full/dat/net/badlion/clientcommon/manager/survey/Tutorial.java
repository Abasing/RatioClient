/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package net.badlion.clientcommon.manager.survey;

import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import org.checkerframework.checker.nullness.qual.Nullable;

@aBN
public class Tutorial {
    public String id;
    public String title;
    public String summary;
    public boolean active;
    public long timeCreated;
    public @Nullable String featureFlagId;
    public List<Step> steps;

    @aBP
    public static class Step {
        private String title;
        private String description;
        private String resource;
        public a resourceType;
        public int resource_type;

        public static enum a {
            IMAGE,
            VIDEO;

        }
    }
}

