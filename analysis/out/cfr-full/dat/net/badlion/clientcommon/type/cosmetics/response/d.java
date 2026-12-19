/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.response;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.aBN;

@aBN
public class d {
    private List<a> images = new ArrayList<a>();

    public List<a> Fe() {
        return this.images;
    }

    @aBN
    public class a {
        private String url;
        private long upload_time;
        private String state;
        private String name;
        private int id;

        public String getUrl() {
            return this.url;
        }

        public long bwU() {
            return this.upload_time;
        }

        public String getState() {
            return this.state;
        }

        public String getName() {
            return this.name;
        }

        public int getId() {
            return this.id;
        }
    }
}

