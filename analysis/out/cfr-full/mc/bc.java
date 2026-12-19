/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.server.MinecraftServer;

public class bc
extends i {
    @Override
    public String c() {
        return "scoreboard";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.scoreboard.usage";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void a(m m2, String[] stringArray) throws bz {
        if (this.b(m2, stringArray)) {
            return;
        }
        if (stringArray.length < 1) {
            throw new cf("commands.scoreboard.usage", new Object[0]);
        }
        if (stringArray[0].equalsIgnoreCase("objectives")) {
            if (stringArray.length == 1) {
                throw new cf("commands.scoreboard.objectives.usage", new Object[0]);
            }
            if (stringArray[1].equalsIgnoreCase("list")) {
                this.d(m2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("add")) {
                if (stringArray.length < 4) throw new cf("commands.scoreboard.objectives.add.usage", new Object[0]);
                this.b(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("remove")) {
                if (stringArray.length != 3) throw new cf("commands.scoreboard.objectives.remove.usage", new Object[0]);
                this.h(m2, stringArray[2]);
                return;
            } else {
                if (!stringArray[1].equalsIgnoreCase("setdisplay")) throw new cf("commands.scoreboard.objectives.usage", new Object[0]);
                if (stringArray.length != 3 && stringArray.length != 4) throw new cf("commands.scoreboard.objectives.setdisplay.usage", new Object[0]);
                this.j(m2, stringArray, 2);
            }
            return;
        } else if (stringArray[0].equalsIgnoreCase("players")) {
            if (stringArray.length == 1) {
                throw new cf("commands.scoreboard.players.usage", new Object[0]);
            }
            if (stringArray[1].equalsIgnoreCase("list")) {
                if (stringArray.length > 3) throw new cf("commands.scoreboard.players.list.usage", new Object[0]);
                this.k(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("add")) {
                if (stringArray.length < 5) throw new cf("commands.scoreboard.players.add.usage", new Object[0]);
                this.l(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("remove")) {
                if (stringArray.length < 5) throw new cf("commands.scoreboard.players.remove.usage", new Object[0]);
                this.l(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("set")) {
                if (stringArray.length < 5) throw new cf("commands.scoreboard.players.set.usage", new Object[0]);
                this.l(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("reset")) {
                if (stringArray.length != 3 && stringArray.length != 4) throw new cf("commands.scoreboard.players.reset.usage", new Object[0]);
                this.m(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("enable")) {
                if (stringArray.length != 4) throw new cf("commands.scoreboard.players.enable.usage", new Object[0]);
                this.n(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("test")) {
                if (stringArray.length != 5 && stringArray.length != 6) throw new cf("commands.scoreboard.players.test.usage", new Object[0]);
                this.o(m2, stringArray, 2);
                return;
            } else {
                if (!stringArray[1].equalsIgnoreCase("operation")) throw new cf("commands.scoreboard.players.usage", new Object[0]);
                if (stringArray.length != 7) throw new cf("commands.scoreboard.players.operation.usage", new Object[0]);
                this.p(m2, stringArray, 2);
            }
            return;
        } else {
            if (!stringArray[0].equalsIgnoreCase("teams")) throw new cf("commands.scoreboard.usage", new Object[0]);
            if (stringArray.length == 1) {
                throw new cf("commands.scoreboard.teams.usage", new Object[0]);
            }
            if (stringArray[1].equalsIgnoreCase("list")) {
                if (stringArray.length > 3) throw new cf("commands.scoreboard.teams.list.usage", new Object[0]);
                this.f(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("add")) {
                if (stringArray.length < 3) throw new cf("commands.scoreboard.teams.add.usage", new Object[0]);
                this.c(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("remove")) {
                if (stringArray.length != 3) throw new cf("commands.scoreboard.teams.remove.usage", new Object[0]);
                this.e(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("empty")) {
                if (stringArray.length != 3) throw new cf("commands.scoreboard.teams.empty.usage", new Object[0]);
                this.i(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("join")) {
                if (stringArray.length < 4 && (stringArray.length != 3 || !(m2 instanceof wn))) throw new cf("commands.scoreboard.teams.join.usage", new Object[0]);
                this.g(m2, stringArray, 2);
                return;
            } else if (stringArray[1].equalsIgnoreCase("leave")) {
                if (stringArray.length < 3 && !(m2 instanceof wn)) throw new cf("commands.scoreboard.teams.leave.usage", new Object[0]);
                this.h(m2, stringArray, 2);
                return;
            } else {
                if (!stringArray[1].equalsIgnoreCase("option")) throw new cf("commands.scoreboard.teams.usage", new Object[0]);
                if (stringArray.length != 4 && stringArray.length != 5) throw new cf("commands.scoreboard.teams.option.usage", new Object[0]);
                this.d(m2, stringArray, 2);
            }
        }
    }

    private boolean b(m m22, String[] stringArray) throws bz {
        m m22;
        int n2 = -1;
        for (cfr_renamed_1 = 0; cfr_renamed_1 < stringArray.length; ++cfr_renamed_1) {
            if (!this.b(stringArray, cfr_renamed_1) || !"*".equals(stringArray[cfr_renamed_1])) continue;
            if (n2 < 0) {
                n2 = cfr_renamed_1;
                continue;
            }
            throw new bz("commands.scoreboard.noMultiWildcard", new Object[0]);
        }
        if (n2 < 0) {
            return false;
        }
        ArrayList cfr_renamed_0 = Lists.newArrayList(this.d().d());
        String cfr_renamed_2 = stringArray[n2];
        ArrayList cfr_renamed_4 = Lists.newArrayList();
        Iterator cfr_renamed_5 = cfr_renamed_0.iterator();
        while (cfr_renamed_5.hasNext()) {
            stringArray[n2] = cfr_renamed_1 = (String)cfr_renamed_5.next();
            try {
                this.a(m22, stringArray);
                cfr_renamed_4.add(cfr_renamed_1);
            }
            catch (bz bz2) {
                fb fb2 = new fb(bz2.getMessage(), bz2.a());
                fb2.b().a(a.m);
                m22.a(fb2);
            }
        }
        stringArray[n2] = cfr_renamed_2;
        m22.a(n.a.c, cfr_renamed_4.size());
        if (cfr_renamed_4.size() == 0) {
            throw new cf("commands.scoreboard.allMatchesFailed", new Object[0]);
        }
        return true;
    }

    protected auo d() {
        return MinecraftServer.N().a(0).Z();
    }

    protected auk a(String string, boolean bl2) throws bz {
        auo auo2 = this.d();
        auk cfr_renamed_0 = auo2.b(string);
        if (cfr_renamed_0 == null) {
            throw new bz("commands.scoreboard.objectiveNotFound", string);
        }
        if (bl2 && cfr_renamed_0.c().b()) {
            throw new bz("commands.scoreboard.objectiveReadOnly", string);
        }
        return cfr_renamed_0;
    }

    protected aul e(String string) throws bz {
        auo auo2 = this.d();
        aul cfr_renamed_0 = auo2.d(string);
        if (cfr_renamed_0 == null) {
            throw new bz("commands.scoreboard.teamNotFound", string);
        }
        return cfr_renamed_0;
    }

    protected void b(m m2, String[] stringArray, int n2) throws bz {
        String string = stringArray[n2++];
        cfr_renamed_1 = stringArray[n2++];
        auo cfr_renamed_0 = this.d();
        auu cfr_renamed_2 = auu.a.get(cfr_renamed_1);
        if (cfr_renamed_2 == null) {
            throw new cf("commands.scoreboard.objectives.add.wrongType", cfr_renamed_1);
        }
        if (cfr_renamed_0.b(string) != null) {
            throw new bz("commands.scoreboard.objectives.add.alreadyExists", string);
        }
        if (string.length() > 16) {
            throw new cc("commands.scoreboard.objectives.add.tooLong", string, 16);
        }
        if (string.length() == 0) {
            throw new cf("commands.scoreboard.objectives.add.usage", new Object[0]);
        }
        if (stringArray.length > n2) {
            cfr_renamed_1 = bc.a(m2, stringArray, n2).c();
            if (cfr_renamed_1.length() > 32) {
                throw new cc("commands.scoreboard.objectives.add.displayTooLong", cfr_renamed_1, 32);
            }
            if (cfr_renamed_1.length() > 0) {
                cfr_renamed_0.a(string, cfr_renamed_2).a(cfr_renamed_1);
            } else {
                cfr_renamed_0.a(string, cfr_renamed_2);
            }
        } else {
            cfr_renamed_0.a(string, cfr_renamed_2);
        }
        bc.a(m2, (k)this, "commands.scoreboard.objectives.add.success", string);
    }

    protected void c(m m2, String[] stringArray, int n2) throws bz {
        String string = stringArray[n2++];
        auo cfr_renamed_0 = this.d();
        if (cfr_renamed_0.d(string) != null) {
            throw new bz("commands.scoreboard.teams.add.alreadyExists", string);
        }
        if (string.length() > 16) {
            throw new cc("commands.scoreboard.teams.add.tooLong", string, 16);
        }
        if (string.length() == 0) {
            throw new cf("commands.scoreboard.teams.add.usage", new Object[0]);
        }
        if (stringArray.length > n2) {
            cfr_renamed_1 = bc.a(m2, stringArray, n2).c();
            if (cfr_renamed_1.length() > 32) {
                throw new cc("commands.scoreboard.teams.add.displayTooLong", cfr_renamed_1, 32);
            }
            if (cfr_renamed_1.length() > 0) {
                cfr_renamed_0.e(string).a(cfr_renamed_1);
            } else {
                cfr_renamed_0.e(string);
            }
        } else {
            cfr_renamed_0.e(string);
        }
        bc.a(m2, (k)this, "commands.scoreboard.teams.add.success", string);
    }

    protected void d(m m22, String[] stringArray, int n2) throws bz {
        m m22;
        String string;
        if ((cfr_renamed_1 = this.e(stringArray[n2++])) == null) {
            return;
        }
        if (!((string = stringArray[n2++].toLowerCase()).equalsIgnoreCase("color") || string.equalsIgnoreCase("friendlyfire") || string.equalsIgnoreCase("seeFriendlyInvisibles") || string.equalsIgnoreCase("nametagVisibility") || string.equalsIgnoreCase("deathMessageVisibility"))) {
            throw new cf("commands.scoreboard.teams.option.usage", new Object[0]);
        }
        if (stringArray.length == 4) {
            if (string.equalsIgnoreCase("color")) {
                throw new cf("commands.scoreboard.teams.option.noValue", string, bc.a(a.a(true, false)));
            }
            if (string.equalsIgnoreCase("friendlyfire") || string.equalsIgnoreCase("seeFriendlyInvisibles")) {
                throw new cf("commands.scoreboard.teams.option.noValue", string, bc.a(Arrays.asList("true", "false")));
            }
            if (string.equalsIgnoreCase("nametagVisibility") || string.equalsIgnoreCase("deathMessageVisibility")) {
                throw new cf("commands.scoreboard.teams.option.noValue", string, bc.a(auq.a.a()));
            }
            throw new cf("commands.scoreboard.teams.option.usage", new Object[0]);
        }
        String string2 = stringArray[n2];
        if (string.equalsIgnoreCase("color")) {
            a a2 = a.b(string2);
            if (a2 == null || a2.c()) {
                throw new cf("commands.scoreboard.teams.option.noValue", string, bc.a(a.a(true, false)));
            }
            cfr_renamed_1.a(a2);
            cfr_renamed_1.b(a2.toString());
            cfr_renamed_1.c(a.v.toString());
        } else if (string.equalsIgnoreCase("friendlyfire")) {
            if (!string2.equalsIgnoreCase("true") && !string2.equalsIgnoreCase("false")) {
                throw new cf("commands.scoreboard.teams.option.noValue", string, bc.a(Arrays.asList("true", "false")));
            }
            cfr_renamed_1.a(string2.equalsIgnoreCase("true"));
        } else if (string.equalsIgnoreCase("seeFriendlyInvisibles")) {
            if (!string2.equalsIgnoreCase("true") && !string2.equalsIgnoreCase("false")) {
                throw new cf("commands.scoreboard.teams.option.noValue", string, bc.a(Arrays.asList("true", "false")));
            }
            cfr_renamed_1.b(string2.equalsIgnoreCase("true"));
        } else if (string.equalsIgnoreCase("nametagVisibility")) {
            auq.a a3 = auq.a.a(string2);
            if (a3 == null) {
                throw new cf("commands.scoreboard.teams.option.noValue", string, bc.a(auq.a.a()));
            }
            cfr_renamed_1.a(a3);
        } else if (string.equalsIgnoreCase("deathMessageVisibility")) {
            auq.a a4 = auq.a.a(string2);
            if (a4 == null) {
                throw new cf("commands.scoreboard.teams.option.noValue", string, bc.a(auq.a.a()));
            }
            cfr_renamed_1.b(a4);
        }
        bc.a(m22, (k)this, "commands.scoreboard.teams.option.success", string, cfr_renamed_1.b(), string2);
    }

    protected void e(m m2, String[] stringArray, int n2) throws bz {
        auo auo2 = this.d();
        aul cfr_renamed_0 = this.e(stringArray[n2]);
        if (cfr_renamed_0 == null) {
            return;
        }
        auo2.d(cfr_renamed_0);
        bc.a(m2, (k)this, "commands.scoreboard.teams.remove.success", cfr_renamed_0.b());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected void f(m m2, String[] stringArray, int n2) throws bz {
        auo auo2 = this.d();
        if (stringArray.length > n2) {
            aul aul2 = this.e(stringArray[n2]);
            if (aul2 == null) {
                return;
            }
            Collection<String> cfr_renamed_0 = aul2.d();
            m2.a(n.a.e, cfr_renamed_0.size());
            if (cfr_renamed_0.size() <= 0) throw new bz("commands.scoreboard.teams.list.player.empty", aul2.b());
            fb cfr_renamed_2 = new fb("commands.scoreboard.teams.list.player.count", cfr_renamed_0.size(), aul2.b());
            cfr_renamed_2.b().a(a.c);
            m2.a(cfr_renamed_2);
            m2.a(new fa(bc.a(cfr_renamed_0.toArray())));
            return;
        } else {
            Collection<aul> cfr_renamed_4 = auo2.g();
            m2.a(n.a.e, cfr_renamed_4.size());
            if (cfr_renamed_4.size() <= 0) throw new bz("commands.scoreboard.teams.list.empty", new Object[0]);
            fb cfr_renamed_5 = new fb("commands.scoreboard.teams.list.count", cfr_renamed_4.size());
            cfr_renamed_5.b().a(a.c);
            m2.a(cfr_renamed_5);
            for (aul aul3 : cfr_renamed_4) {
                m2.a(new fb("commands.scoreboard.teams.list.entry", aul3.b(), aul3.c(), aul3.d().size()));
            }
        }
    }

    protected void g(m m22, String[] stringArray, int n22) throws bz {
        auo auo2 = this.d();
        String cfr_renamed_0 = stringArray[n22++];
        HashSet cfr_renamed_2 = Sets.newHashSet();
        HashSet cfr_renamed_4 = Sets.newHashSet();
        if (m22 instanceof wn && n22 == stringArray.length) {
            String string = bc.b(m22).e_();
            if (auo2.a(string, cfr_renamed_0)) {
                cfr_renamed_2.add(string);
            } else {
                cfr_renamed_4.add(string);
            }
        } else {
            int n22;
            while (n22 < stringArray.length) {
                Object object;
                if ((cfr_renamed_1 = stringArray[n22++]).startsWith("@")) {
                    object = bc.c(m22, cfr_renamed_1);
                    Iterator cfr_renamed_5 = object.iterator();
                    while (cfr_renamed_5.hasNext()) {
                        pk pk2 = (pk)cfr_renamed_5.next();
                        String cfr_renamed_6 = bc.e(m22, pk2.aK().toString());
                        if (auo2.a(cfr_renamed_6, cfr_renamed_0)) {
                            cfr_renamed_2.add(cfr_renamed_6);
                            continue;
                        }
                        cfr_renamed_4.add(cfr_renamed_6);
                    }
                    continue;
                }
                object = bc.e(m22, cfr_renamed_1);
                if (auo2.a((String)object, cfr_renamed_0)) {
                    cfr_renamed_2.add(object);
                    continue;
                }
                cfr_renamed_4.add(object);
            }
        }
        if (!cfr_renamed_2.isEmpty()) {
            m m22;
            m22.a(n.a.c, cfr_renamed_2.size());
            bc.a(m22, (k)this, "commands.scoreboard.teams.join.success", cfr_renamed_2.size(), cfr_renamed_0, bc.a(cfr_renamed_2.toArray(new String[cfr_renamed_2.size()])));
        }
        if (!cfr_renamed_4.isEmpty()) {
            throw new bz("commands.scoreboard.teams.join.failure", cfr_renamed_4.size(), cfr_renamed_0, bc.a(cfr_renamed_4.toArray(new String[cfr_renamed_4.size()])));
        }
    }

    protected void h(m m22, String[] stringArray, int n22) throws bz {
        auo auo2 = this.d();
        HashSet cfr_renamed_0 = Sets.newHashSet();
        HashSet cfr_renamed_2 = Sets.newHashSet();
        if (m22 instanceof wn && n22 == stringArray.length) {
            String string = bc.b(m22).e_();
            if (auo2.f(string)) {
                cfr_renamed_0.add(string);
            } else {
                cfr_renamed_2.add(string);
            }
        } else {
            int n22;
            while (n22 < stringArray.length) {
                Object object;
                if ((cfr_renamed_1 = stringArray[n22++]).startsWith("@")) {
                    object = bc.c(m22, cfr_renamed_1);
                    Iterator cfr_renamed_4 = object.iterator();
                    while (cfr_renamed_4.hasNext()) {
                        pk pk2 = (pk)cfr_renamed_4.next();
                        String cfr_renamed_5 = bc.e(m22, pk2.aK().toString());
                        if (auo2.f(cfr_renamed_5)) {
                            cfr_renamed_0.add(cfr_renamed_5);
                            continue;
                        }
                        cfr_renamed_2.add(cfr_renamed_5);
                    }
                    continue;
                }
                object = bc.e(m22, cfr_renamed_1);
                if (auo2.f((String)object)) {
                    cfr_renamed_0.add(object);
                    continue;
                }
                cfr_renamed_2.add(object);
            }
        }
        if (!cfr_renamed_0.isEmpty()) {
            m m22;
            m22.a(n.a.c, cfr_renamed_0.size());
            bc.a(m22, (k)this, "commands.scoreboard.teams.leave.success", cfr_renamed_0.size(), bc.a(cfr_renamed_0.toArray(new String[cfr_renamed_0.size()])));
        }
        if (!cfr_renamed_2.isEmpty()) {
            throw new bz("commands.scoreboard.teams.leave.failure", cfr_renamed_2.size(), bc.a(cfr_renamed_2.toArray(new String[cfr_renamed_2.size()])));
        }
    }

    protected void i(m m22, String[] stringArray, int n2) throws bz {
        m m22;
        auo auo2 = this.d();
        aul cfr_renamed_0 = this.e(stringArray[n2]);
        if (cfr_renamed_0 == null) {
            return;
        }
        ArrayList cfr_renamed_2 = Lists.newArrayList(cfr_renamed_0.d());
        m22.a(n.a.c, cfr_renamed_2.size());
        if (cfr_renamed_2.isEmpty()) {
            throw new bz("commands.scoreboard.teams.empty.alreadyEmpty", cfr_renamed_0.b());
        }
        for (String string : cfr_renamed_2) {
            auo2.a(string, cfr_renamed_0);
        }
        bc.a(m22, (k)this, "commands.scoreboard.teams.empty.success", cfr_renamed_2.size(), cfr_renamed_0.b());
    }

    protected void h(m m2, String string) throws bz {
        auo auo2 = this.d();
        auk cfr_renamed_0 = this.a(string, false);
        auo2.k(cfr_renamed_0);
        bc.a(m2, (k)this, "commands.scoreboard.objectives.remove.success", string);
    }

    protected void d(m m2) throws bz {
        auo auo2 = this.d();
        Collection<auk> cfr_renamed_0 = auo2.c();
        if (cfr_renamed_0.size() > 0) {
            fb fb2 = new fb("commands.scoreboard.objectives.list.count", cfr_renamed_0.size());
            fb2.b().a(a.c);
            m2.a(fb2);
            for (auk auk2 : cfr_renamed_0) {
                m2.a(new fb("commands.scoreboard.objectives.list.entry", auk2.b(), auk2.d(), auk2.c().a()));
            }
        } else {
            throw new bz("commands.scoreboard.objectives.list.empty", new Object[0]);
        }
    }

    protected void j(m m2, String[] stringArray, int n2) throws bz {
        auo auo2 = this.d();
        String cfr_renamed_0 = stringArray[n2++];
        int cfr_renamed_2 = auo.i(cfr_renamed_0);
        auk cfr_renamed_4 = null;
        if (stringArray.length == 4) {
            cfr_renamed_4 = this.a(stringArray[n2], false);
        }
        if (cfr_renamed_2 < 0) {
            throw new bz("commands.scoreboard.objectives.setdisplay.invalidSlot", cfr_renamed_0);
        }
        auo2.a(cfr_renamed_2, cfr_renamed_4);
        if (cfr_renamed_4 != null) {
            bc.a(m2, (k)this, "commands.scoreboard.objectives.setdisplay.successSet", auo.b(cfr_renamed_2), cfr_renamed_4.b());
        } else {
            bc.a(m2, (k)this, "commands.scoreboard.objectives.setdisplay.successCleared", auo.b(cfr_renamed_2));
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected void k(m m2, String[] stringArray, int n2) throws bz {
        auo auo2 = this.d();
        if (stringArray.length > n2) {
            String string = bc.e(m2, stringArray[n2]);
            Map<auk, aum> cfr_renamed_0 = auo2.c(string);
            m2.a(n.a.e, cfr_renamed_0.size());
            if (cfr_renamed_0.size() <= 0) throw new bz("commands.scoreboard.players.list.player.empty", string);
            fb cfr_renamed_2 = new fb("commands.scoreboard.players.list.player.count", cfr_renamed_0.size(), string);
            cfr_renamed_2.b().a(a.c);
            m2.a(cfr_renamed_2);
            for (aum aum2 : cfr_renamed_0.values()) {
                m2.a(new fb("commands.scoreboard.players.list.player.entry", aum2.c(), aum2.d().d(), aum2.d().b()));
            }
            return;
        } else {
            Collection<String> cfr_renamed_4 = auo2.d();
            m2.a(n.a.e, cfr_renamed_4.size());
            if (cfr_renamed_4.size() <= 0) throw new bz("commands.scoreboard.players.list.empty", new Object[0]);
            fb cfr_renamed_5 = new fb("commands.scoreboard.players.list.count", cfr_renamed_4.size());
            cfr_renamed_5.b().a(a.c);
            m2.a(cfr_renamed_5);
            m2.a(new fa(bc.a(cfr_renamed_4.toArray())));
        }
    }

    protected void l(m m2, String[] stringArray, int n2) throws bz {
        Object object;
        String string = stringArray[n2 - 1];
        int cfr_renamed_0 = n2;
        if ((cfr_renamed_1 = bc.e(m2, stringArray[n2++])).length() > 40) {
            throw new cc("commands.scoreboard.players.name.tooLong", cfr_renamed_1, 40);
        }
        auk cfr_renamed_2 = this.a(stringArray[n2++], true);
        int n3 = cfr_renamed_1 = string.equalsIgnoreCase("set") ? bc.a(stringArray[n2++]) : bc.a(stringArray[n2++], 0);
        if (stringArray.length > n2) {
            object = bc.b(m2, stringArray[cfr_renamed_0]);
            try {
                cfr_renamed_1 = ed.a(bc.a(stringArray, n2));
                dn dn2 = new dn();
                ((pk)object).e(dn2);
                if (!dy.a((eb)cfr_renamed_1, dn2, true)) {
                    throw new bz("commands.scoreboard.players.set.tagMismatch", cfr_renamed_1);
                }
            }
            catch (ec ec2) {
                throw new bz("commands.scoreboard.players.set.tagError", ec2.getMessage());
            }
        }
        object = this.d();
        cfr_renamed_1 = ((auo)object).c(cfr_renamed_1, cfr_renamed_2);
        if (string.equalsIgnoreCase("set")) {
            ((aum)cfr_renamed_1).c(cfr_renamed_1);
        } else if (string.equalsIgnoreCase("add")) {
            ((aum)cfr_renamed_1).a(cfr_renamed_1);
        } else {
            ((aum)cfr_renamed_1).b(cfr_renamed_1);
        }
        bc.a(m2, (k)this, "commands.scoreboard.players.set.success", cfr_renamed_2.b(), cfr_renamed_1, ((aum)cfr_renamed_1).c());
    }

    protected void m(m m2, String[] stringArray, int n2) throws bz {
        auo auo2 = this.d();
        String cfr_renamed_0 = bc.e(m2, stringArray[n2++]);
        if (stringArray.length > n2) {
            auk auk2 = this.a(stringArray[n2++], false);
            auo2.d(cfr_renamed_0, auk2);
            bc.a(m2, (k)this, "commands.scoreboard.players.resetscore.success", auk2.b(), cfr_renamed_0);
        } else {
            auo2.d(cfr_renamed_0, null);
            bc.a(m2, (k)this, "commands.scoreboard.players.reset.success", cfr_renamed_0);
        }
    }

    protected void n(m m2, String[] stringArray, int n2) throws bz {
        auo auo2 = this.d();
        if ((cfr_renamed_1 = bc.d(m2, stringArray[n2++])).length() > 40) {
            throw new cc("commands.scoreboard.players.name.tooLong", cfr_renamed_1, 40);
        }
        auk cfr_renamed_0 = this.a(stringArray[n2], false);
        if (cfr_renamed_0.c() != auu.c) {
            throw new bz("commands.scoreboard.players.enable.noTrigger", cfr_renamed_0.b());
        }
        aum cfr_renamed_2 = auo2.c(cfr_renamed_1, cfr_renamed_0);
        cfr_renamed_2.a(false);
        bc.a(m2, (k)this, "commands.scoreboard.players.enable.success", cfr_renamed_0.b(), cfr_renamed_1);
    }

    protected void o(m m2, String[] stringArray, int n2) throws bz {
        auo auo2 = this.d();
        if ((cfr_renamed_1 = bc.e(m2, stringArray[n2++])).length() > 40) {
            throw new cc("commands.scoreboard.players.name.tooLong", cfr_renamed_1, 40);
        }
        if (!auo2.b(cfr_renamed_1, cfr_renamed_1 = this.a(stringArray[n2++], false))) {
            throw new bz("commands.scoreboard.players.test.notFound", cfr_renamed_1.b(), cfr_renamed_1);
        }
        int cfr_renamed_0 = stringArray[n2].equals("*") ? Integer.MIN_VALUE : bc.a(stringArray[n2]);
        int cfr_renamed_2 = ++n2 >= stringArray.length || stringArray[n2].equals("*") ? Integer.MAX_VALUE : bc.a(stringArray[n2], cfr_renamed_0);
        aum cfr_renamed_4 = auo2.c(cfr_renamed_1, cfr_renamed_1);
        if (cfr_renamed_4.c() < cfr_renamed_0 || cfr_renamed_4.c() > cfr_renamed_2) {
            throw new bz("commands.scoreboard.players.test.failed", cfr_renamed_4.c(), cfr_renamed_0, cfr_renamed_2);
        }
        bc.a(m2, (k)this, "commands.scoreboard.players.test.success", cfr_renamed_4.c(), cfr_renamed_0, cfr_renamed_2);
    }

    protected void p(m m22, String[] stringArray, int n2) throws bz {
        m m22;
        auo auo2 = this.d();
        String cfr_renamed_0 = bc.e(m22, stringArray[n2++]);
        auk cfr_renamed_2 = this.a(stringArray[n2++], true);
        String cfr_renamed_4 = stringArray[n2++];
        String cfr_renamed_5 = bc.e(m22, stringArray[n2++]);
        auk cfr_renamed_6 = this.a(stringArray[n2], false);
        if (cfr_renamed_0.length() > 40) {
            throw new cc("commands.scoreboard.players.name.tooLong", cfr_renamed_0, 40);
        }
        if (cfr_renamed_5.length() > 40) {
            throw new cc("commands.scoreboard.players.name.tooLong", cfr_renamed_5, 40);
        }
        aum cfr_renamed_7 = auo2.c(cfr_renamed_0, cfr_renamed_2);
        if (!auo2.b(cfr_renamed_5, cfr_renamed_6)) {
            throw new bz("commands.scoreboard.players.operation.notFound", cfr_renamed_6.b(), cfr_renamed_5);
        }
        aum cfr_renamed_8 = auo2.c(cfr_renamed_5, cfr_renamed_6);
        if (cfr_renamed_4.equals("+=")) {
            cfr_renamed_7.c(cfr_renamed_7.c() + cfr_renamed_8.c());
        } else if (cfr_renamed_4.equals("-=")) {
            cfr_renamed_7.c(cfr_renamed_7.c() - cfr_renamed_8.c());
        } else if (cfr_renamed_4.equals("*=")) {
            cfr_renamed_7.c(cfr_renamed_7.c() * cfr_renamed_8.c());
        } else if (cfr_renamed_4.equals("/=")) {
            if (cfr_renamed_8.c() != 0) {
                cfr_renamed_7.c(cfr_renamed_7.c() / cfr_renamed_8.c());
            }
        } else if (cfr_renamed_4.equals("%=")) {
            if (cfr_renamed_8.c() != 0) {
                cfr_renamed_7.c(cfr_renamed_7.c() % cfr_renamed_8.c());
            }
        } else if (cfr_renamed_4.equals("=")) {
            cfr_renamed_7.c(cfr_renamed_8.c());
        } else if (cfr_renamed_4.equals("<")) {
            cfr_renamed_7.c(Math.min(cfr_renamed_7.c(), cfr_renamed_8.c()));
        } else if (cfr_renamed_4.equals(">")) {
            cfr_renamed_7.c(Math.max(cfr_renamed_7.c(), cfr_renamed_8.c()));
        } else if (cfr_renamed_4.equals("><")) {
            int n3 = cfr_renamed_7.c();
            cfr_renamed_7.c(cfr_renamed_8.c());
            cfr_renamed_8.c(n3);
        } else {
            throw new bz("commands.scoreboard.players.operation.invalidOperation", cfr_renamed_4);
        }
        bc.a(m22, (k)this, "commands.scoreboard.players.operation.success", new Object[0]);
    }

    @Override
    public List<String> a(m m2, String[] stringArray2, cj cj2) {
        String[] stringArray2;
        if (stringArray2.length == 1) {
            return bc.a(stringArray2, "objectives", "players", "teams");
        }
        if (stringArray2[0].equalsIgnoreCase("objectives")) {
            if (stringArray2.length == 2) {
                return bc.a(stringArray2, "list", "add", "remove", "setdisplay");
            }
            if (stringArray2[1].equalsIgnoreCase("add")) {
                if (stringArray2.length == 4) {
                    Set<String> set = auu.a.keySet();
                    return bc.a(stringArray2, set);
                }
            } else if (stringArray2[1].equalsIgnoreCase("remove")) {
                if (stringArray2.length == 3) {
                    return bc.a(stringArray2, this.a(false));
                }
            } else if (stringArray2[1].equalsIgnoreCase("setdisplay")) {
                if (stringArray2.length == 3) {
                    return bc.a(stringArray2, auo.h());
                }
                if (stringArray2.length == 4) {
                    return bc.a(stringArray2, this.a(false));
                }
            }
        } else if (stringArray2[0].equalsIgnoreCase("players")) {
            if (stringArray2.length == 2) {
                return bc.a(stringArray2, "set", "add", "remove", "reset", "list", "enable", "test", "operation");
            }
            if (stringArray2[1].equalsIgnoreCase("set") || stringArray2[1].equalsIgnoreCase("add") || stringArray2[1].equalsIgnoreCase("remove") || stringArray2[1].equalsIgnoreCase("reset")) {
                if (stringArray2.length == 3) {
                    return bc.a(stringArray2, MinecraftServer.N().K());
                }
                if (stringArray2.length == 4) {
                    return bc.a(stringArray2, this.a(true));
                }
            } else if (stringArray2[1].equalsIgnoreCase("enable")) {
                if (stringArray2.length == 3) {
                    return bc.a(stringArray2, MinecraftServer.N().K());
                }
                if (stringArray2.length == 4) {
                    return bc.a(stringArray2, this.e());
                }
            } else if (stringArray2[1].equalsIgnoreCase("list") || stringArray2[1].equalsIgnoreCase("test")) {
                if (stringArray2.length == 3) {
                    return bc.a(stringArray2, this.d().d());
                }
                if (stringArray2.length == 4 && stringArray2[1].equalsIgnoreCase("test")) {
                    return bc.a(stringArray2, this.a(false));
                }
            } else if (stringArray2[1].equalsIgnoreCase("operation")) {
                if (stringArray2.length == 3) {
                    return bc.a(stringArray2, this.d().d());
                }
                if (stringArray2.length == 4) {
                    return bc.a(stringArray2, this.a(true));
                }
                if (stringArray2.length == 5) {
                    return bc.a(stringArray2, "+=", "-=", "*=", "/=", "%=", "=", "<", ">", "><");
                }
                if (stringArray2.length == 6) {
                    return bc.a(stringArray2, MinecraftServer.N().K());
                }
                if (stringArray2.length == 7) {
                    return bc.a(stringArray2, this.a(false));
                }
            }
        } else if (stringArray2[0].equalsIgnoreCase("teams")) {
            if (stringArray2.length == 2) {
                return bc.a(stringArray2, "add", "remove", "join", "leave", "empty", "list", "option");
            }
            if (stringArray2[1].equalsIgnoreCase("join")) {
                if (stringArray2.length == 3) {
                    return bc.a(stringArray2, this.d().f());
                }
                if (stringArray2.length >= 4) {
                    return bc.a(stringArray2, MinecraftServer.N().K());
                }
            } else {
                if (stringArray2[1].equalsIgnoreCase("leave")) {
                    return bc.a(stringArray2, MinecraftServer.N().K());
                }
                if (stringArray2[1].equalsIgnoreCase("empty") || stringArray2[1].equalsIgnoreCase("list") || stringArray2[1].equalsIgnoreCase("remove")) {
                    if (stringArray2.length == 3) {
                        return bc.a(stringArray2, this.d().f());
                    }
                } else if (stringArray2[1].equalsIgnoreCase("option")) {
                    if (stringArray2.length == 3) {
                        return bc.a(stringArray2, this.d().f());
                    }
                    if (stringArray2.length == 4) {
                        return bc.a(stringArray2, "color", "friendlyfire", "seeFriendlyInvisibles", "nametagVisibility", "deathMessageVisibility");
                    }
                    if (stringArray2.length == 5) {
                        if (stringArray2[3].equalsIgnoreCase("color")) {
                            return bc.a(stringArray2, a.a(true, false));
                        }
                        if (stringArray2[3].equalsIgnoreCase("nametagVisibility") || stringArray2[3].equalsIgnoreCase("deathMessageVisibility")) {
                            return bc.a(stringArray2, auq.a.a());
                        }
                        if (stringArray2[3].equalsIgnoreCase("friendlyfire") || stringArray2[3].equalsIgnoreCase("seeFriendlyInvisibles")) {
                            return bc.a(stringArray2, "true", "false");
                        }
                    }
                }
            }
        }
        return null;
    }

    protected List<String> a(boolean bl2) {
        Collection<auk> collection = this.d().c();
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        for (auk auk2 : collection) {
            if (bl2 && auk2.c().b()) continue;
            cfr_renamed_0.add(auk2.b());
        }
        return cfr_renamed_0;
    }

    protected List<String> e() {
        Collection<auk> collection = this.d().c();
        ArrayList cfr_renamed_0 = Lists.newArrayList();
        for (auk auk2 : collection) {
            if (auk2.c() != auu.c) continue;
            cfr_renamed_0.add(auk2.b());
        }
        return cfr_renamed_0;
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        if (stringArray[0].equalsIgnoreCase("players")) {
            if (stringArray.length > 1 && stringArray[1].equalsIgnoreCase("operation")) {
                return n2 == 2 || n2 == 5;
            }
            return n2 == 2;
        }
        if (stringArray[0].equalsIgnoreCase("teams")) {
            return n2 == 2;
        }
        return false;
    }
}

