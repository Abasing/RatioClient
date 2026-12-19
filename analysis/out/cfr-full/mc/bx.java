/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import net.minecraft.server.MinecraftServer;

public class bx
extends i {
    @Override
    public String c() {
        return "worldborder";
    }

    @Override
    public int a() {
        return 2;
    }

    @Override
    public String c(m m2) {
        return "commands.worldborder.usage";
    }

    @Override
    public void a(m m2, String[] stringArray2) throws bz {
        String[] stringArray2;
        if (stringArray2.length < 1) {
            throw new cf("commands.worldborder.usage", new Object[0]);
        }
        ams ams2 = this.d();
        if (stringArray2[0].equals("set")) {
            if (stringArray2.length != 2 && stringArray2.length != 3) {
                throw new cf("commands.worldborder.set.usage", new Object[0]);
            }
            double d2 = ams2.j();
            cfr_renamed_1 = bx.a(stringArray2[1], 1.0, 6.0E7);
            long l2 = cfr_renamed_1 = stringArray2.length > 2 ? bx.a(stringArray2[2], 0L, 9223372036854775L) * 1000L : 0L;
            if (cfr_renamed_1 > 0L) {
                ams2.a(d2, cfr_renamed_1, cfr_renamed_1);
                if (d2 > cfr_renamed_1) {
                    bx.a(m2, (k)this, "commands.worldborder.setSlowly.shrink.success", String.format("%.1f", cfr_renamed_1), String.format("%.1f", d2), Long.toString(cfr_renamed_1 / 1000L));
                } else {
                    bx.a(m2, (k)this, "commands.worldborder.setSlowly.grow.success", String.format("%.1f", cfr_renamed_1), String.format("%.1f", d2), Long.toString(cfr_renamed_1 / 1000L));
                }
            } else {
                ams2.a(cfr_renamed_1);
                bx.a(m2, (k)this, "commands.worldborder.set.success", String.format("%.1f", cfr_renamed_1), String.format("%.1f", d2));
            }
        } else if (stringArray2[0].equals("add")) {
            if (stringArray2.length != 2 && stringArray2.length != 3) {
                throw new cf("commands.worldborder.add.usage", new Object[0]);
            }
            double d3 = ams2.h();
            cfr_renamed_1 = d3 + bx.a(stringArray2[1], -d3, 6.0E7 - d3);
            long cfr_renamed_0 = ams2.i() + (stringArray2.length > 2 ? bx.a(stringArray2[2], 0L, 9223372036854775L) * 1000L : 0L);
            if (cfr_renamed_0 > 0L) {
                ams2.a(d3, cfr_renamed_1, cfr_renamed_0);
                if (d3 > cfr_renamed_1) {
                    bx.a(m2, (k)this, "commands.worldborder.setSlowly.shrink.success", String.format("%.1f", cfr_renamed_1), String.format("%.1f", d3), Long.toString(cfr_renamed_0 / 1000L));
                } else {
                    bx.a(m2, (k)this, "commands.worldborder.setSlowly.grow.success", String.format("%.1f", cfr_renamed_1), String.format("%.1f", d3), Long.toString(cfr_renamed_0 / 1000L));
                }
            } else {
                ams2.a(cfr_renamed_1);
                bx.a(m2, (k)this, "commands.worldborder.set.success", String.format("%.1f", cfr_renamed_1), String.format("%.1f", d3));
            }
        } else if (stringArray2[0].equals("center")) {
            if (stringArray2.length != 3) {
                throw new cf("commands.worldborder.center.usage", new Object[0]);
            }
            cj cfr_renamed_2 = m2.c();
            cfr_renamed_1 = bx.b((double)cfr_renamed_2.n() + 0.5, stringArray2[1], true);
            cfr_renamed_1 = bx.b((double)cfr_renamed_2.p() + 0.5, stringArray2[2], true);
            ams2.c(cfr_renamed_1, cfr_renamed_1);
            bx.a(m2, (k)this, "commands.worldborder.center.success", cfr_renamed_1, cfr_renamed_1);
        } else if (stringArray2[0].equals("damage")) {
            if (stringArray2.length < 2) {
                throw new cf("commands.worldborder.damage.usage", new Object[0]);
            }
            if (stringArray2[1].equals("buffer")) {
                if (stringArray2.length != 3) {
                    throw new cf("commands.worldborder.damage.buffer.usage", new Object[0]);
                }
                cfr_renamed_1 = bx.a(stringArray2[2], 0.0);
                cfr_renamed_1 = ams2.m();
                ams2.b(cfr_renamed_1);
                bx.a(m2, (k)this, "commands.worldborder.damage.buffer.success", String.format("%.1f", cfr_renamed_1), String.format("%.1f", cfr_renamed_1));
            } else if (stringArray2[1].equals("amount")) {
                if (stringArray2.length != 3) {
                    throw new cf("commands.worldborder.damage.amount.usage", new Object[0]);
                }
                cfr_renamed_1 = bx.a(stringArray2[2], 0.0);
                cfr_renamed_1 = ams2.n();
                ams2.c(cfr_renamed_1);
                bx.a(m2, (k)this, "commands.worldborder.damage.amount.success", String.format("%.2f", cfr_renamed_1), String.format("%.2f", cfr_renamed_1));
            }
        } else if (stringArray2[0].equals("warning")) {
            if (stringArray2.length < 2) {
                throw new cf("commands.worldborder.warning.usage", new Object[0]);
            }
            int cfr_renamed_4 = bx.a(stringArray2[2], 0);
            if (stringArray2[1].equals("time")) {
                if (stringArray2.length != 3) {
                    throw new cf("commands.worldborder.warning.time.usage", new Object[0]);
                }
                int n2 = ams2.p();
                ams2.b(cfr_renamed_4);
                bx.a(m2, (k)this, "commands.worldborder.warning.time.success", cfr_renamed_4, n2);
            } else if (stringArray2[1].equals("distance")) {
                if (stringArray2.length != 3) {
                    throw new cf("commands.worldborder.warning.distance.usage", new Object[0]);
                }
                int n3 = ams2.q();
                ams2.c(cfr_renamed_4);
                bx.a(m2, (k)this, "commands.worldborder.warning.distance.success", cfr_renamed_4, n3);
            }
        } else if (stringArray2[0].equals("get")) {
            double d4 = ams2.h();
            m2.a(n.a.e, ns.c(d4 + 0.5));
            m2.a(new fb("commands.worldborder.get.success", String.format("%.0f", d4)));
        } else {
            throw new cf("commands.worldborder.usage", new Object[0]);
        }
    }

    protected ams d() {
        return MinecraftServer.N().d[0].af();
    }

    @Override
    public List<String> a(m m2, String[] stringArray, cj cj2) {
        if (stringArray.length == 1) {
            return bx.a(stringArray, "set", "center", "damage", "warning", "add", "get");
        }
        if (stringArray.length == 2 && stringArray[0].equals("damage")) {
            return bx.a(stringArray, "buffer", "amount");
        }
        if (stringArray.length >= 2 && stringArray.length <= 3 && stringArray[0].equals("center")) {
            return bx.b(stringArray, 1, cj2);
        }
        if (stringArray.length == 2 && stringArray[0].equals("warning")) {
            return bx.a(stringArray, "time", "distance");
        }
        return null;
    }
}

