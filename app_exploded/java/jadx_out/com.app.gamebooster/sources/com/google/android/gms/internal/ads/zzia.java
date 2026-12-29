package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.ironsource.C5126m4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzia {
    public static final /* synthetic */ int zzh = 0;
    public final Uri zza;
    public final int zzb;
    public final byte[] zzc;
    public final Map zzd;
    public final long zze;
    public final long zzf;
    public final int zzg;

    static {
        zzal.zzb("media3.datasource");
    }

    public /* synthetic */ zzia(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2, Object obj, byte[] bArr2) {
        this(uri, 0L, 1, null, map, j2, j3, null, i2, null);
    }

    public final String toString() {
        String obj = this.zza.toString();
        int length = obj.length();
        long j = this.zze;
        int length2 = String.valueOf(j).length();
        long j2 = this.zzf;
        int length3 = String.valueOf(j2).length();
        int i = this.zzg;
        StringBuilder sb = new StringBuilder(length + 15 + length2 + 2 + length3 + 8 + String.valueOf(i).length() + 1);
        AbstractC0804Lz.m4606w("DataSpec[GET ", obj, sb, ", ");
        sb.append(j);
        AbstractC0804Lz.m4607x(sb, ", ", j2, ", null, ");
        return AbstractC0804Lz.m4590g(i, C5126m4.j.f36039e, sb);
    }

    public final boolean zza(int i) {
        return (this.zzg & i) == i;
    }

    public final zzhz zzb() {
        return new zzhz(this, null);
    }

    private zzia(Uri uri, long j, int i, byte[] bArr, Map map, long j2, long j3, String str, int i2, Object obj) {
        boolean z = false;
        boolean z2 = j2 >= 0;
        zzgvz.zza(z2);
        zzgvz.zza(z2);
        if (j3 <= 0) {
            j3 = j3 == -1 ? -1L : j3;
            zzgvz.zza(z);
            uri.getClass();
            this.zza = uri;
            this.zzb = 1;
            this.zzc = null;
            this.zzd = Collections.unmodifiableMap(new HashMap(map));
            this.zze = j2;
            this.zzf = j3;
            this.zzg = i2;
        }
        z = true;
        zzgvz.zza(z);
        uri.getClass();
        this.zza = uri;
        this.zzb = 1;
        this.zzc = null;
        this.zzd = Collections.unmodifiableMap(new HashMap(map));
        this.zze = j2;
        this.zzf = j3;
        this.zzg = i2;
    }

    @Deprecated
    public zzia(Uri uri, long j, long j2, String str) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j, j2, null, 0, null);
    }
}
