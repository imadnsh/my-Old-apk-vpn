package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzic implements zzhw {
    private final Context zza;
    private final List zzb = new ArrayList();
    private final zzhw zzc;
    private zzhw zzd;
    private zzhw zze;
    private zzhw zzf;
    private zzhw zzg;
    private zzhw zzh;
    private zzhw zzi;
    private zzhw zzj;
    private zzhw zzk;

    public zzic(Context context, zzhw zzhwVar) {
        this.zza = context.getApplicationContext();
        this.zzc = zzhwVar;
    }

    private final zzhw zzf() {
        if (this.zze == null) {
            zzhn zzhnVar = new zzhn(this.zza);
            this.zze = zzhnVar;
            zzg(zzhnVar);
        }
        return this.zze;
    }

    private final void zzg(zzhw zzhwVar) {
        int i = 0;
        while (true) {
            List list = this.zzb;
            if (i >= list.size()) {
                return;
            }
            zzhwVar.zze((zziu) list.get(i));
            i++;
        }
    }

    private static final void zzh(zzhw zzhwVar, zziu zziuVar) {
        if (zzhwVar != null) {
            zzhwVar.zze(zziuVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    public final int zza(byte[] bArr, int i, int i2) throws IOException {
        zzhw zzhwVar = this.zzk;
        zzhwVar.getClass();
        return zzhwVar.zza(bArr, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final long zzb(zzia zziaVar) throws IOException {
        zzhw zzhwVar;
        zzgvz.zzh(this.zzk == null);
        Uri uri = zziaVar.zza;
        String scheme = uri.getScheme();
        String str = zzfq.zza;
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.zzd == null) {
                    zzij zzijVar = new zzij();
                    this.zzd = zzijVar;
                    zzg(zzijVar);
                }
                this.zzk = this.zzd;
            } else {
                this.zzk = zzf();
            }
        } else if ("asset".equals(scheme)) {
            this.zzk = zzf();
        } else if ("content".equals(scheme)) {
            if (this.zzf == null) {
                zzht zzhtVar = new zzht(this.zza);
                this.zzf = zzhtVar;
                zzg(zzhtVar);
            }
            this.zzk = this.zzf;
        } else if ("rtmp".equals(scheme)) {
            if (this.zzg == null) {
                try {
                    zzhw zzhwVar2 = (zzhw) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                    this.zzg = zzhwVar2;
                    zzg(zzhwVar2);
                } catch (ClassNotFoundException unused) {
                    zzeh.zzc("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating RTMP extension", e);
                }
                if (this.zzg == null) {
                    this.zzg = this.zzc;
                }
            }
            this.zzk = this.zzg;
        } else if ("udp".equals(scheme)) {
            if (this.zzh == null) {
                zziw zziwVar = new zziw(2000, 8000);
                this.zzh = zziwVar;
                zzg(zziwVar);
            }
            this.zzk = this.zzh;
        } else if ("data".equals(scheme)) {
            if (this.zzi == null) {
                zzhu zzhuVar = new zzhu();
                this.zzi = zzhuVar;
                zzg(zzhuVar);
            }
            this.zzk = this.zzi;
        } else {
            if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.zzj == null) {
                    zzis zzisVar = new zzis(this.zza);
                    this.zzj = zzisVar;
                    zzg(zzisVar);
                }
                zzhwVar = this.zzj;
            } else {
                zzhwVar = this.zzc;
            }
            this.zzk = zzhwVar;
        }
        return this.zzk.zzb(zziaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final Uri zzc() {
        zzhw zzhwVar = this.zzk;
        if (zzhwVar == null) {
            return null;
        }
        return zzhwVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final void zzd() throws IOException {
        zzhw zzhwVar = this.zzk;
        if (zzhwVar != null) {
            try {
                zzhwVar.zzd();
            } finally {
                this.zzk = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    public final void zze(zziu zziuVar) {
        zziuVar.getClass();
        this.zzc.zze(zziuVar);
        this.zzb.add(zziuVar);
        zzh(this.zzd, zziuVar);
        zzh(this.zze, zziuVar);
        zzh(this.zzf, zziuVar);
        zzh(this.zzg, zziuVar);
        zzh(this.zzh, zziuVar);
        zzh(this.zzi, zziuVar);
        zzh(this.zzj, zziuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzip
    public final Map zzj() {
        zzhw zzhwVar = this.zzk;
        return zzhwVar == null ? Collections.EMPTY_MAP : zzhwVar.zzj();
    }
}
