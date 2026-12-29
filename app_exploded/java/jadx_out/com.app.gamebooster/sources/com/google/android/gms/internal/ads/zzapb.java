package com.google.android.gms.internal.ads;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzapb implements zzaoh {
    private static final Pattern zza = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    private static final Pattern zzb = Pattern.compile("\\{\\\\.*?\\}");
    private final StringBuilder zzc = new StringBuilder();
    private final ArrayList zzd = new ArrayList();
    private final zzey zze = new zzey();

    public static float zzb(int i) {
        if (i == 0) {
            return 0.08f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long zzc(Matcher matcher, int i) {
        String group = matcher.group(i + 1);
        long parseLong = group != null ? Long.parseLong(group) * 3600000 : 0L;
        String group2 = matcher.group(i + 2);
        group2.getClass();
        long parseLong2 = (Long.parseLong(group2) * 60000) + parseLong;
        String group3 = matcher.group(i + 3);
        group3.getClass();
        long parseLong3 = (Long.parseLong(group3) * 1000) + parseLong2;
        String group4 = matcher.group(i + 4);
        if (group4 != null) {
            parseLong3 += Long.parseLong(group4);
        }
        return parseLong3 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i, int i2, zzaog zzaogVar, zzdu zzduVar) {
        zzey zzeyVar;
        String str;
        char c;
        char c2;
        int i3;
        zzcy zzr;
        zzapb zzapbVar = this;
        zzey zzeyVar2 = zzapbVar.zze;
        zzeyVar2.zzb(bArr, i + i2);
        zzeyVar2.zzh(i);
        Charset zzR = zzeyVar2.zzR();
        if (zzR == null) {
            zzR = StandardCharsets.UTF_8;
        }
        while (true) {
            String zzN = zzeyVar2.zzN(zzR);
            if (zzN == null) {
                return;
            }
            if (zzN.isEmpty()) {
                zzeyVar = zzeyVar2;
            } else {
                try {
                    Integer.parseInt(zzN);
                    zzey zzeyVar3 = zzapbVar.zze;
                    String zzN2 = zzeyVar3.zzN(zzR);
                    if (zzN2 == null) {
                        zzeh.zzc("SubripParser", "Unexpected end");
                        return;
                    }
                    Matcher matcher = zza.matcher(zzN2);
                    if (matcher.matches()) {
                        long zzc = zzc(matcher, 1);
                        long zzc2 = zzc(matcher, 6);
                        StringBuilder sb = zzapbVar.zzc;
                        int i4 = 0;
                        sb.setLength(0);
                        ArrayList arrayList = zzapbVar.zzd;
                        arrayList.clear();
                        String zzN3 = zzeyVar3.zzN(zzR);
                        while (!TextUtils.isEmpty(zzN3)) {
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String trim = zzN3.trim();
                            StringBuilder sb2 = new StringBuilder(trim);
                            Matcher matcher2 = zzb.matcher(trim);
                            int i5 = i4;
                            while (matcher2.find()) {
                                String group = matcher2.group();
                                arrayList.add(group);
                                int start = matcher2.start() - i5;
                                int length = group.length();
                                sb2.replace(start, start + length, "");
                                i5 += length;
                                zzeyVar2 = zzeyVar2;
                            }
                            sb.append(sb2.toString());
                            zzN3 = zzeyVar3.zzN(zzR);
                            i4 = 0;
                        }
                        zzeyVar = zzeyVar2;
                        Spanned fromHtml = Html.fromHtml(sb.toString());
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList.size()) {
                                str = (String) arrayList.get(i6);
                                if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                    i6++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        zzcx zzcxVar = new zzcx();
                        zzcxVar.zza(fromHtml);
                        if (str == null) {
                            zzr = zzcxVar.zzr();
                        } else {
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (str.equals("{\\an1}")) {
                                        c = 0;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -685620648:
                                    if (str.equals("{\\an3}")) {
                                        c = 3;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -685620617:
                                    if (str.equals("{\\an4}")) {
                                        c = 1;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -685620555:
                                    if (str.equals("{\\an6}")) {
                                        c = 4;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -685620524:
                                    if (str.equals("{\\an7}")) {
                                        c = 2;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -685620462:
                                    if (str.equals("{\\an9}")) {
                                        c = 5;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                default:
                                    c = 65535;
                                    break;
                            }
                            if (c == 0 || c == 1 || c == 2) {
                                zzcxVar.zzj(0);
                            } else if (c == 3 || c == 4 || c == 5) {
                                zzcxVar.zzj(2);
                            } else {
                                zzcxVar.zzj(1);
                            }
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (str.equals("{\\an1}")) {
                                        c2 = 0;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -685620679:
                                    if (str.equals("{\\an2}")) {
                                        c2 = 1;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -685620648:
                                    if (str.equals("{\\an3}")) {
                                        c2 = 2;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -685620524:
                                    if (str.equals("{\\an7}")) {
                                        c2 = 3;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -685620493:
                                    if (str.equals("{\\an8}")) {
                                        c2 = 4;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                case -685620462:
                                    if (str.equals("{\\an9}")) {
                                        c2 = 5;
                                        break;
                                    }
                                    c2 = 65535;
                                    break;
                                default:
                                    c2 = 65535;
                                    break;
                            }
                            if (c2 == 0 || c2 == 1) {
                                i3 = 2;
                            } else if (c2 != 2) {
                                if (c2 == 3 || c2 == 4 || c2 == 5) {
                                    zzcxVar.zzg(0);
                                } else {
                                    zzcxVar.zzg(1);
                                }
                                zzcxVar.zzi(zzb(zzcxVar.zzk()));
                                zzcxVar.zzf(zzb(zzcxVar.zzh()), 0);
                                zzr = zzcxVar.zzr();
                            } else {
                                i3 = 2;
                            }
                            zzcxVar.zzg(i3);
                            zzcxVar.zzi(zzb(zzcxVar.zzk()));
                            zzcxVar.zzf(zzb(zzcxVar.zzh()), 0);
                            zzr = zzcxVar.zzr();
                        }
                        zzduVar.zza(new zzanz(zzgzb.zzj(zzr), zzc, zzc2 - zzc));
                    } else {
                        zzeyVar = zzeyVar2;
                        zzeh.zzc("SubripParser", "Skipping invalid timing: ".concat(zzN2));
                    }
                } catch (NumberFormatException unused) {
                    zzeyVar = zzeyVar2;
                    zzeh.zzc("SubripParser", "Skipping invalid index: ".concat(zzN));
                }
            }
            zzapbVar = this;
            zzeyVar2 = zzeyVar;
        }
    }
}
