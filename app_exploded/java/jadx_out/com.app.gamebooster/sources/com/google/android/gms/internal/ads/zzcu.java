package com.google.android.gms.internal.ads;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.nio.ByteBuffer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzcu {
    private final int zza;
    private final int zzb;
    private final float zzc;
    private final float zzd;
    private final float zze;
    private final int zzf;
    private final int zzg;
    private final int zzh;
    private final zzcs zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private double zzq;

    public zzcu(int i, int i2, float f, float f2, int i3, boolean z) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = f;
        this.zzd = f2;
        this.zze = i / i3;
        this.zzf = i / 400;
        int i4 = i / 65;
        this.zzg = i4;
        this.zzh = i4 + i4;
        this.zzi = z ? new zzcr(this) : new zzct(this);
    }

    private final void zzo(int i, int i2) {
        zzcs zzcsVar = this.zzi;
        zzcsVar.zzk(i2);
        Object zzr = zzcsVar.zzr();
        Object zzq = zzcsVar.zzq();
        int i3 = this.zzk;
        int i4 = this.zzb;
        System.arraycopy(zzr, i * i4, zzq, i3 * i4, i2 * i4);
        this.zzk += i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzp() {
        /*
            Method dump skipped, instructions count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcu.zzp():void");
    }

    public final int zza() {
        return this.zzj * this.zzb * this.zzi.zza();
    }

    public final void zzb(ByteBuffer byteBuffer) {
        zzcs zzcsVar = this.zzi;
        int remaining = byteBuffer.remaining();
        int zza = remaining / (this.zzb * zzcsVar.zza());
        zzcsVar.zzj(zza);
        zzcsVar.zzn(byteBuffer, remaining);
        this.zzj += zza;
        zzp();
    }

    public final void zzc(ByteBuffer byteBuffer) {
        zzgvz.zzh(this.zzk >= 0);
        int i = this.zzb;
        int remaining = byteBuffer.remaining();
        zzcs zzcsVar = this.zzi;
        int min = Math.min(remaining / (zzcsVar.zza() * i), this.zzk);
        zzcsVar.zzo(byteBuffer, min);
        this.zzk -= min;
        System.arraycopy(zzcsVar.zzq(), min * i, zzcsVar.zzq(), 0, this.zzk * i);
    }

    public final void zzd() {
        int i = this.zzj;
        int i2 = this.zzo;
        int i3 = this.zzk;
        float f = this.zzc;
        float f2 = this.zzd;
        int i4 = i3 + ((int) (((((((i - i2) / (f / f2)) + i2) + this.zzq) + this.zzl) / (this.zze * f2)) + 0.5d));
        this.zzq = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        int i5 = this.zzh;
        int i6 = i5 + i5;
        zzcs zzcsVar = this.zzi;
        zzcsVar.zzj(i + i6);
        zzcsVar.zzm(i * this.zzb, i6);
        this.zzj += i6;
        zzp();
        if (this.zzk > i4) {
            this.zzk = Math.max(i4, 0);
        }
        this.zzj = 0;
        this.zzo = 0;
        this.zzl = 0;
    }

    public final void zze() {
        this.zzj = 0;
        this.zzk = 0;
        this.zzl = 0;
        this.zzm = 0;
        this.zzn = 0;
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.zzi.zzg();
    }

    public final int zzf() {
        zzgvz.zzh(this.zzk >= 0);
        return this.zzk * this.zzb * this.zzi.zza();
    }

    public final /* synthetic */ int zzg() {
        return this.zzb;
    }

    public final /* synthetic */ int zzh() {
        return this.zzh;
    }

    public final /* synthetic */ int zzi() {
        return this.zzj;
    }

    public final /* synthetic */ int zzj() {
        return this.zzk;
    }

    public final /* synthetic */ int zzk() {
        return this.zzl;
    }

    public final /* synthetic */ int zzl() {
        return this.zzm;
    }

    public final /* synthetic */ int zzm() {
        return this.zzn;
    }

    public final /* synthetic */ int zzn() {
        return this.zzp;
    }
}
