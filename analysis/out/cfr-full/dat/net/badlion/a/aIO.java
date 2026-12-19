/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import net.badlion.a.LC;
import net.badlion.a.aBN;

@aBN
public class aio {
    private boolean singleplayer;
    private String serverName;
    private int duration;
    private long date;
    private String mcversion;
    private String fileFormat;
    private int fileFormatVersion;
    private int protocol;
    private String generator;
    private int selfId = -1;
    private String[] players = new String[0];
    private UUID selfUuid = null;
    private String selfName = null;

    public aio() {
    }

    public aio(aio aio2) {
        this.singleplayer = aio2.singleplayer;
        this.serverName = aio2.serverName;
        this.duration = aio2.duration;
        this.date = aio2.date;
        this.mcversion = aio2.mcversion;
        this.fileFormat = aio2.fileFormat;
        this.fileFormatVersion = aio2.fileFormatVersion;
        this.generator = aio2.generator;
        this.selfId = aio2.selfId;
        this.players = Arrays.copyOf(aio2.players, aio2.players.length);
    }

    public boolean aCn() {
        return this.singleplayer;
    }

    public String getServerName() {
        return this.serverName == null ? LC.b("Unknown", new Object[0]) : this.serverName;
    }

    public int ke() {
        return this.duration;
    }

    public long getDate() {
        return this.date;
    }

    public String aCo() {
        return this.mcversion;
    }

    public String aCp() {
        return this.fileFormat;
    }

    public int getFileFormatVersion() {
        return this.fileFormatVersion;
    }

    public int getProtocolVersion() {
        return this.protocol;
    }

    public String aCq() {
        return this.generator;
    }

    public int aCr() {
        return this.selfId;
    }

    public String[] aCs() {
        return this.players;
    }

    public UUID awU() {
        return this.selfUuid;
    }

    public String getSelfName() {
        return this.selfName;
    }

    public void fc(boolean bl2) {
        this.singleplayer = bl2;
    }

    public void ec(String string) {
        this.serverName = string;
    }

    public void eY(int n2) {
        this.duration = n2;
    }

    public void D(long l2) {
        this.date = l2;
    }

    public void gn(String string) {
        this.mcversion = string;
    }

    public void go(String string) {
        this.fileFormat = string;
    }

    public void eZ(int n2) {
        this.fileFormatVersion = n2;
    }

    public void fa(int n2) {
        this.protocol = n2;
    }

    public void gp(String string) {
        this.generator = string;
    }

    public void fb(int n2) {
        this.selfId = n2;
    }

    public void m(String[] stringArray) {
        this.players = stringArray;
    }

    public void x(UUID uUID) {
        this.selfUuid = uUID;
    }

    public void gq(String string) {
        this.selfName = string;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof aio)) {
            return false;
        }
        aio aio2 = (aio)object;
        if (!(aio2.G(this) && this.singleplayer == aio2.singleplayer && Objects.equals(this.serverName, aio2.serverName) && this.duration == aio2.duration && this.date == aio2.date && Objects.equals(this.mcversion, aio2.mcversion) && Objects.equals(this.fileFormat, aio2.fileFormat) && this.fileFormatVersion == aio2.fileFormatVersion && this.protocol == aio2.protocol && Objects.equals(this.generator, aio2.generator) && this.selfId == aio2.selfId)) {
            return false;
        }
        return Arrays.deepEquals(this.players, aio2.players);
    }

    public int hashCode() {
        int n2 = 1;
        n2 = n2 * 59 + (this.singleplayer ? 79 : 97);
        n2 = n2 * 59 + (this.serverName == null ? 0 : this.serverName.hashCode());
        n2 = n2 * 59 + this.duration;
        n2 = n2 * 59 + (int)(this.date >>> 32 ^ this.date);
        n2 = n2 * 59 + (this.mcversion == null ? 0 : this.mcversion.hashCode());
        n2 = n2 * 59 + (this.fileFormat == null ? 0 : this.fileFormat.hashCode());
        n2 = n2 * 59 + this.fileFormatVersion;
        n2 = n2 * 59 + this.protocol;
        n2 = n2 * 59 + (this.generator == null ? 0 : this.generator.hashCode());
        n2 = n2 * 59 + this.selfId;
        n2 = n2 * 59 + Arrays.deepHashCode(this.players);
        return n2;
    }

    protected boolean G(Object object) {
        return object instanceof aio;
    }

    public String toString() {
        return "ReplayMetaData{singleplayer=" + this.singleplayer + ", serverName='" + this.serverName + '\'' + ", duration=" + this.duration + ", date=" + this.date + ", mcversion='" + this.mcversion + '\'' + ", fileFormat='" + this.fileFormat + '\'' + ", fileFormatVersion=" + this.fileFormatVersion + ", protocol=" + this.protocol + ", generator='" + this.generator + '\'' + ", selfId=" + this.selfId + ", players=" + Arrays.toString(this.players) + '}';
    }
}

