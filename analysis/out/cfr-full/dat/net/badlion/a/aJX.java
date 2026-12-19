/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.LC;
import net.badlion.a.UV;
import net.badlion.a.UW;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.ais;
import net.badlion.a.ajg;
import net.badlion.a.alH;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;

public class ajx
implements ajg {
    @Override
    public void k(String[] stringArray) {
        ais ais2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
        Optional<alH> optional = ais.biq.aMF();
        if (!optional.isPresent() || !optional.get().aLS()) {
            Xl xl2 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Current room id is unknown", new Object[]{WY.AQUA, WY.RED}));
            db.minecraft.UP().f(xl2);
            return;
        }
        if (stringArray.length == 1) {
            stringArray = new String[]{"whitelist", "list"};
        }
        String string = optional.get().aLM();
        if (stringArray.length >= 3) {
            string = stringArray[2];
        }
        switch (stringArray[1].toLowerCase(Locale.ROOT)) {
            case "list": {
                string = optional.get().aLM();
                Xl xl3 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Room whitelist: ", new Object[]{WY.AQUA, WY.GREEN}));
                if (!ais2.dungeonRoutesRoomWhitelist.contains(string)) {
                    xl3.s(ab.a("[ADD THIS ROOM]", WY.YELLOW).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to add", new Object[0]))).b(UV.a.RUN_COMMAND, "/route whitelist add"));
                } else {
                    xl3.s(ab.a("[REMOVE THIS ROOM]", WY.YELLOW).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to add", new Object[0]))).b(UV.a.RUN_COMMAND, "/route whitelist remove"));
                }
                for (String string2 : ais2.dungeonRoutesRoomWhitelist) {
                    xl3.s(ab.mr("\n" + (Object)((Object)WY.GRAY) + " - "));
                    xl3.s(ab.a("[X]", WY.RED).b(UW.a.SHOW_TEXT, ab.mr(LC.b("Click to remove", new Object[0]))).b(UV.a.RUN_COMMAND, "/route whitelist remove " + string2));
                    xl3.s(ab.mr(" " + string2));
                }
                db.minecraft.UP().f(xl3);
                return;
            }
            case "add": {
                if (ais2.dungeonRoutesRoomWhitelist.add(string)) {
                    Xl xl4 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully added {2} to the route room whitelist!", new Object[]{WY.AQUA, WY.GREEN, string}));
                    db.minecraft.UP().f(xl4);
                } else {
                    Xl xl5 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to add room to whitelist: Room is already whitelisted!", new Object[]{WY.AQUA, WY.RED}));
                    db.minecraft.UP().f(xl5);
                }
                return;
            }
            case "remove": {
                if (ais2.dungeonRoutesRoomWhitelist.remove(string)) {
                    Xl xl6 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully removed {2} from the route room whitelist!", new Object[]{WY.AQUA, WY.GREEN, string}));
                    db.minecraft.UP().f(xl6);
                } else {
                    Xl xl7 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to remove room from whitelist: Room is not currently whitelisted!", new Object[]{WY.AQUA, WY.RED}));
                    db.minecraft.UP().f(xl7);
                }
                return;
            }
            case "clear": {
                if (!ais2.dungeonRoutesRoomWhitelist.isEmpty()) {
                    ais2.dungeonRoutesRoomWhitelist.clear();
                    Xl xl8 = ab.mr(LC.b("{0}[BLC] {1}\u2714 Successfully cleared the route room whitelist!", new Object[]{WY.AQUA, WY.GREEN}));
                    db.minecraft.UP().f(xl8);
                } else {
                    Xl xl9 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to clear the route room whitelist: Whitelist is already empty!", new Object[]{WY.AQUA, WY.RED}));
                    db.minecraft.UP().f(xl9);
                }
                return;
            }
        }
        Xl xl10 = ab.mr(LC.b("{0}[BLC] {1}\u2715 Failed to run command: Unknown argument value: {2}{3}", new Object[]{WY.AQUA, WY.RED, WY.YELLOW, stringArray[1]}));
        db.minecraft.UP().f(xl10);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("list", "add", "remove", "clear");
        }
        return Stream.empty();
    }
}

