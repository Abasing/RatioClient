/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;

public class XC {
    public static final Map<String, Integer> aOh = new HashMap<String, Integer>();
    public static final Map<Integer, Integer> aOi = new HashMap<Integer, Integer>();
    public static final Map<Integer, Integer> aOj = new HashMap<Integer, Integer>();

    private static void r(String string, int n2) {
        XC.d(string, n2, -1);
    }

    private static void d(String string, int n2, int n3) {
        aOh.put(string, n3);
        aOi.put(n3, n2);
        aOj.put(n2, n3);
    }

    public static int eI(String string) {
        Integer n2 = aOh.get(string);
        return n2 == null ? -1 : n2;
    }

    public static int dR(int n2) {
        Integer n3 = aOi.get(n2);
        return n3 == null ? -1 : n3;
    }

    public static int dS(int n2) {
        Integer n3 = aOj.get(n2);
        return n3 == null ? -1 : n3;
    }

    static {
        XC.d("key.keyboard.unknown", -1, 0);
        XC.d("key.mouse.left", -100, -100);
        XC.d("key.mouse.right", -99, -99);
        XC.d("key.mouse.middle", -98, -98);
        XC.d("key.mouse.4", -97, -97);
        XC.d("key.mouse.5", -96, -96);
        XC.d("key.mouse.6", -95, -95);
        XC.d("key.mouse.7", -94, -94);
        XC.d("key.mouse.8", -93, -93);
        XC.d("key.keyboard.0", 48, 11);
        XC.d("key.keyboard.1", 49, 2);
        XC.d("key.keyboard.2", 50, 3);
        XC.d("key.keyboard.3", 51, 4);
        XC.d("key.keyboard.4", 52, 5);
        XC.d("key.keyboard.5", 53, 6);
        XC.d("key.keyboard.6", 54, 7);
        XC.d("key.keyboard.7", 55, 8);
        XC.d("key.keyboard.8", 56, 9);
        XC.d("key.keyboard.9", 57, 10);
        XC.d("key.keyboard.a", 65, 30);
        XC.d("key.keyboard.b", 66, 48);
        XC.d("key.keyboard.c", 67, 46);
        XC.d("key.keyboard.d", 68, 32);
        XC.d("key.keyboard.e", 69, 18);
        XC.d("key.keyboard.f", 70, 33);
        XC.d("key.keyboard.g", 71, 34);
        XC.d("key.keyboard.h", 72, 35);
        XC.d("key.keyboard.i", 73, 23);
        XC.d("key.keyboard.j", 74, 36);
        XC.d("key.keyboard.k", 75, 37);
        XC.d("key.keyboard.l", 76, 38);
        XC.d("key.keyboard.m", 77, 50);
        XC.d("key.keyboard.n", 78, 49);
        XC.d("key.keyboard.o", 79, 24);
        XC.d("key.keyboard.p", 80, 25);
        XC.d("key.keyboard.q", 81, 16);
        XC.d("key.keyboard.r", 82, 19);
        XC.d("key.keyboard.s", 83, 31);
        XC.d("key.keyboard.t", 84, 20);
        XC.d("key.keyboard.u", 85, 22);
        XC.d("key.keyboard.v", 86, 47);
        XC.d("key.keyboard.w", 87, 17);
        XC.d("key.keyboard.x", 88, 45);
        XC.d("key.keyboard.y", 89, 21);
        XC.d("key.keyboard.z", 90, 44);
        XC.d("key.keyboard.f1", 290, 59);
        XC.d("key.keyboard.f2", 291, 60);
        XC.d("key.keyboard.f3", 292, 61);
        XC.d("key.keyboard.f4", 293, 62);
        XC.d("key.keyboard.f5", 294, 63);
        XC.d("key.keyboard.f6", 295, 64);
        XC.d("key.keyboard.f7", 296, 65);
        XC.d("key.keyboard.f8", 297, 66);
        XC.d("key.keyboard.f9", 298, 67);
        XC.d("key.keyboard.f10", 299, 68);
        XC.d("key.keyboard.f11", 300, 87);
        XC.d("key.keyboard.f12", 301, 88);
        XC.d("key.keyboard.f13", 302, 100);
        XC.d("key.keyboard.f14", 303, 101);
        XC.d("key.keyboard.f15", 304, 102);
        XC.d("key.keyboard.f16", 305, 103);
        XC.d("key.keyboard.f17", 306, 104);
        XC.d("key.keyboard.f18", 307, 105);
        XC.d("key.keyboard.f19", 308, 113);
        XC.r("key.keyboard.f20", 309);
        XC.r("key.keyboard.f21", 310);
        XC.r("key.keyboard.f22", 311);
        XC.r("key.keyboard.f23", 312);
        XC.r("key.keyboard.f24", 313);
        XC.r("key.keyboard.f25", 314);
        XC.d("key.keyboard.num.lock", 282, 69);
        XC.d("key.keyboard.keypad.0", 320, 82);
        XC.d("key.keyboard.keypad.1", 321, 79);
        XC.d("key.keyboard.keypad.2", 322, 80);
        XC.d("key.keyboard.keypad.3", 323, 81);
        XC.d("key.keyboard.keypad.4", 324, 75);
        XC.d("key.keyboard.keypad.5", 325, 76);
        XC.d("key.keyboard.keypad.6", 326, 77);
        XC.d("key.keyboard.keypad.7", 327, 71);
        XC.d("key.keyboard.keypad.8", 328, 72);
        XC.d("key.keyboard.keypad.9", 329, 73);
        XC.d("key.keyboard.keypad.add", 334, 78);
        XC.d("key.keyboard.keypad.decimal", 330, 83);
        XC.d("key.keyboard.keypad.enter", 335, 156);
        XC.d("key.keyboard.keypad.equal", 336, 141);
        XC.d("key.keyboard.keypad.multiply", 332, 55);
        XC.d("key.keyboard.keypad.divide", 331, 181);
        XC.d("key.keyboard.keypad.subtract", 333, 74);
        XC.d("key.keyboard.down", 264, 208);
        XC.d("key.keyboard.left", 263, 203);
        XC.d("key.keyboard.right", 262, 205);
        XC.d("key.keyboard.up", 265, 200);
        XC.d("key.keyboard.apostrophe", 39, 40);
        XC.d("key.keyboard.backslash", 92, 43);
        XC.d("key.keyboard.comma", 44, 51);
        XC.d("key.keyboard.equal", 61, 13);
        XC.d("key.keyboard.grave.accent", 96, 41);
        XC.d("key.keyboard.left.bracket", 91, 26);
        XC.d("key.keyboard.minus", 45, 12);
        XC.d("key.keyboard.period", 46, 52);
        XC.d("key.keyboard.right.bracket", 93, 27);
        XC.d("key.keyboard.semicolon", 59, 39);
        XC.d("key.keyboard.slash", 47, 53);
        XC.d("key.keyboard.space", 32, 57);
        XC.d("key.keyboard.tab", 258, 15);
        XC.d("key.keyboard.left.alt", 342, 56);
        XC.d("key.keyboard.left.control", 341, 29);
        XC.d("key.keyboard.left.shift", 340, 42);
        XC.d("key.keyboard.left.win", 343, 219);
        XC.d("key.keyboard.right.alt", 346, 184);
        XC.d("key.keyboard.right.control", 345, 157);
        XC.d("key.keyboard.right.shift", 344, 54);
        XC.d("key.keyboard.right.win", 347, 220);
        XC.d("key.keyboard.enter", 257, 28);
        XC.d("key.keyboard.escape", 256, 1);
        XC.d("key.keyboard.backspace", 259, 14);
        XC.d("key.keyboard.delete", 261, 211);
        XC.d("key.keyboard.end", 269, 207);
        XC.d("key.keyboard.home", 268, 199);
        XC.d("key.keyboard.insert", 260, 210);
        XC.d("key.keyboard.page.down", 267, 209);
        XC.d("key.keyboard.page.up", 266, 201);
        XC.d("key.keyboard.caps.lock", 280, 58);
        XC.r("key.keyboard.pause", 284);
        XC.d("key.keyboard.scroll.lock", 281, 70);
        XC.r("key.keyboard.menu", 348);
        XC.r("key.keyboard.print.screen", 283);
        XC.r("key.keyboard.world.1", 161);
        XC.r("key.keyboard.world.2", 162);
    }
}

