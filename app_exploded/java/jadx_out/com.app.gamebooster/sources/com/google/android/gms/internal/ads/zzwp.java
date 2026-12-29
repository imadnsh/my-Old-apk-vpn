package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.os.Build;
import androidx.media3.common.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

@SuppressLint({"InlinedApi"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzwp {
    public static final /* synthetic */ int zza = 0;
    private static final HashMap zzb = new HashMap();

    public static zzvy zza(String str, boolean z, boolean z2) throws zzwj {
        List zzb2 = zzb(MimeTypes.AUDIO_RAW, false, false);
        if (zzb2.isEmpty()) {
            return null;
        }
        return (zzvy) zzb2.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0153 A[Catch: all -> 0x0051, Exception -> 0x014b, TRY_LEAVE, TryCatch #0 {all -> 0x0051, Exception -> 0x0054, blocks: (B:4:0x0009, B:9:0x001a, B:11:0x002b, B:13:0x0039, B:15:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:33:0x00fc, B:36:0x0108, B:40:0x011d, B:47:0x013c, B:83:0x0144, B:55:0x015d, B:57:0x0167, B:61:0x01ac, B:65:0x01c1, B:66:0x01ee, B:70:0x0176, B:72:0x0186, B:74:0x018e, B:50:0x0153, B:27:0x0077, B:101:0x007c, B:103:0x0084, B:106:0x0090, B:108:0x0098, B:113:0x00a6, B:115:0x00ae, B:117:0x00b6, B:120:0x00c1, B:122:0x00c9, B:125:0x00d4, B:127:0x00dc, B:130:0x00e7, B:132:0x00ef, B:139:0x0201, B:140:0x0204, B:142:0x020c, B:143:0x0211, B:145:0x0217, B:147:0x021d, B:149:0x022e, B:150:0x0237, B:155:0x0240, B:156:0x0246), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0167 A[Catch: all -> 0x0051, Exception -> 0x016e, TryCatch #0 {all -> 0x0051, Exception -> 0x0054, blocks: (B:4:0x0009, B:9:0x001a, B:11:0x002b, B:13:0x0039, B:15:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:33:0x00fc, B:36:0x0108, B:40:0x011d, B:47:0x013c, B:83:0x0144, B:55:0x015d, B:57:0x0167, B:61:0x01ac, B:65:0x01c1, B:66:0x01ee, B:70:0x0176, B:72:0x0186, B:74:0x018e, B:50:0x0153, B:27:0x0077, B:101:0x007c, B:103:0x0084, B:106:0x0090, B:108:0x0098, B:113:0x00a6, B:115:0x00ae, B:117:0x00b6, B:120:0x00c1, B:122:0x00c9, B:125:0x00d4, B:127:0x00dc, B:130:0x00e7, B:132:0x00ef, B:139:0x0201, B:140:0x0204, B:142:0x020c, B:143:0x0211, B:145:0x0217, B:147:0x021d, B:149:0x022e, B:150:0x0237, B:155:0x0240, B:156:0x0246), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0176 A[Catch: all -> 0x0051, Exception -> 0x016e, TryCatch #0 {all -> 0x0051, Exception -> 0x0054, blocks: (B:4:0x0009, B:9:0x001a, B:11:0x002b, B:13:0x0039, B:15:0x0043, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:33:0x00fc, B:36:0x0108, B:40:0x011d, B:47:0x013c, B:83:0x0144, B:55:0x015d, B:57:0x0167, B:61:0x01ac, B:65:0x01c1, B:66:0x01ee, B:70:0x0176, B:72:0x0186, B:74:0x018e, B:50:0x0153, B:27:0x0077, B:101:0x007c, B:103:0x0084, B:106:0x0090, B:108:0x0098, B:113:0x00a6, B:115:0x00ae, B:117:0x00b6, B:120:0x00c1, B:122:0x00c9, B:125:0x00d4, B:127:0x00dc, B:130:0x00e7, B:132:0x00ef, B:139:0x0201, B:140:0x0204, B:142:0x020c, B:143:0x0211, B:145:0x0217, B:147:0x021d, B:149:0x022e, B:150:0x0237, B:155:0x0240, B:156:0x0246), top: B:3:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0139  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.util.List zzb(java.lang.String r24, boolean r25, boolean r26) throws com.google.android.gms.internal.ads.zzwj {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwp.zzb(java.lang.String, boolean, boolean):java.util.List");
    }

    public static List zzc(zzwh zzwhVar, zzv zzvVar, boolean z, boolean z2) throws zzwj {
        List zza2 = zzwhVar.zza(zzvVar.zzp, z, z2);
        List zzd = zzd(zzwhVar, zzvVar, z, z2);
        int i = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        zzgyyVar.zzh(zza2);
        zzgyyVar.zzh(zzd);
        return zzgyyVar.zzi();
    }

    public static List zzd(zzwh zzwhVar, zzv zzvVar, boolean z, boolean z2) throws zzwj {
        String zzg = zzg(zzvVar);
        return zzg == null ? zzgzb.zzi() : zzwhVar.zza(zzg, z, z2);
    }

    public static List zze(final Context context, List list, final zzv zzvVar) {
        ArrayList arrayList = new ArrayList(list);
        zzi(arrayList, new zzwo() { // from class: com.google.android.gms.internal.ads.zzwn
            @Override // com.google.android.gms.internal.ads.zzwo
            public final /* synthetic */ int zza(Object obj) {
                int i = zzwp.zza;
                return ((zzvy) obj).zzd(context, zzvVar) ? 1 : 0;
            }
        });
        return arrayList;
    }

    public static MediaCodecInfo.CodecProfileLevel zzf(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String zzg(zzv zzvVar) {
        zzdq zzf;
        String str = zzvVar.zzp;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(str)) {
            if (Objects.equals(Build.MANUFACTURER, "Google")) {
                return null;
            }
            return MimeTypes.AUDIO_E_AC3;
        }
        if (MimeTypes.AUDIO_DTS_HD.equals(str) || MimeTypes.AUDIO_DTS_X.equals(str)) {
            return MimeTypes.AUDIO_DTS;
        }
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(str) && (zzf = zzdr.zzf(zzvVar)) != null && zzf.zzc()) {
            int zza2 = zzf.zza();
            if (zza2 == 16 || zza2 == 256) {
                return "video/hevc";
            }
            if (zza2 == 512) {
                return "video/avc";
            }
            if (zza2 == 1024) {
                zzi zziVar = zzvVar.zzG;
                if (zziVar != null && zziVar.zzd == 6 && zziVar.zzc == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    private static boolean zzh(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (Build.VERSION.SDK_INT >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        }
        if (zzas.zza(str)) {
            return true;
        }
        String zza2 = zzgvh.zza(mediaCodecInfo.getName());
        if (zza2.startsWith("arc.")) {
            return false;
        }
        if (zza2.startsWith("omx.google.") || zza2.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((zza2.startsWith("omx.sec.") && zza2.contains(".sw.")) || zza2.equals("omx.qcom.video.decoder.hevcswvdec") || zza2.startsWith("c2.android.") || zza2.startsWith("c2.google.")) {
            return true;
        }
        return (zza2.startsWith("omx.") || zza2.startsWith("c2.")) ? false : true;
    }

    private static void zzi(List list, final zzwo zzwoVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzwm
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                int i = zzwp.zza;
                zzwo zzwoVar2 = zzwo.this;
                return zzwoVar2.zza(obj2) - zzwoVar2.zza(obj);
            }
        });
    }
}
