package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import p000.AbstractC12970rs0;
import p000.AbstractC13434uj2;
import p000.AbstractC13622vs0;
import p000.AbstractC8323vk;
import p000.C11600jV1;
import p000.C11896lG1;
import p000.C12059mG1;
import p000.C12807qs0;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
abstract class zzvn implements zzws {
    private final zzws zza;
    private final UUID zzb;
    private final String zzc;
    private final String zzd;
    private Thread zze;

    public zzvn(String str, zzws zzwsVar, zzwq zzwqVar) {
        str.getClass();
        this.zzd = str;
        this.zza = zzwsVar;
        this.zzb = zzwsVar.zzc();
        this.zzc = zzwsVar.zzd();
        zzxb zzxbVar = zzwqVar.zzc;
        this.zze = Thread.currentThread();
    }

    public static String zzcL(UUID uuid) {
        return "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
    }

    @Override // com.google.android.gms.internal.measurement.zzwt, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        zzwq zzd = zzvy.zzd();
        zzws zzwsVar = zzd.zzb;
        if (zzwsVar == null) {
            String zze = zze();
            throw new zzvv(GD0.m2530l("Tried to end [", zze, new StringBuilder(String.valueOf(zze).length() + 101), "], but no trace was active. This is caused by mismatched or missing calls to beginSpan."));
        }
        if (this == zzwsVar) {
            zzvy.zzc(zzd, zzwsVar.zzb());
            this.zze = null;
            return;
        }
        String zze2 = zze();
        String zze3 = zzwsVar.zze();
        StringBuilder sb = new StringBuilder(String.valueOf(zze2).length() + 79 + String.valueOf(zze3).length() + 1);
        AbstractC8323vk.m35210u(sb, "Tried to end span ", zze2, ", but that span is not the current span. The current span is ", zze3);
        sb.append(".");
        throw new zzvw(sb.toString());
    }

    public final String toString() {
        String str;
        int i = zzvy.zzb;
        zzws zzwsVar = this;
        int i2 = 0;
        int i3 = 0;
        while (zzwsVar != null) {
            i2++;
            i3 += zzwsVar.zze().length();
            zzwsVar = zzwsVar.zzb();
            if (zzwsVar != null) {
                i3 += 4;
            }
        }
        if (i2 > 250) {
            String[] strArr = new String[i2];
            zzws zzwsVar2 = this;
            for (int i4 = i2 - 1; i4 >= 0; i4--) {
                strArr[i4] = zzwsVar2.zze();
                zzwsVar2 = zzwsVar2.zzb();
            }
            C12807qs0 m33975a = AbstractC12970rs0.m33975a();
            AbstractC13434uj2 it = (i2 != 0 ? i2 != 1 ? AbstractC13622vs0.m35232n(i2, (Object[]) strArr.clone()) : new C11600jV1(strArr[0]) : C12059mG1.f52299j).iterator();
            int i5 = 0;
            while (it.hasNext()) {
                m33975a.m33705b(it.next(), Integer.valueOf(i5));
                i5++;
            }
            C11896lG1 m33704a = m33975a.m33704a(true);
            int i6 = m33704a.f51451f;
            int i7 = i2 >> 2;
            zzwo zzwoVar = null;
            if (i6 <= i7) {
                int[] iArr = new int[i2 + 1];
                for (int i8 = 0; i8 < i2; i8++) {
                    iArr[i8] = ((Integer) m33704a.get(strArr[i8])).intValue();
                }
                iArr[i2] = i6;
                zzwo zzd = zzwp.zza(iArr).zzd();
                if ((zzd.zzb - zzd.zza) * zzd.zzc >= i7) {
                    zzwoVar = zzd;
                }
            }
            str = "";
            if (zzwoVar != null) {
                int i9 = zzwoVar.zza;
                String concat = i9 > 0 ? String.valueOf(TextUtils.join(" -> ", Arrays.copyOf(strArr, i9))).concat(" -> ") : "";
                int i10 = zzwoVar.zzb;
                int i11 = zzwoVar.zzc;
                int i12 = ((i10 - i9) * i11) + i9;
                str = i12 < i2 ? " -> ".concat(String.valueOf(TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i12, i2)))) : "";
                String join = TextUtils.join(" -> ", Arrays.copyOfRange(strArr, i9, i10));
                Locale locale = Locale.US;
                str = concat + "{" + join + "}x" + i11 + str;
            }
            if (!str.isEmpty()) {
                return str;
            }
        }
        char[] cArr = new char[i3];
        zzws zzwsVar3 = this;
        while (zzwsVar3 != null) {
            String zze = zzwsVar3.zze();
            i3 -= zze.length();
            zze.getChars(0, zze.length(), cArr, i3);
            zzwsVar3 = zzwsVar3.zzb();
            if (zzwsVar3 != null) {
                i3 -= 4;
                " -> ".getChars(0, 4, cArr, i3);
            }
        }
        return new String(cArr);
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final Thread zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final zzws zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final UUID zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final String zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final String zze() {
        return this.zzd;
    }

    public zzvn(String str, UUID uuid, String str2, zzwq zzwqVar) {
        str.getClass();
        this.zzd = str;
        this.zza = null;
        this.zzb = uuid;
        this.zzc = str2;
        zzxb zzxbVar = zzwqVar.zzc;
        this.zze = Thread.currentThread();
    }
}
