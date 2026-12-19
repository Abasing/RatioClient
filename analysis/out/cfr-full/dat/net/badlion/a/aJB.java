/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.Vq;
import net.badlion.a.ais;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.cx;
import org.jetbrains.annotations.NotNull;

public abstract class ajb
implements Vq.a {
    private final String bcb;
    private final cx<String[]> biZ;
    private final List<String> commandAliases;

    public ajb(String string, String ... stringArray) {
        this(string, (cx<String[]>)null, stringArray);
    }

    public ajb(String string, cx<String[]> cx2, String ... stringArray) {
        this.bcb = string;
        this.biZ = cx2;
        this.commandAliases = new ArrayList<String>(Arrays.asList(stringArray));
    }

    @Override
    public String getCommandName() {
        return this.bcb;
    }

    @Override
    public int abK() {
        return 0;
    }

    @Override
    public String abL() {
        return "/" + this.getCommandName();
    }

    @Override
    public List<String> abM() {
        return this.commandAliases;
    }

    @Override
    public void i(String[] stringArray) {
        if (this.biZ != null) {
            this.biZ.update(stringArray);
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return ais2.isEnabled() && asw.isOnSkyblock();
    }
}

