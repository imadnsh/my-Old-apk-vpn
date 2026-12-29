package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.TextUtils;
import com.ironsource.C5126m4;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzds {
    private static final Pattern zza = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern zzb = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern zzc = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");
    private static final Map zzd;

    static {
        HashMap hashMap = new HashMap();
        zzd = hashMap;
        AbstractC8323vk.m35209t(-984833, hashMap, "aliceblue", -332841, "antiquewhite");
        AbstractC8323vk.m35211v(hashMap, "aqua", -16711681, -8388652, "aquamarine");
        AbstractC8323vk.m35209t(-983041, hashMap, "azure", -657956, "beige");
        AbstractC8323vk.m35209t(-6972, hashMap, "bisque", -16777216, "black");
        AbstractC8323vk.m35209t(-5171, hashMap, "blanchedalmond", -16776961, "blue");
        AbstractC8323vk.m35209t(-7722014, hashMap, "blueviolet", -5952982, "brown");
        AbstractC8323vk.m35209t(-2180985, hashMap, "burlywood", -10510688, "cadetblue");
        AbstractC8323vk.m35209t(-8388864, hashMap, "chartreuse", -2987746, "chocolate");
        AbstractC8323vk.m35209t(-32944, hashMap, "coral", -10185235, "cornflowerblue");
        AbstractC8323vk.m35209t(-1828, hashMap, "cornsilk", -2354116, "crimson");
        AbstractC8323vk.m35211v(hashMap, "cyan", -16711681, -16777077, "darkblue");
        AbstractC8323vk.m35209t(-16741493, hashMap, "darkcyan", -4684277, "darkgoldenrod");
        AbstractC8323vk.m35211v(hashMap, "darkgray", -5658199, -16751616, "darkgreen");
        AbstractC8323vk.m35211v(hashMap, "darkgrey", -5658199, -4343957, "darkkhaki");
        AbstractC8323vk.m35209t(-7667573, hashMap, "darkmagenta", -11179217, "darkolivegreen");
        AbstractC8323vk.m35209t(-29696, hashMap, "darkorange", -6737204, "darkorchid");
        AbstractC8323vk.m35209t(-7667712, hashMap, "darkred", -1468806, "darksalmon");
        AbstractC8323vk.m35209t(-7357297, hashMap, "darkseagreen", -12042869, "darkslateblue");
        hashMap.put("darkslategray", -13676721);
        hashMap.put("darkslategrey", -13676721);
        AbstractC8323vk.m35211v(hashMap, "darkturquoise", -16724271, -7077677, "darkviolet");
        AbstractC8323vk.m35209t(-60269, hashMap, "deeppink", -16728065, "deepskyblue");
        hashMap.put("dimgray", -9868951);
        hashMap.put("dimgrey", -9868951);
        AbstractC8323vk.m35211v(hashMap, "dodgerblue", -14774017, -5103070, "firebrick");
        AbstractC8323vk.m35209t(-1296, hashMap, "floralwhite", -14513374, "forestgreen");
        AbstractC8323vk.m35211v(hashMap, "fuchsia", -65281, -2302756, "gainsboro");
        AbstractC8323vk.m35209t(-460545, hashMap, "ghostwhite", -10496, "gold");
        hashMap.put("goldenrod", -2448096);
        hashMap.put("gray", -8355712);
        AbstractC8323vk.m35209t(-16744448, hashMap, "green", -5374161, "greenyellow");
        AbstractC8323vk.m35211v(hashMap, "grey", -8355712, -983056, "honeydew");
        AbstractC8323vk.m35209t(-38476, hashMap, "hotpink", -3318692, "indianred");
        AbstractC8323vk.m35209t(-11861886, hashMap, "indigo", -16, "ivory");
        AbstractC8323vk.m35209t(-989556, hashMap, "khaki", -1644806, "lavender");
        AbstractC8323vk.m35209t(-3851, hashMap, "lavenderblush", -8586240, "lawngreen");
        AbstractC8323vk.m35209t(-1331, hashMap, "lemonchiffon", -5383962, "lightblue");
        AbstractC8323vk.m35209t(-1015680, hashMap, "lightcoral", -2031617, "lightcyan");
        hashMap.put("lightgoldenrodyellow", -329006);
        hashMap.put("lightgray", -2894893);
        hashMap.put("lightgreen", -7278960);
        hashMap.put("lightgrey", -2894893);
        AbstractC8323vk.m35209t(-18751, hashMap, "lightpink", -24454, "lightsalmon");
        AbstractC8323vk.m35209t(-14634326, hashMap, "lightseagreen", -7876870, "lightskyblue");
        hashMap.put("lightslategray", -8943463);
        hashMap.put("lightslategrey", -8943463);
        AbstractC8323vk.m35211v(hashMap, "lightsteelblue", -5192482, -32, "lightyellow");
        AbstractC8323vk.m35209t(-16711936, hashMap, "lime", -13447886, "limegreen");
        hashMap.put("linen", -331546);
        hashMap.put("magenta", -65281);
        AbstractC8323vk.m35209t(-8388608, hashMap, "maroon", -10039894, "mediumaquamarine");
        AbstractC8323vk.m35209t(-16777011, hashMap, "mediumblue", -4565549, "mediumorchid");
        AbstractC8323vk.m35209t(-7114533, hashMap, "mediumpurple", -12799119, "mediumseagreen");
        AbstractC8323vk.m35209t(-8689426, hashMap, "mediumslateblue", -16713062, "mediumspringgreen");
        AbstractC8323vk.m35209t(-12004916, hashMap, "mediumturquoise", -3730043, "mediumvioletred");
        AbstractC8323vk.m35209t(-15132304, hashMap, "midnightblue", -655366, "mintcream");
        AbstractC8323vk.m35209t(-6943, hashMap, "mistyrose", -6987, "moccasin");
        AbstractC8323vk.m35209t(-8531, hashMap, "navajowhite", -16777088, "navy");
        AbstractC8323vk.m35209t(-133658, hashMap, "oldlace", -8355840, "olive");
        AbstractC8323vk.m35209t(-9728477, hashMap, "olivedrab", -23296, "orange");
        AbstractC8323vk.m35209t(-47872, hashMap, "orangered", -2461482, "orchid");
        AbstractC8323vk.m35209t(-1120086, hashMap, "palegoldenrod", -6751336, "palegreen");
        AbstractC8323vk.m35209t(-5247250, hashMap, "paleturquoise", -2396013, "palevioletred");
        AbstractC8323vk.m35209t(-4139, hashMap, "papayawhip", -9543, "peachpuff");
        AbstractC8323vk.m35209t(-3308225, hashMap, "peru", -16181, "pink");
        AbstractC8323vk.m35209t(-2252579, hashMap, "plum", -5185306, "powderblue");
        AbstractC8323vk.m35209t(-8388480, hashMap, "purple", -10079335, "rebeccapurple");
        AbstractC8323vk.m35209t(-65536, hashMap, "red", -4419697, "rosybrown");
        AbstractC8323vk.m35209t(-12490271, hashMap, "royalblue", -7650029, "saddlebrown");
        AbstractC8323vk.m35209t(-360334, hashMap, "salmon", -744352, "sandybrown");
        AbstractC8323vk.m35209t(-13726889, hashMap, "seagreen", -2578, "seashell");
        AbstractC8323vk.m35209t(-6270419, hashMap, "sienna", -4144960, "silver");
        AbstractC8323vk.m35209t(-7876885, hashMap, "skyblue", -9807155, "slateblue");
        hashMap.put("slategray", -9404272);
        hashMap.put("slategrey", -9404272);
        AbstractC8323vk.m35211v(hashMap, "snow", -1286, -16711809, "springgreen");
        AbstractC8323vk.m35209t(-12156236, hashMap, "steelblue", -2968436, "tan");
        AbstractC8323vk.m35209t(-16744320, hashMap, "teal", -2572328, "thistle");
        AbstractC8323vk.m35209t(-40121, hashMap, "tomato", 0, C5126m4.i.f35950W);
        AbstractC8323vk.m35209t(-12525360, hashMap, "turquoise", -1146130, "violet");
        AbstractC8323vk.m35209t(-663885, hashMap, "wheat", -1, "white");
        AbstractC8323vk.m35209t(-657931, hashMap, "whitesmoke", -256, "yellow");
        hashMap.put("yellowgreen", -6632142);
    }

    public static int zza(String str) {
        return zzc(str, false);
    }

    public static int zzb(String str) {
        return zzc(str, true);
    }

    private static int zzc(String str, boolean z) {
        int parseInt;
        zzgvz.zza(!TextUtils.isEmpty(str));
        String replace = str.replace(" ", "");
        if (replace.charAt(0) == '#') {
            int parseLong = (int) Long.parseLong(replace.substring(1), 16);
            if (replace.length() == 7) {
                return (-16777216) | parseLong;
            }
            if (replace.length() == 9) {
                return ((parseLong & 255) << 24) | (parseLong >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (replace.startsWith("rgba")) {
            Matcher matcher = (z ? zzc : zzb).matcher(replace);
            if (matcher.matches()) {
                if (z) {
                    String group = matcher.group(4);
                    group.getClass();
                    parseInt = (int) (Float.parseFloat(group) * 255.0f);
                } else {
                    String group2 = matcher.group(4);
                    group2.getClass();
                    parseInt = Integer.parseInt(group2, 10);
                }
                String group3 = matcher.group(1);
                group3.getClass();
                int parseInt2 = Integer.parseInt(group3, 10);
                String group4 = matcher.group(2);
                group4.getClass();
                int parseInt3 = Integer.parseInt(group4, 10);
                String group5 = matcher.group(3);
                group5.getClass();
                return Color.argb(parseInt, parseInt2, parseInt3, Integer.parseInt(group5, 10));
            }
        } else if (replace.startsWith("rgb")) {
            Matcher matcher2 = zza.matcher(replace);
            if (matcher2.matches()) {
                String group6 = matcher2.group(1);
                group6.getClass();
                int parseInt4 = Integer.parseInt(group6, 10);
                String group7 = matcher2.group(2);
                group7.getClass();
                int parseInt5 = Integer.parseInt(group7, 10);
                String group8 = matcher2.group(3);
                group8.getClass();
                return Color.rgb(parseInt4, parseInt5, Integer.parseInt(group8, 10));
            }
        } else {
            Integer num = (Integer) zzd.get(zzgvh.zza(replace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }
}
