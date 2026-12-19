/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Color;
import java.util.List;
import net.badlion.a.Uu;
import net.badlion.clientcommon.util.W;

public class aep {
    public static Color a(Uu uu2, int n2) {
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        for (int i2 = 0; i2 < uu2.getWidth(); ++i2) {
            for (int i3 = 0; i3 < uu2.getHeight(); ++i3) {
                int n8 = uu2.bN(i2, i3);
                int n9 = W.getRed(n8);
                int n10 = W.getGreen(n8);
                int n11 = W.getBlue(n8);
                int n12 = W.getAlpha(n8);
                if (n12 <= n2) continue;
                n3 += n9;
                n4 += n10;
                n5 += n11;
                n6 += n12;
                ++n7;
            }
        }
        if (n7 == 0) {
            return null;
        }
        return new Color(n3 / n7, n4 / n7, n5 / n7, n6 / n7);
    }

    public static Color K(List<Color> list) {
        if (list.isEmpty()) {
            return Color.BLACK;
        }
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (Color color : list) {
            n2 += color.getRed();
            n3 += color.getGreen();
            n4 += color.getBlue();
            n5 += color.getAlpha();
        }
        return new Color(n2 / list.size(), n3 / list.size(), n4 / list.size(), n5 / list.size());
    }
}

