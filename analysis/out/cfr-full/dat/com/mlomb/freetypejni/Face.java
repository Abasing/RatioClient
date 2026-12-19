/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.CharMap;
import com.mlomb.freetypejni.FreeType;
import com.mlomb.freetypejni.FreeTypeConstants;
import com.mlomb.freetypejni.GlyphSlot;
import com.mlomb.freetypejni.Kerning;
import com.mlomb.freetypejni.Size;
import com.mlomb.freetypejni.SizeRequest;
import com.mlomb.freetypejni.Utils;
import java.nio.ByteBuffer;

public class Face
extends Utils.Pointer {
    private ByteBuffer data;

    public Face(long l2) {
        super(l2);
    }

    public Face(long l2, ByteBuffer byteBuffer) {
        super(l2);
        this.data = byteBuffer;
    }

    public boolean delete() {
        if (this.data != null) {
            Utils.deleteBuffer(this.data);
        }
        return FreeType.FT_Done_Face(this.pointer);
    }

    public int getAscender() {
        return FreeType.FT_Face_Get_ascender(this.pointer);
    }

    public int getDescender() {
        return FreeType.FT_Face_Get_descender(this.pointer);
    }

    public long getFaceFlags() {
        return FreeType.FT_Face_Get_face_flags(this.pointer);
    }

    public int getFaceIndex() {
        return FreeType.FT_Face_Get_face_index(this.pointer);
    }

    public String getFamilyName() {
        return FreeType.FT_Face_Get_family_name(this.pointer);
    }

    public int getHeight() {
        return FreeType.FT_Face_Get_heigth(this.pointer);
    }

    public int getMaxAdvanceHeight() {
        return FreeType.FT_Face_Get_max_advance_height(this.pointer);
    }

    public int getMaxAdvanceWidth() {
        return FreeType.FT_Face_Get_max_advance_width(this.pointer);
    }

    public int getNumFaces() {
        return FreeType.FT_Face_Get_num_faces(this.pointer);
    }

    public int getNumGlyphs() {
        return FreeType.FT_Face_Get_num_glyphs(this.pointer);
    }

    public long getStyleFlags() {
        return FreeType.FT_Face_Get_style_flags(this.pointer);
    }

    public String getStyleName() {
        return FreeType.FT_Face_Get_style_name(this.pointer);
    }

    public int getUnderlinePosition() {
        return FreeType.FT_Face_Get_underline_position(this.pointer);
    }

    public int getUnderlineThickness() {
        return FreeType.FT_Face_Get_underline_thickness(this.pointer);
    }

    public int getUnitsPerEM() {
        return FreeType.FT_Face_Get_units_per_EM(this.pointer);
    }

    public int getCharIndex(int n2) {
        return FreeType.FT_Get_Char_Index(this.pointer, n2);
    }

    public boolean hasKerning() {
        return FreeType.FT_HAS_KERNING(this.pointer);
    }

    public boolean selectSize(int n2) {
        return FreeType.FT_Select_Size(this.pointer, n2);
    }

    public boolean setCharSize(int n2, int n3, int n4, int n5) {
        return FreeType.FT_Set_Char_Size(this.pointer, n2, n3, n4, n5);
    }

    public boolean loadGlyph(int n2, int n3) {
        return FreeType.FT_Load_Glyph(this.pointer, n2, n3);
    }

    public boolean loadChar(char c2, int n2) {
        return FreeType.FT_Load_Char(this.pointer, c2, n2);
    }

    public Kerning getKerning(char c2, char c3) {
        return this.getKerning(c2, c3, FreeTypeConstants.FT_Kerning_Mode.FT_KERNING_DEFAULT);
    }

    public Kerning getKerning(char c2, char c3, FreeTypeConstants.FT_Kerning_Mode fT_Kerning_Mode) {
        return FreeType.FT_Face_Get_Kerning(this.pointer, c2, c3, fT_Kerning_Mode.ordinal());
    }

    public boolean setPixelSizes(float f2, float f3) {
        return FreeType.FT_Set_Pixel_Sizes(this.pointer, f2, f3);
    }

    public GlyphSlot getGlyphSlot() {
        long l2 = FreeType.FT_Face_Get_glyph(this.pointer);
        if (l2 <= 0L) {
            return null;
        }
        return new GlyphSlot(l2);
    }

    public Size getSize() {
        long l2 = FreeType.FT_Face_Get_size(this.pointer);
        if (l2 <= 0L) {
            return null;
        }
        return new Size(l2);
    }

    public boolean checkTrueTypePatents() {
        return FreeType.FT_Face_CheckTrueTypePatents(this.pointer);
    }

    public boolean setUnpatentedHinting(boolean bl2) {
        return FreeType.FT_Face_SetUnpatentedHinting(this.pointer, bl2);
    }

    public boolean referenceFace() {
        return FreeType.FT_Reference_Face(this.pointer);
    }

    public boolean requestSize(SizeRequest sizeRequest) {
        return FreeType.FT_Request_Size(this.pointer, sizeRequest);
    }

    public int[] getFirstChar() {
        return FreeType.FT_Get_First_Char(this.pointer);
    }

    public int getFirstCharAsCharcode() {
        return this.getFirstChar()[0];
    }

    public int getFirstCharAsGlyphIndex() {
        return this.getFirstChar()[1];
    }

    public int getNextChar(long l2) {
        return FreeType.FT_Get_Next_Char(this.pointer, l2);
    }

    public int getGlyphIndexByName(String string) {
        return FreeType.FT_Get_Name_Index(this.pointer, string);
    }

    public long getTrackKerning(int n2, int n3) {
        return FreeType.FT_Get_Track_Kerning(this.pointer, n2, n3);
    }

    public String getGlyphName(int n2) {
        return FreeType.FT_Get_Glyph_Name(this.pointer, n2);
    }

    public String getPostscriptName() {
        return FreeType.FT_Get_Postscript_Name(this.pointer);
    }

    public boolean selectCharmap(int n2) {
        return FreeType.FT_Select_Charmap(this.pointer, n2);
    }

    public boolean setCharmap(CharMap charMap) {
        return FreeType.FT_Set_Charmap(this.pointer, charMap.getPointer());
    }

    public short getFSTypeFlags() {
        return FreeType.FT_Get_FSType_Flags(this.pointer);
    }

    public void rotate(double d2) {
        FreeType.FT_Face_Rotate(this.pointer, d2);
    }
}

