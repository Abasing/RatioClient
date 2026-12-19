/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.Aw;
import net.badlion.a.IR;
import net.badlion.a.Iq;
import net.badlion.a.Ja;
import net.badlion.a.Jb;
import net.badlion.a.Jf;
import net.badlion.a.Jg;
import net.badlion.a.Jh;
import net.badlion.a.Ji;
import net.badlion.a.Jj;
import net.badlion.a.Jk;
import net.badlion.a.Jl;
import net.badlion.a.Jm;
import net.badlion.a.Jo;
import net.badlion.a.Ju;
import net.badlion.a.MT;
import net.badlion.a.WJ;
import net.badlion.a.aCN;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class Jw
extends IR {
    public Jw() {
        super("Classic");
        this.inputQuad = new Jh(new aCN(Integer.MIN_VALUE));
        this.elementQuad = new Jh(new aCN(0x4D000000));
        this.containerQuad = new Jh(new aCN(Integer.MIN_VALUE));
        this.footerQuad = new Jh(new aCN(0x66000000));
        this.headerQuad = new Jh(new aCN(-1308622848));
        this.backgroundQuad = new Jh(new aCN(-1));
        this.bannerQuad = new Jh(new aCN(-1308622848));
        this.bannerDividerQuad = new Jh(new aCN(-1304609475));
        this.horizontalDividerQuad = new Jh(new aCN(-5592406));
        this.sectionQuad = new Jh(new aCN(-1308622848));
        this.innerHeaderQuad = new Jh(new aCN(Integer.MIN_VALUE));
        this.borderColorQuad = new Jh(new aCN(-1));
        this.outlineData = new Jg(false);
        this.roundingData = new Ji(3.0f);
        this.shadowData = new Jk();
        this.selectedPillsData = new Jh(new aCN(-13948117));
        this.hoverPillsData = new Jh(new aCN(0x662B2B2B));
        this.placeholderTextData = new Jm(new aCN(0x33F6F6F6));
        this.textData = new Jm(new aCN(-1), MT.MINECRAFT);
        this.headerTextData = new Jm(new aCN(-1), MT.FJALLA_ONE);
        this.unselectedTextData = new Jm(new aCN(-2130706433));
        this.scrollbarData = new Jj(new aCN(-14671840), new aCN(-4144960), Jj.a.CLASSIC, false);
        WJ wJ2 = db.jd.dY("blc/textures/gui/icon/classic-background.png");
        this.toggleSwitchData = new Jo(Aw.a.SQUARE, null, wJ2, new aCN(-1), new aCN(-2130706433), new aCN(-9145228), new aCN(-14826497));
        this.sliderData = new Jl(Iq.b.SQUARE, wJ2, new aCN(-9145228), new aCN(-1));
        this.dropdownData = new Jb(new aCN(-15461356), new aCN(0x33000000), new MutableBoolean(true), new aCN(0x332B2B2B), new Jg());
        this.buttonRenderer = Ja.a.CLASSIC;
        this.primaryButtonData = new Ja(new aCN(-9342607), new aCN(-8023860), new aCN(-1));
        this.keybindData = new Jf(new aCN(-1241513984), new aCN(-592138));
        this.rightClickData = new Ju(new aCN(-1090519040), new aCN(435615478), new aCN(-7368817));
    }
}

