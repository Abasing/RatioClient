/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.db;

public class UD {
    private final List<UD> children;
    private String name;
    private a aLf;
    private UD aLg;
    private String path;
    private String aLh = null;
    private String aLi = null;
    private boolean isNew = false;
    private boolean toggled = false;

    public UD(String string, a a2) {
        this.name = string;
        this.aLf = a2;
        this.children = new ArrayList<UD>();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String string) {
        this.name = string;
        this.setPath(this.path.substring(0, this.path.lastIndexOf(47) + 1));
        if (this.aLf != a.DIRECTORY) {
            this.aLf = db.minecraft.VM().a(false, this.name);
        }
    }

    public void h(UD uD2) {
        this.aLg = uD2;
    }

    public UD Wo() {
        return this.aLg;
    }

    public a Wp() {
        return this.aLf;
    }

    public List<UD> getChildren() {
        return this.children;
    }

    public void setPath(String string) {
        this.path = string + this.name;
        for (UD uD2 : this.children) {
            uD2.setPath(this.path + "/");
            uD2.h(this);
        }
    }

    public String getPath() {
        return this.path;
    }

    public void dM(String string) {
        this.aLh = string;
    }

    public boolean Wq() {
        return this.isNew || this.aLi != null && !this.aLi.equals(this.aLh);
    }

    public void dN(String string) {
        this.aLi = string;
    }

    public String Wr() {
        return this.aLi;
    }

    public void dy(boolean bl2) {
        this.isNew = bl2;
        if (!bl2 && this.aLg != null) {
            this.aLg.dy(false);
        }
    }

    public boolean Ws() {
        return this.isNew;
    }

    public boolean BY() {
        return this.toggled;
    }

    public void bC(boolean bl2) {
        this.toggled = bl2;
    }

    public static enum a {
        DIRECTORY(false),
        MC_FUNCTION(true),
        JSON(true),
        PNG(false),
        MCMETA(true),
        UNKNOWN(false);

        private final boolean allowEdit;

        private a(boolean bl2) {
            this.allowEdit = bl2;
        }

        public boolean isAllowEdit() {
            return this.allowEdit;
        }
    }
}

