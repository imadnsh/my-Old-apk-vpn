package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzapm implements zzaoh {
    private final zzey zza = new zzey();
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final float zzf;
    private final int zzg;

    public zzapm(List list) {
        int size = list.size();
        String str = C1848C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.zzc = 0;
            this.zzd = -1;
            this.zze = C1848C.SANS_SERIF_NAME;
            this.zzb = false;
            this.zzf = 0.85f;
            this.zzg = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.zzc = bArr[24];
        this.zzd = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.zze = true == "Serif".equals(zzfq.zzk(bArr, 43, bArr.length + (-43))) ? C1848C.SERIF_NAME : str;
        int i = bArr[25] * 20;
        this.zzg = i;
        boolean z = (bArr[0] & 32) != 0;
        this.zzb = z;
        if (z) {
            this.zzf = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i, 0.95f));
        } else {
            this.zzf = 0.85f;
        }
    }

    private static void zzb(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            int i6 = i5 | 33;
            int i7 = i & 1;
            int i8 = i & 2;
            boolean z = true;
            if (i7 == 0) {
                if (i8 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
                }
                z = false;
            } else if (i8 != 0) {
                spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
            } else {
                spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                z = false;
            }
            if ((i & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            } else {
                if (i7 != 0 || z) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    private static void zzc(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i, int i2, zzaog zzaogVar, zzdu zzduVar) {
        String zzK;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        SpannableStringBuilder spannableStringBuilder;
        int i8;
        int i9;
        int i10;
        int i11;
        zzey zzeyVar = this.zza;
        zzeyVar.zzb(bArr, i + i2);
        zzeyVar.zzh(i);
        int i12 = 1;
        int i13 = 0;
        int i14 = 2;
        zzgvz.zza(zzeyVar.zzd() >= 2);
        int zzt = zzeyVar.zzt();
        if (zzt == 0) {
            zzK = "";
        } else {
            int zzg = zzeyVar.zzg();
            Charset zzR = zzeyVar.zzR();
            int zzg2 = zzeyVar.zzg() - zzg;
            if (zzR == null) {
                zzR = StandardCharsets.UTF_8;
            }
            zzK = zzeyVar.zzK(zzt - zzg2, zzR);
        }
        if (zzK.isEmpty()) {
            zzduVar.zza(new zzanz(zzgzb.zzi(), C1848C.TIME_UNSET, C1848C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(zzK);
        int i15 = this.zzc;
        zzb(spannableStringBuilder2, i15, 0, 0, spannableStringBuilder2.length(), 16711680);
        int i16 = i15;
        int i17 = this.zzd;
        zzc(spannableStringBuilder2, i17, -1, 0, spannableStringBuilder2.length(), 16711680);
        int i18 = i17;
        String str = this.zze;
        int length = spannableStringBuilder2.length();
        if (str != C1848C.SANS_SERIF_NAME) {
            spannableStringBuilder2.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f = this.zzf;
        while (zzeyVar.zzd() >= 8) {
            int zzg3 = zzeyVar.zzg();
            int zzB = zzeyVar.zzB();
            int zzB2 = zzeyVar.zzB();
            if (zzB2 == 1937013100) {
                zzgvz.zza(zzeyVar.zzd() >= i14 ? i12 : i13);
                int zzt2 = zzeyVar.zzt();
                int i19 = i13;
                while (i19 < zzt2) {
                    zzgvz.zza(zzeyVar.zzd() >= 12 ? i12 : i13);
                    int zzt3 = zzeyVar.zzt();
                    int zzt4 = zzeyVar.zzt();
                    zzeyVar.zzk(i14);
                    int i20 = zzt2;
                    int zzs = zzeyVar.zzs();
                    zzeyVar.zzk(i12);
                    int zzB3 = zzeyVar.zzB();
                    if (zzt4 > spannableStringBuilder2.length()) {
                        int length2 = spannableStringBuilder2.length();
                        i6 = i16;
                        i7 = i18;
                        spannableStringBuilder = spannableStringBuilder2;
                        StringBuilder sb = new StringBuilder(MA2.m4656e(String.valueOf(zzt4).length() + 44, 2, String.valueOf(length2)));
                        sb.append("Truncating styl end (");
                        sb.append(zzt4);
                        sb.append(") to cueText.length() (");
                        sb.append(length2);
                        sb.append(").");
                        zzeh.zzc("Tx3gParser", sb.toString());
                        zzt4 = spannableStringBuilder.length();
                    } else {
                        i6 = i16;
                        i7 = i18;
                        spannableStringBuilder = spannableStringBuilder2;
                    }
                    if (zzt3 >= zzt4) {
                        StringBuilder sb2 = new StringBuilder(MA2.m4656e(String.valueOf(zzt3).length() + 36, 2, String.valueOf(zzt4)));
                        sb2.append("Ignoring styl with start (");
                        sb2.append(zzt3);
                        sb2.append(") >= end (");
                        sb2.append(zzt4);
                        sb2.append(").");
                        zzeh.zzc("Tx3gParser", sb2.toString());
                        i10 = i6;
                        i9 = i19;
                        i8 = i20;
                        spannableStringBuilder2 = spannableStringBuilder;
                        i11 = i7;
                    } else {
                        i8 = i20;
                        i9 = i19;
                        spannableStringBuilder2 = spannableStringBuilder;
                        int i21 = i6;
                        zzb(spannableStringBuilder2, zzs, i21, zzt3, zzt4, 0);
                        i10 = i21;
                        i11 = i7;
                        zzc(spannableStringBuilder2, zzB3, i11, zzt3, zzt4, 0);
                    }
                    zzt2 = i8;
                    i16 = i10;
                    i18 = i11;
                    i12 = 1;
                    i14 = 2;
                    i19 = i9 + 1;
                    i13 = 0;
                }
                i3 = i16;
                i4 = i18;
                i5 = i14;
            } else {
                i3 = i16;
                i4 = i18;
                if (zzB2 == 1952608120 && this.zzb) {
                    i5 = 2;
                    zzgvz.zza(zzeyVar.zzd() >= 2);
                    float zzt5 = zzeyVar.zzt();
                    int i22 = this.zzg;
                    String str2 = zzfq.zza;
                    f = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(zzt5 / i22, 0.95f));
                } else {
                    i5 = 2;
                }
            }
            zzeyVar.zzh(zzg3 + zzB);
            i16 = i3;
            i14 = i5;
            i18 = i4;
            i12 = 1;
            i13 = 0;
        }
        zzcx zzcxVar = new zzcx();
        zzcxVar.zza(spannableStringBuilder2);
        zzcxVar.zzf(f, 0);
        zzcxVar.zzg(0);
        zzduVar.zza(new zzanz(zzgzb.zzj(zzcxVar.zzr()), C1848C.TIME_UNSET, C1848C.TIME_UNSET));
    }
}
