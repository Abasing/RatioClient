/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ObjectArrays
 */
package net.badlion.a;

import com.google.common.collect.ObjectArrays;

public class aic {
    public final a bgt;
    public final int width;
    public final int height;
    public final int bdS;
    public final int bgu;
    public final String bgv;
    public final String customCommand;

    public aic(a a2, int n2, int n3, int n4, int n5, String string, String string2) {
        this.bgt = a2;
        this.width = n2;
        this.height = n3;
        this.bdS = n4;
        this.bgu = n5;
        this.bgv = string;
        this.customCommand = string2;
    }

    public String[] getArgs() {
        String[] stringArray = this.bgt.getArgs();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringArray[i2] = stringArray[i2].replace("{width}", String.valueOf(this.width)).replace("{height}", String.valueOf(this.height)).replace("{fps}", String.valueOf(this.bdS)).replace("{bitrate}", String.valueOf(this.bgu)).replace("{movieName}", this.bgv);
        }
        return stringArray;
    }

    public static enum a {
        MP4_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} -pix_fmt yuv420p {movieName}.mp4"),
        MP4_HIGH("-c:v libx264 -preset ultrafast -qp 18 -pix_fmt yuv420p {movieName}.mp4"),
        MP4_MEDIUM("-c:v libx264 -preset ultrafast -qp 20 -pix_fmt yuv420p {movieName}.mp4"),
        MP4_LOW("-c:v libx264 -preset ultrafast -qp 25 -pix_fmt yuv420p {movieName}.mp4"),
        MP4_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 -pix_fmt yuv420p {movieName}.mp4"),
        MOV_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} {movieName}.mov"),
        MOV_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 {movieName}.mov"),
        MKV_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} {movieName}.mkv"),
        MKV_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 {movieName}.mkv");

        public static final String[] COMMON_ARGS;
        private final String[] args;

        private a(String string2) {
            this.args = string2.split(" ");
        }

        public String[] getArgs() {
            return (String[])ObjectArrays.concat((Object[])COMMON_ARGS, (Object[])this.args, String.class);
        }

        static {
            COMMON_ARGS = "-f rawvideo -pix_fmt bgr24 -s {width}x{height} -r {fps} -i - -vf vflip".split(" ");
        }
    }
}

