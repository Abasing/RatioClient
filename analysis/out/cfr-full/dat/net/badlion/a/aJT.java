/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.a;

import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.LC;
import net.badlion.a.UV;
import net.badlion.a.UW;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.aje;
import net.badlion.a.ajg;
import net.badlion.a.amb;
import net.badlion.a.amh;
import net.badlion.a.amq;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;
import org.joml.Vector3d;

public class ajt
implements ajg {
    /*
     * Recovered potentially malformed switches.  Disable with '--allowmalformedswitch false'
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(String[] var1_1) {
        var2_2 = ais.biq.aMF();
        if (!var2_2.isPresent() || !var2_2.get().aLS()) {
            var3_3 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(var3_3);
            return;
        }
        var3_4 = ais.biq.aMJ();
        if (!var3_4.isPresent()) {
            var4_5 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: No route currently active", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
            db.minecraft.UP().f(var4_5);
            return;
        }
        if (var1_1.length >= 2) {
            var4_6 = ais.biq.aMy().anyMatch((Predicate<amb>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, a(java.util.Optional net.badlion.a.amb ), (Lnet/badlion/a/amb;)Z)(var3_4));
            if (!var4_6) {
                var5_8 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Route is default and therefore not modifiable, see {2}/route clone [name]{1} to create a modifiable copy of the route", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                db.minecraft.UP().f(var5_8);
                return;
            }
            var5_9 = var1_1[1];
            var6_10 = var5_9;
            var7_11 = -1;
            switch (var6_10.hashCode()) {
                case -1660490692: {
                    if (!var6_10.equals("swaponlocked")) break;
                    var7_11 = 0;
                    break;
                }
                case -505017823: {
                    if (!var6_10.equals("hologram")) break;
                    var7_11 = 1;
                    break;
                }
            }
            block8 : switch (var7_11) {
                case 0: {
                    if (var1_1.length == 2) {
                        var8_12 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta swaponlocked [null|<value>]", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                        db.minecraft.UP().f(var8_12);
                        return;
                    }
                    var8_13 = var1_1[2];
                    var8_13 = var8_13.equals("null") != false ? null : aje.gw((String)var8_13);
                    try {
                        var3_4.get().aMX().swapOnLocked = var8_13;
                        ais.biq.a(var2_2.get().aLM(), var3_4.get().aMW());
                        ais.biq.a(var3_4.get().aMW(), var2_2.get().aLM(), var3_4.get().aMW().aMm());
                        ais.biq.f(var3_4.get());
                        var9_16 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Set route sectionmeta SwapOnLocked to: ", new Object[]{WY.AQUA, WY.GREEN}));
                        var9_16.s(aje.a((String)var8_13, var2_2.get()));
                        db.minecraft.UP().f((Xl)var9_16);
                        break;
                    }
                    catch (IOException var9_17) {
                        var10_18 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{WY.AQUA, WY.RED, var9_17.getMessage()}));
                        db.minecraft.UP().f(var10_18);
                        return;
                    }
                }
                case 1: {
                    if (var1_1.length == 2) {
                        var8_14 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta hologram [add|remove]", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                        db.minecraft.UP().f(var8_14);
                        return;
                    }
                    var9_16 = var8_13 = var1_1[2];
                    var10_19 = -1;
                    switch (var9_16.hashCode()) {
                        case 96417: {
                            if (!var9_16.equals("add")) break;
                            var10_19 = 0;
                            break;
                        }
                        case -934610812: {
                            if (!var9_16.equals("remove")) break;
                            var10_19 = 1;
                            break;
                        }
                    }
                    switch (var10_19) {
                        case 0: {
                            if (var1_1.length == 3) {
                                var11_20 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta hologram add [text]", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                                db.minecraft.UP().f(var11_20);
                                return;
                            }
                            var11_21 = db.minecraft.UP();
                            var12_24 = Arrays.stream(var1_1).skip(3L).collect(Collectors.joining(" "));
                            var13_27 = (int)Math.floor(var11_21.lO());
                            var14_30 = (int)Math.floor(var11_21.lP());
                            var15_33 = (int)Math.floor(var11_21.lQ());
                            var16_35 = var3_4.get().aMX().aNd();
                            var17_36 = var2_2.get().ae(var13_27, var14_30, var15_33);
                            var16_35.add(new amq.a(WY.getTextWithFormattingCodesFromAmpersand(var12_24), new Vector3d((double)var17_36[0], (double)var17_36[1], (double)var17_36[2])));
                            try {
                                ais.biq.a(var2_2.get().aLM(), var3_4.get().aMW());
                                ais.biq.a(var3_4.get().aMW(), var2_2.get().aLM(), var3_4.get().aMW().aMm());
                                ais.biq.f(var3_4.get());
                                var18_37 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Added new hologram to section meta: ", new Object[]{WY.AQUA, WY.GREEN}));
                                var18_37.s(aje.a(var16_35.get(var16_35.size() - 1)));
                                db.minecraft.UP().f(var18_37);
                                break block8;
                            }
                            catch (IOException var18_38) {
                                var19_39 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{WY.AQUA, WY.RED, var18_38.getMessage()}));
                                db.minecraft.UP().f(var19_39);
                                return;
                            }
                        }
                        case 1: {
                            if (var1_1.length == 3) {
                                var11_22 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta hologram remove [id]", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                                db.minecraft.UP().f(var11_22);
                                return;
                            }
                            var11_21 = var1_1[3];
                            try {
                                var12_25 = Integer.parseInt((String)var11_21);
                                var13_28 = var3_4.get().aMX().aNd().remove(var12_25);
                                try {
                                    ais.biq.a(var2_2.get().aLM(), var3_4.get().aMW());
                                    ais.biq.a(var3_4.get().aMW(), var2_2.get().aLM(), var3_4.get().aMW().aMm());
                                    ais.biq.f(var3_4.get());
                                    var14_31 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Removed hologram from section meta: ", new Object[]{WY.AQUA, WY.GREEN}));
                                    var14_31.s(aje.a(var13_28));
                                    db.minecraft.UP().f(var14_31);
                                    ** break;
                                }
                                catch (IOException var14_32) {
                                    var15_34 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{WY.AQUA, WY.RED, var14_32.getMessage()}));
                                    db.minecraft.UP().f(var15_34);
                                    return;
lbl120:
                                    // 1 sources

                                    break block8;
                                }
                            }
                            catch (NumberFormatException var12_26) {
                                var13_29 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: id must be a number", new Object[]{WY.AQUA, WY.RED}));
                                db.minecraft.UP().f(var13_29);
                                return;
                            }
                        }
                    }
                    var11_23 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta hologram [add|remove]", new Object[]{WY.AQUA, WY.RED, WY.YELLOW}));
                    db.minecraft.UP().f(var11_23);
                    return;
                }
                default: {
                    var8_15 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Unknown meta value: {2}{3}", new Object[]{WY.AQUA, WY.RED, WY.YELLOW, var5_9}));
                    db.minecraft.UP().f(var8_15);
                    return;
                }
            }
        }
        var4_7 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Meta for current section: (", new Object[]{WY.AQUA, WY.GREEN}));
        var4_7.s(aje.a(var3_4.get().aMW(), var2_2.get().aLM(), WY.WHITE));
        var4_7.s(ab.mr((Object)WY.GRAY + ":" + (Object)WY.WHITE + var3_4.get().getIndex()));
        var4_7.s(ab.a(")", WY.GREEN));
        var5_9 = var3_4.get().aMX().swapOnLocked;
        var4_7.s(ab.mr(LC.b("\n{0} - {1}SwapOnLocked{0}: ", new Object[]{WY.GRAY, WY.YELLOW})));
        var4_7.s(aje.a(var5_9, var2_2.get()));
        var4_7.s(ab.mp(" "));
        var4_7.s(ab.a("[EDIT]", WY.GRAY).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to modify", new Object[0]))).b(UV.a.SUGGEST_COMMAND, "/route sectionmeta swaponlocked "));
        if (var5_9 != null) {
            var4_7.s(ab.mp(" "));
            var4_7.s(ab.a("[REMOVE]", WY.GRAY).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to remove", new Object[0]))).b(UV.a.RUN_COMMAND, "/route sectionmeta swaponlocked null"));
        }
        var6_10 = var3_4.get().aMX().aNd();
        var4_7.s(ab.mr(LC.b("\n{0} - {1}Holograms{0}: ", new Object[]{WY.GRAY, WY.YELLOW})));
        var4_7.s(ab.a("[ADD]", WY.GRAY).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to add", new Object[0]))).b(UV.a.SUGGEST_COMMAND, "/route sectionmeta hologram add "));
        var7_11 = 0;
        var8_13 = var6_10.iterator();
        while (true) {
            if (!var8_13.hasNext()) {
                db.minecraft.UP().f(var4_7);
                return;
            }
            var9_16 = (amq.a)var8_13.next();
            var4_7.s(ab.mr(String.format("\n    %s: ", new Object[]{WY.GRAY.toString() + var7_11})));
            var4_7.s(aje.a((amq.a)var9_16));
            var4_7.s(ab.mp(" "));
            var4_7.s(ab.a("[REMOVE]", WY.GRAY).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to remove", new Object[0]))).b(UV.a.RUN_COMMAND, "/route sectionmeta hologram remove " + var7_11));
            ++var7_11;
        }
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("swaponlocked", "hologram");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("swaponlocked")) {
            return Stream.of("null");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("hologram")) {
            return Stream.of("add", "remove");
        }
        return Stream.empty();
    }

    private static /* synthetic */ boolean a(Optional optional, amb amb2) {
        return amb2 == ((amh)optional.get()).aMW();
    }
}

