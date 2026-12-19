/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.importer;

import java.util.List;
import java.util.Map;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.l;

@aBP
@aBN
public class MappingFile {
    private final String supportedVersion;
    private final List<ModMapping> modMappings;
    private final Map<String, l> quadrantMap;
    private final BoxMapping boxMapping;
    private final String modEnabled;

    public MappingFile(String string, List<ModMapping> list, Map<String, l> map, BoxMapping boxMapping, String string2) {
        this.supportedVersion = string;
        this.modMappings = list;
        this.quadrantMap = map;
        this.boxMapping = boxMapping;
        this.modEnabled = string2;
    }

    public String supportedVersion() {
        return this.supportedVersion;
    }

    public List<ModMapping> modMappings() {
        return this.modMappings;
    }

    public Map<String, l> quadrantMap() {
        return this.quadrantMap;
    }

    public BoxMapping boxMapping() {
        return this.boxMapping;
    }

    public String modEnabled() {
        return this.modEnabled;
    }

    @aBP
    @aBN
    public static class BoxMapping {
        private final String x;
        private final String y;
        private final String quadrant;

        public BoxMapping(String string, String string2, String string3) {
            this.x = string;
            this.y = string2;
            this.quadrant = string3;
        }

        public String x() {
            return this.x;
        }

        public String y() {
            return this.y;
        }

        public String quadrant() {
            return this.quadrant;
        }
    }

    @aBP
    @aBN
    public static class ModName {
        public final String theirs;
        public final String ours;
        public final String actualName;

        public ModName(String string, String string2, String string3) {
            this.theirs = string;
            this.ours = string2;
            this.actualName = string3;
        }
    }

    @aBP
    @aBN
    public static class ModMapping {
        private final ModName modName;

        public ModMapping(ModName modName) {
            this.modName = modName;
        }

        public ModName modName() {
            return this.modName;
        }
    }
}

