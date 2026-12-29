package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.executor.FutureC5932b;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzapy {
    public static final Pattern zza = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");
    private static final Pattern zzb = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map zzc;
    private static final Map zzd;

    static {
        HashMap hashMap = new HashMap();
        AbstractC13186t92.m34597o(255, 255, 255, hashMap, "white");
        AbstractC13186t92.m34597o(0, 255, 0, hashMap, "lime");
        AbstractC13186t92.m34597o(0, 255, 255, hashMap, "cyan");
        AbstractC13186t92.m34597o(255, 0, 0, hashMap, "red");
        AbstractC13186t92.m34597o(255, 255, 0, hashMap, "yellow");
        AbstractC13186t92.m34597o(255, 0, 255, hashMap, "magenta");
        AbstractC13186t92.m34597o(0, 0, 255, hashMap, "blue");
        AbstractC13186t92.m34597o(0, 0, 0, hashMap, "black");
        zzc = Collections.unmodifiableMap(hashMap);
        HashMap hashMap2 = new HashMap();
        AbstractC13186t92.m34597o(255, 255, 255, hashMap2, "bg_white");
        AbstractC13186t92.m34597o(0, 255, 0, hashMap2, "bg_lime");
        AbstractC13186t92.m34597o(0, 255, 255, hashMap2, "bg_cyan");
        AbstractC13186t92.m34597o(255, 0, 0, hashMap2, "bg_red");
        AbstractC13186t92.m34597o(255, 255, 0, hashMap2, "bg_yellow");
        AbstractC13186t92.m34597o(255, 0, 255, hashMap2, "bg_magenta");
        AbstractC13186t92.m34597o(0, 0, 255, hashMap2, "bg_blue");
        AbstractC13186t92.m34597o(0, 0, 0, hashMap2, "bg_black");
        zzd = Collections.unmodifiableMap(hashMap2);
    }

    public static zzaps zza(zzey zzeyVar, List list) {
        Charset charset = StandardCharsets.UTF_8;
        String zzN = zzeyVar.zzN(charset);
        if (zzN != null) {
            Pattern pattern = zza;
            Matcher matcher = pattern.matcher(zzN);
            if (matcher.matches()) {
                return zzd(null, matcher, zzeyVar, list);
            }
            String zzN2 = zzeyVar.zzN(charset);
            if (zzN2 != null) {
                Matcher matcher2 = pattern.matcher(zzN2);
                if (matcher2.matches()) {
                    return zzd(zzN.trim(), matcher2, zzeyVar, list);
                }
            }
        }
        return null;
    }

    public static zzcx zzb(String str) {
        zzapx zzapxVar = new zzapx();
        zze(str, zzapxVar);
        return zzapxVar.zza();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.SpannedString zzc(java.lang.String r18, java.lang.String r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzapy.zzc(java.lang.String, java.lang.String, java.util.List):android.text.SpannedString");
    }

    private static zzaps zzd(String str, Matcher matcher, zzey zzeyVar, List list) {
        zzapx zzapxVar = new zzapx();
        try {
            String group = matcher.group(1);
            if (group == null) {
                throw null;
            }
            zzapxVar.zza = zzaqa.zza(group);
            String group2 = matcher.group(2);
            if (group2 == null) {
                throw null;
            }
            zzapxVar.zzb = zzaqa.zza(group2);
            String group3 = matcher.group(3);
            group3.getClass();
            zze(group3, zzapxVar);
            StringBuilder sb = new StringBuilder();
            String zzN = zzeyVar.zzN(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(zzN)) {
                if (sb.length() > 0) {
                    sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
                sb.append(zzN.trim());
                zzN = zzeyVar.zzN(StandardCharsets.UTF_8);
            }
            zzapxVar.zzc = zzc(str, sb.toString(), list);
            return new zzaps(zzapxVar.zza().zzr(), zzapxVar.zza, zzapxVar.zzb);
        } catch (IllegalArgumentException unused) {
            zzeh.zzc("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static void zze(String str, zzapx zzapxVar) {
        char c;
        char c2;
        char c3;
        Matcher matcher = zzb.matcher(str);
        while (matcher.find()) {
            int i = 1;
            String group = matcher.group(1);
            group.getClass();
            int i2 = 2;
            String group2 = matcher.group(2);
            group2.getClass();
            try {
                if ("line".equals(group)) {
                    int indexOf = group2.indexOf(44);
                    char c4 = 65535;
                    if (indexOf != -1) {
                        String substring = group2.substring(indexOf + 1);
                        switch (substring.hashCode()) {
                            case -1364013995:
                                if (substring.equals("center")) {
                                    c4 = 1;
                                    break;
                                }
                                break;
                            case -1074341483:
                                if (substring.equals("middle")) {
                                    c4 = 2;
                                    break;
                                }
                                break;
                            case 100571:
                                if (substring.equals("end")) {
                                    c4 = 3;
                                    break;
                                }
                                break;
                            case 109757538:
                                if (substring.equals("start")) {
                                    c4 = 0;
                                    break;
                                }
                                break;
                        }
                        if (c4 == 0) {
                            i2 = 0;
                        } else if (c4 == 1 || c4 == 2) {
                            i2 = 1;
                        } else if (c4 != 3) {
                            zzeh.zzc("WebvttCueParser", "Invalid anchor value: ".concat(substring));
                            i2 = Integer.MIN_VALUE;
                        }
                        zzapxVar.zzg = i2;
                        group2 = group2.substring(0, indexOf);
                    }
                    if (group2.endsWith("%")) {
                        zzapxVar.zze = zzaqa.zzb(group2);
                        zzapxVar.zzf = 0;
                    } else {
                        zzapxVar.zze = Integer.parseInt(group2);
                        zzapxVar.zzf = 1;
                    }
                } else if ("align".equals(group)) {
                    switch (group2.hashCode()) {
                        case -1364013995:
                            if (group2.equals("center")) {
                                c = 2;
                                break;
                            }
                            c = 65535;
                            break;
                        case -1074341483:
                            if (group2.equals("middle")) {
                                c = 3;
                                break;
                            }
                            c = 65535;
                            break;
                        case 100571:
                            if (group2.equals("end")) {
                                c = 4;
                                break;
                            }
                            c = 65535;
                            break;
                        case 3317767:
                            if (group2.equals("left")) {
                                c = 1;
                                break;
                            }
                            c = 65535;
                            break;
                        case 108511772:
                            if (group2.equals("right")) {
                                c = 5;
                                break;
                            }
                            c = 65535;
                            break;
                        case 109757538:
                            if (group2.equals("start")) {
                                c = 0;
                                break;
                            }
                            c = 65535;
                            break;
                        default:
                            c = 65535;
                            break;
                    }
                    if (c != 0) {
                        if (c != 1) {
                            if (c != 2 && c != 3) {
                                if (c == 4) {
                                    i = 3;
                                } else if (c != 5) {
                                    zzeh.zzc("WebvttCueParser", "Invalid alignment value: ".concat(group2));
                                } else {
                                    i = 5;
                                }
                            }
                            i = 2;
                        } else {
                            i = 4;
                        }
                    }
                    zzapxVar.zzd = i;
                } else if (C5126m4.i.f35940O.equals(group)) {
                    int indexOf2 = group2.indexOf(44);
                    if (indexOf2 != -1) {
                        String substring2 = group2.substring(indexOf2 + 1);
                        switch (substring2.hashCode()) {
                            case -1842484672:
                                if (substring2.equals("line-left")) {
                                    c3 = 0;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1364013995:
                                if (substring2.equals("center")) {
                                    c3 = 2;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1276788989:
                                if (substring2.equals("line-right")) {
                                    c3 = 4;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1074341483:
                                if (substring2.equals("middle")) {
                                    c3 = 3;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 100571:
                                if (substring2.equals("end")) {
                                    c3 = 5;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 109757538:
                                if (substring2.equals("start")) {
                                    c3 = 1;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            default:
                                c3 = 65535;
                                break;
                        }
                        if (c3 == 0 || c3 == 1) {
                            i = 0;
                        } else if (c3 != 2 && c3 != 3) {
                            if (c3 == 4 || c3 == 5) {
                                i = 2;
                            } else {
                                zzeh.zzc("WebvttCueParser", "Invalid anchor value: ".concat(substring2));
                                i = Integer.MIN_VALUE;
                            }
                        }
                        zzapxVar.zzi = i;
                        group2 = group2.substring(0, indexOf2);
                    }
                    zzapxVar.zzh = zzaqa.zzb(group2);
                } else if ("size".equals(group)) {
                    zzapxVar.zzj = zzaqa.zzb(group2);
                } else if ("vertical".equals(group)) {
                    int hashCode = group2.hashCode();
                    if (hashCode != 3462) {
                        if (hashCode == 3642 && group2.equals("rl")) {
                            c2 = 0;
                        }
                        c2 = 65535;
                    } else {
                        if (group2.equals("lr")) {
                            c2 = 1;
                        }
                        c2 = 65535;
                    }
                    if (c2 != 0) {
                        if (c2 != 1) {
                            zzeh.zzc("WebvttCueParser", "Invalid 'vertical' value: ".concat(group2));
                            i = Integer.MIN_VALUE;
                        } else {
                            i = 2;
                        }
                    }
                    zzapxVar.zzk = i;
                } else {
                    StringBuilder sb = new StringBuilder(group.length() + 21 + group2.length());
                    sb.append("Unknown cue setting ");
                    sb.append(group);
                    sb.append(":");
                    sb.append(group2);
                    zzeh.zzc("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                zzeh.zzc("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }

    private static void zzf(String str, zzapv zzapvVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        char c;
        Comparator comparator;
        int i = zzapvVar.zzb;
        int length = spannableStringBuilder.length();
        String str2 = zzapvVar.zza;
        int hashCode = str2.hashCode();
        int i2 = -1;
        if (hashCode == 0) {
            if (str2.equals("")) {
                c = 7;
            }
            c = 65535;
        } else if (hashCode == 105) {
            if (str2.equals("i")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode == 3314158) {
            if (str2.equals("lang")) {
                c = 6;
            }
            c = 65535;
        } else if (hashCode == 3511770) {
            if (str2.equals("ruby")) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode == 98) {
            if (str2.equals(FutureC5932b.f41786b)) {
                c = 0;
            }
            c = 65535;
        } else if (hashCode == 99) {
            if (str2.equals("c")) {
                c = 4;
            }
            c = 65535;
        } else if (hashCode != 117) {
            if (hashCode == 118 && str2.equals("v")) {
                c = 5;
            }
            c = 65535;
        } else {
            if (str2.equals("u")) {
                c = 3;
            }
            c = 65535;
        }
        switch (c) {
            case 0:
                spannableStringBuilder.setSpan(new StyleSpan(1), i, length, 33);
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i, length, 33);
                break;
            case 2:
                int zzg = zzg(list2, str, zzapvVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                comparator = zzapu.zza;
                Collections.sort(arrayList, comparator);
                int i3 = i;
                int i4 = 0;
                int i5 = 0;
                while (i4 < arrayList.size()) {
                    if ("rt".equals(((zzapu) arrayList.get(i4)).zzc().zza)) {
                        zzapu zzapuVar = (zzapu) arrayList.get(i4);
                        int zzg2 = zzg(list2, str, zzapuVar.zzc());
                        if (zzg2 == i2) {
                            zzg2 = zzg != i2 ? zzg : 1;
                        }
                        int i6 = zzapuVar.zzc().zzb - i5;
                        int zzd2 = zzapuVar.zzd() - i5;
                        CharSequence subSequence = spannableStringBuilder.subSequence(i6, zzd2);
                        spannableStringBuilder.delete(i6, zzd2);
                        spannableStringBuilder.setSpan(new zzdd(subSequence.toString(), zzg2), i3, i6, 33);
                        i5 += subSequence.length();
                        i3 = i6;
                    }
                    i4++;
                    i2 = -1;
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                break;
            case 4:
                for (String str3 : zzapvVar.zzd) {
                    Map map = zzc;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i, length, 33);
                    } else {
                        Map map2 = zzd;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i, length, 33);
                        }
                    }
                }
                break;
            case 5:
                spannableStringBuilder.setSpan(new zzdg(zzapvVar.zzc), i, length, 33);
                break;
            case 6:
            case 7:
                break;
            default:
                return;
        }
        List zzh = zzh(list2, str, zzapvVar);
        for (int i7 = 0; i7 < zzh.size(); i7++) {
            zzapr zzaprVar = ((zzapw) zzh.get(i7)).zzb;
            if (zzaprVar != null) {
                if (zzaprVar.zzf() != -1) {
                    zzde.zza(spannableStringBuilder, new StyleSpan(zzaprVar.zzf()), i, length, 33);
                }
                if (zzaprVar.zzg()) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
                }
                if (zzaprVar.zzo()) {
                    zzde.zza(spannableStringBuilder, new ForegroundColorSpan(zzaprVar.zzm()), i, length, 33);
                }
                if (zzaprVar.zzr()) {
                    zzde.zza(spannableStringBuilder, new BackgroundColorSpan(zzaprVar.zzp()), i, length, 33);
                }
                if (zzaprVar.zzk() != null) {
                    zzde.zza(spannableStringBuilder, new TypefaceSpan(zzaprVar.zzk()), i, length, 33);
                }
                int zzu = zzaprVar.zzu();
                if (zzu == 1) {
                    zzde.zza(spannableStringBuilder, new AbsoluteSizeSpan((int) zzaprVar.zzv(), true), i, length, 33);
                } else if (zzu == 2) {
                    zzde.zza(spannableStringBuilder, new RelativeSizeSpan(zzaprVar.zzv()), i, length, 33);
                } else if (zzu == 3) {
                    zzde.zza(spannableStringBuilder, new RelativeSizeSpan(zzaprVar.zzv() / 100.0f), i, length, 33);
                }
                if (zzaprVar.zzz()) {
                    spannableStringBuilder.setSpan(new zzdc(), i, length, 33);
                }
            }
        }
    }

    private static int zzg(List list, String str, zzapv zzapvVar) {
        List zzh = zzh(list, str, zzapvVar);
        for (int i = 0; i < zzh.size(); i++) {
            zzapr zzaprVar = ((zzapw) zzh.get(i)).zzb;
            if (zzaprVar.zzx() != -1) {
                return zzaprVar.zzx();
            }
        }
        return -1;
    }

    private static List zzh(List list, String str, zzapv zzapvVar) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            zzapr zzaprVar = (zzapr) list.get(i);
            int zze = zzaprVar.zze(str, zzapvVar.zza, zzapvVar.zzd, zzapvVar.zzc);
            if (zze > 0) {
                arrayList.add(new zzapw(zze, zzaprVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
