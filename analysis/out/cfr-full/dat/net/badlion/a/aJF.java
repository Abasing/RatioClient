/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.ais;
import net.badlion.a.ajb;
import net.badlion.a.ajg;
import net.badlion.a.ajh;
import net.badlion.a.aji;
import net.badlion.a.ajj;
import net.badlion.a.ajk;
import net.badlion.a.ajl;
import net.badlion.a.ajm;
import net.badlion.a.ajn;
import net.badlion.a.ajo;
import net.badlion.a.ajp;
import net.badlion.a.ajq;
import net.badlion.a.ajr;
import net.badlion.a.ajs;
import net.badlion.a.ajt;
import net.badlion.a.aju;
import net.badlion.a.ajv;
import net.badlion.a.ajw;
import net.badlion.a.ajx;
import net.badlion.a.asw;
import net.badlion.a.db;
import org.jetbrains.annotations.NotNull;

public class ajf
extends ajb {
    private final Map<String, ajg> bja = new HashMap<String, ajg>();
    private final ajm bjb = new ajm();

    public ajf() {
        super("route", new String[0]);
        this.bja.put("help", this.bjb);
        this.bja.put("save", new ajr());
        this.bja.put("start", new ajw());
        this.bja.put("clone", new ajj());
        this.bja.put("cancel", new aji());
        this.bja.put("reset", new ajq());
        this.bja.put("info", new ajn());
        this.bja.put("show", new ajv());
        this.bja.put("delete", new ajk());
        this.bja.put("select", new aju());
        this.bja.put("deselect", new ajl());
        this.bja.put("section", new ajs());
        this.bja.put("list", new ajo());
        this.bja.put("meta", new ajp());
        this.bja.put("sectionmeta", new ajt());
        this.bja.put("whitelist", new ajx());
        this.bja.put("blacklist", new ajh());
    }

    @Override
    public String abL() {
        return "/" + this.getCommandName() + " [" + String.join((CharSequence)"/", this.bja.keySet()) + "]";
    }

    @Override
    public void i(String[] stringArray) {
        String string = stringArray.length == 0 ? "help" : stringArray[0].toLowerCase(Locale.ROOT);
        ajg ajg2 = this.bja.getOrDefault(string, this.bjb);
        ajg2.k(stringArray);
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        String string = stringArray.length > 0 ? stringArray[stringArray.length - 1].toLowerCase(Locale.ROOT) : "";
        Stream<Object> stream = Stream.empty();
        if (stringArray.length == 1) {
            stream = this.bja.keySet().stream();
        }
        if (stringArray.length >= 2) {
            String string3 = stringArray[0].toLowerCase(Locale.ROOT);
            ajg ajg2 = this.bja.getOrDefault(string3, this.bjb);
            stream = ajg2.p(stringArray);
        }
        return stream.filter(string2 -> string2.toLowerCase(Locale.ROOT).startsWith(string)).collect(Collectors.toList());
    }

    @Override
    public boolean isEnabled() {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        return asw.isOnSkyblock() && asw.isInDungeon() && ais2.secretRoutesEnabled.isTrue();
    }
}

