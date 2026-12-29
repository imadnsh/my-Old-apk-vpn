package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import p000.AbstractC8432xM;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzckk extends zzcke implements zziu {
    private static final AtomicInteger zzo = new AtomicInteger(0);
    private String zzd;
    private final zzciq zze;
    private boolean zzf;
    private final zzckj zzg;
    private final zzcjn zzh;
    private ByteBuffer zzi;
    private boolean zzj;
    private final Object zzk;
    private final String zzl;
    private final int zzm;
    private boolean zzn;

    public zzckk(zzcir zzcirVar, zzciq zzciqVar) {
        super(zzcirVar);
        this.zze = zzciqVar;
        this.zzg = new zzckj();
        this.zzh = new zzcjn();
        this.zzk = new Object();
        this.zzl = (String) zzgvx.zzd(zzcirVar != null ? zzcirVar.zzn() : null).zza("");
        this.zzm = zzcirVar != null ? zzcirVar.zzp() : 0;
        zzo.incrementAndGet();
    }

    public static int zzr() {
        return zzo.get();
    }

    public static final String zzv(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.zzg(str)));
    }

    private final void zzx() {
        int zza = (int) this.zzg.zza();
        int zza2 = (int) this.zzh.zza(this.zzi);
        int position = this.zzi.position();
        int round = Math.round((position / zza) * zza2);
        int zzP = zzcii.zzP();
        int zzQ = zzcii.zzQ();
        String str = this.zzd;
        zzn(str, zzv(str), position, zza, round, zza2, round > 0, zzP, zzQ);
    }

    @Override // com.google.android.gms.internal.ads.zzcke, com.google.android.gms.common.api.Releasable
    public final void release() {
        zzo.decrementAndGet();
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zza(zzhw zzhwVar, zzia zziaVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzb(zzhw zzhwVar, zzia zziaVar, boolean z) {
        if (zzhwVar instanceof zzih) {
            this.zzg.zzb((zzih) zzhwVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzc(zzhw zzhwVar, zzia zziaVar, boolean z, int i) {
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zzd(zzhw zzhwVar, zzia zziaVar, boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // com.google.android.gms.internal.ads.zzcke
    public final boolean zze(String str) {
        String str2;
        String str3;
        Clock clock;
        long j;
        this.zzd = str;
        String str4 = "error";
        String zzv = zzv(str);
        try {
            zzid zzidVar = new zzid();
            zzidVar.zzb(this.zzb);
            zzciq zzciqVar = this.zze;
            zzidVar.zzc(zzciqVar.zzd);
            zzidVar.zzd(zzciqVar.zze);
            zzidVar.zze(true);
            zzidVar.zzf(this);
            zzhw zza = zzidVar.zza();
            if (zzciqVar.zzi) {
                zza = new zzcjl(this.zza, zza, this.zzl, this.zzm, null, null);
            }
            zza.zzb(new zzia(Uri.parse(str), 0L, -1L, null));
            zzcir zzcirVar = (zzcir) this.zzc.get();
            if (zzcirVar != null) {
                zzcirVar.zzt(zzv, this);
            }
            Clock zzk = com.google.android.gms.ads.internal.zzt.zzk();
            long currentTimeMillis = zzk.currentTimeMillis();
            long longValue = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzas)).longValue();
            long longValue2 = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzar)).longValue();
            this.zzi = ByteBuffer.allocate(zzciqVar.zzc);
            byte[] bArr = new byte[8192];
            long j2 = currentTimeMillis;
            while (true) {
                str2 = str4;
                try {
                    int zza2 = zza.zza(bArr, 0, Math.min(this.zzi.remaining(), 8192));
                    if (zza2 == -1) {
                        this.zzn = true;
                        zzp(str, zzv, (int) this.zzh.zza(this.zzi));
                        break;
                    }
                    synchronized (this.zzk) {
                        clock = zzk;
                        try {
                            if (this.zzf) {
                                j = currentTimeMillis;
                            } else {
                                j = currentTimeMillis;
                                this.zzi.put(bArr, 0, zza2);
                            }
                        } finally {
                        }
                    }
                    if (this.zzi.remaining() <= 0) {
                        zzx();
                        break;
                    }
                    str3 = this.zzf;
                    try {
                        if (str3 != 0) {
                            int limit = this.zzi.limit();
                            StringBuilder sb = new StringBuilder(String.valueOf(limit).length() + 24);
                            sb.append("Precache abort at ");
                            sb.append(limit);
                            sb.append(" bytes");
                            throw new IOException(sb.toString());
                        }
                        long currentTimeMillis2 = clock.currentTimeMillis();
                        if (currentTimeMillis2 - j2 >= longValue) {
                            zzx();
                            j2 = currentTimeMillis2;
                        }
                        if (currentTimeMillis2 - j > 1000 * longValue2) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(longValue2).length() + 29);
                            sb2.append("Timeout exceeded. Limit: ");
                            sb2.append(longValue2);
                            sb2.append(" sec");
                            throw new IOException(sb2.toString());
                        }
                        str4 = str2;
                        zzk = clock;
                        currentTimeMillis = j;
                    } catch (Exception e) {
                        e = e;
                        String canonicalName = e.getClass().getCanonicalName();
                        String message = e.getMessage();
                        String m2530l = GD0.m2530l(canonicalName, ":", new StringBuilder(String.valueOf(canonicalName).length() + 1 + String.valueOf(message).length()), message);
                        String m35722h = AbstractC8432xM.m35722h(new StringBuilder(m2530l.length() + String.valueOf(str).length() + 34), "Failed to preload url ", str, " Exception: ", m2530l);
                        int i = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzi(m35722h);
                        zzq(str, zzv, str3, m2530l);
                        return false;
                    }
                } catch (Exception e2) {
                    e = e2;
                    str3 = str2;
                    String canonicalName2 = e.getClass().getCanonicalName();
                    String message2 = e.getMessage();
                    String m2530l2 = GD0.m2530l(canonicalName2, ":", new StringBuilder(String.valueOf(canonicalName2).length() + 1 + String.valueOf(message2).length()), message2);
                    String m35722h2 = AbstractC8432xM.m35722h(new StringBuilder(m2530l2.length() + String.valueOf(str).length() + 34), "Failed to preload url ", str, " Exception: ", m2530l2);
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi(m35722h2);
                    zzq(str, zzv, str3, m2530l2);
                    return false;
                }
            }
            return true;
        } catch (Exception e3) {
            e = e3;
            str2 = str4;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcke
    public final void zzl() {
        this.zzf = true;
    }

    public final String zzs() {
        return this.zzd;
    }

    public final boolean zzt() {
        return this.zzn;
    }

    public final ByteBuffer zzu() {
        synchronized (this.zzk) {
            try {
                ByteBuffer byteBuffer = this.zzi;
                if (byteBuffer != null && !this.zzj) {
                    byteBuffer.flip();
                    this.zzj = true;
                }
                this.zzf = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.zzi;
    }
}
