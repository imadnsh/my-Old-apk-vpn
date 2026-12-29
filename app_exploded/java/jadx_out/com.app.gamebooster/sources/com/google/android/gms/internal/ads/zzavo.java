package com.google.android.gms.internal.ads;

import com.ironsource.C5126m4;
import java.nio.ByteBuffer;
import java.util.Date;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzavo extends zzioo {
    private Date zzg;
    private Date zzh;
    private long zzi;
    private long zzj;
    private double zzk;
    private float zzl;
    private zzioy zzm;
    private long zzn;

    public zzavo() {
        super("mvhd");
        this.zzk = 1.0d;
        this.zzl = 1.0f;
        this.zzm = zzioy.zzj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MovieHeaderBox[creationTime=");
        sb.append(this.zzg);
        sb.append(";modificationTime=");
        sb.append(this.zzh);
        sb.append(";timescale=");
        sb.append(this.zzi);
        sb.append(";duration=");
        sb.append(this.zzj);
        sb.append(";rate=");
        sb.append(this.zzk);
        sb.append(";volume=");
        sb.append(this.zzl);
        sb.append(";matrix=");
        sb.append(this.zzm);
        sb.append(";nextTrackId=");
        return GD0.m2527i(this.zzn, C5126m4.j.f36039e, sb);
    }

    public final long zzc() {
        return this.zzi;
    }

    public final long zzd() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zziom
    public final void zze(ByteBuffer byteBuffer) {
        zzh(byteBuffer);
        if (zzg() == 1) {
            this.zzg = zziot.zza(zzavk.zzd(byteBuffer));
            this.zzh = zziot.zza(zzavk.zzd(byteBuffer));
            this.zzi = zzavk.zza(byteBuffer);
            this.zzj = zzavk.zzd(byteBuffer);
        } else {
            this.zzg = zziot.zza(zzavk.zza(byteBuffer));
            this.zzh = zziot.zza(zzavk.zza(byteBuffer));
            this.zzi = zzavk.zza(byteBuffer);
            this.zzj = zzavk.zza(byteBuffer);
        }
        this.zzk = zzavk.zze(byteBuffer);
        byteBuffer.get(new byte[2]);
        this.zzl = ((short) ((r1[1] & 255) | ((short) (65280 & (r1[0] << 8))))) / 256.0f;
        zzavk.zzb(byteBuffer);
        zzavk.zza(byteBuffer);
        zzavk.zza(byteBuffer);
        this.zzm = new zzioy(zzavk.zze(byteBuffer), zzavk.zze(byteBuffer), zzavk.zze(byteBuffer), zzavk.zze(byteBuffer), zzavk.zzf(byteBuffer), zzavk.zzf(byteBuffer), zzavk.zzf(byteBuffer), zzavk.zze(byteBuffer), zzavk.zze(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.zzn = zzavk.zza(byteBuffer);
    }
}
