/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 */
import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class p
extends i {
    @Override
    public String c() {
        return "achievement";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.achievement.usage";
    }

    @Override
    public void a(m m22, String[] stringArray) throws bz {
        if (stringArray.length < 2) {
            throw new cf("commands.achievement.usage", new Object[0]);
        }
        final mw mw2 = na.a(stringArray[1]);
        if (mw2 == null && !stringArray[1].equals("*")) {
            throw new bz("commands.achievement.unknownAchievement", stringArray[1]);
        }
        final lf cfr_renamed_0 = stringArray.length >= 3 ? p.a(m22, stringArray[2]) : p.b(m22);
        boolean cfr_renamed_2 = stringArray[0].equalsIgnoreCase("give");
        boolean cfr_renamed_4 = stringArray[0].equalsIgnoreCase("take");
        if (!cfr_renamed_2 && !cfr_renamed_4) {
            return;
        }
        if (mw2 == null) {
            m m22;
            if (cfr_renamed_2) {
                for (mq mq2 : mr.e) {
                    cfr_renamed_0.b(mq2);
                }
                p.a(m22, (k)this, "commands.achievement.give.success.all", cfr_renamed_0.e_());
            } else if (cfr_renamed_4) {
                for (mq mq3 : Lists.reverse(mr.e)) {
                    cfr_renamed_0.a(mq3);
                }
                p.a(m22, (k)this, "commands.achievement.take.success.all", cfr_renamed_0.e_());
            }
            return;
        }
        if (mw2 instanceof mq) {
            mq mq4 = (mq)mw2;
            if (cfr_renamed_2) {
                if (cfr_renamed_0.A().a(mq4)) {
                    throw new bz("commands.achievement.alreadyHave", cfr_renamed_0.e_(), mw2.j());
                }
                ArrayList arrayList = Lists.newArrayList();
                while (mq4.c != null && !cfr_renamed_0.A().a(mq4.c)) {
                    arrayList.add(mq4.c);
                    mq4 = mq4.c;
                }
                for (mq cfr_renamed_5 : Lists.reverse((List)arrayList)) {
                    cfr_renamed_0.b(cfr_renamed_5);
                }
            } else if (cfr_renamed_4) {
                if (!cfr_renamed_0.A().a(mq4)) {
                    throw new bz("commands.achievement.dontHave", cfr_renamed_0.e_(), mw2.j());
                }
                cfr_renamed_1 = Lists.newArrayList((Iterator)Iterators.filter(mr.e.iterator(), (Predicate)new Predicate<mq>(){

                    public boolean a(mq mq2) {
                        return cfr_renamed_0.A().a(mq2) && mq2 != mw2;
                    }

                    public /* synthetic */ boolean apply(Object object) {
                        return this.a((mq)object);
                    }
                }));
                cfr_renamed_1 = Lists.newArrayList((Iterable)cfr_renamed_1);
                Iterator iterator = cfr_renamed_1.iterator();
                while (iterator.hasNext()) {
                    mq mq5 = mq6 = (mq)iterator.next();
                    boolean cfr_renamed_6 = false;
                    while (mq5 != null) {
                        if (mq5 == mw2) {
                            cfr_renamed_6 = true;
                        }
                        mq5 = mq5.c;
                    }
                    if (cfr_renamed_6) continue;
                    mq5 = mq6;
                    while (mq5 != null) {
                        cfr_renamed_1.remove(mq6);
                        mq5 = mq5.c;
                    }
                }
                for (mq mq6 : cfr_renamed_1) {
                    cfr_renamed_0.a(mq6);
                }
            }
        }
        if (cfr_renamed_2) {
            cfr_renamed_0.b(mw2);
            p.a(m22, (k)this, "commands.achievement.give.success.one", cfr_renamed_0.e_(), mw2.j());
        } else if (cfr_renamed_4) {
            cfr_renamed_0.a(mw2);
            p.a(m22, (k)this, "commands.achievement.take.success.one", mw2.j(), cfr_renamed_0.e_());
        }
    }

    @Override
    public List<String> a(m m2, String[] stringArray2, cj cj2) {
        String[] stringArray2;
        if (stringArray2.length == 1) {
            return p.a(stringArray2, "give", "take");
        }
        if (stringArray2.length == 2) {
            ArrayList arrayList = Lists.newArrayList();
            for (mw mw2 : na.b) {
                arrayList.add(mw2.e);
            }
            return p.a(stringArray2, arrayList);
        }
        if (stringArray2.length == 3) {
            return p.a(stringArray2, MinecraftServer.N().K());
        }
        return null;
    }

    @Override
    public boolean b(String[] stringArray, int n2) {
        return n2 == 2;
    }
}

