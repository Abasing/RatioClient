/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.UZ;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.Vk;
import net.badlion.a.Wk;
import net.badlion.a.Wq;
import net.badlion.a.aBP;
import net.badlion.a.aqk;

public interface Wr {
    public int getWidth();

    public int getHeight();

    public Wk afJ();

    public boolean isButtonOccludedByOtherGui(int var1, int var2);

    public boolean afK();

    public VO afL();

    public int afM();

    public boolean afN();

    public boolean afO();

    public UZ afP();

    public Wq afQ();

    public boolean afR();

    public void dp(int var1);

    public void L(int var1, int var2, int var3);

    public Vg bb(int var1, int var2);

    public Vk afS();

    public void a(int var1, int var2, List<String> var3);

    @aBP
    public int getGuiLeft();

    public int afT();

    public boolean afU();

    public void afV();

    public void handleKeyPressOnState(aqk var1, char var2, int var3);

    public void handleMousePressOnState(aqk var1, int var2, int var3, int var4);

    public void setHoveredSlot(int var1);

    public boolean afW();

    public String afX();

    public Object afY();

    public int dq(int var1);
}

