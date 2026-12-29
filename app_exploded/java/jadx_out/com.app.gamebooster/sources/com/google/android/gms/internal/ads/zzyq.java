package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzyq implements zzack, zzxh {
    final /* synthetic */ zzza zza;
    private final long zzb;
    private final Uri zzc;
    private final zzit zzd;
    private final zzyn zze;
    private final zzagr zzf;
    private final zzdt zzg;
    private final zzaho zzh;
    private volatile boolean zzi;
    private boolean zzj;
    private long zzk;
    private zzia zzl;
    private zzaia zzm;
    private boolean zzn;

    public zzyq(zzza zzzaVar, Uri uri, zzhw zzhwVar, zzyn zzynVar, zzagr zzagrVar, zzdt zzdtVar) {
        Objects.requireNonNull(zzzaVar);
        this.zza = zzzaVar;
        this.zzc = uri;
        this.zzd = new zzit(zzhwVar);
        this.zze = zzynVar;
        this.zzf = zzagrVar;
        this.zzg = zzdtVar;
        this.zzh = new zzaho();
        this.zzj = true;
        this.zzb = zzxk.zza();
        this.zzl = zzi(0L, null);
    }

    private final zzia zzi(long j, String str) {
        Map map;
        map = zzza.zzb;
        if (str != null && !str.startsWith("W/")) {
            zzgzd zzgzdVar = new zzgzd();
            zzgzdVar.zzb(map.entrySet());
            zzgzdVar.zza("If-Range", str);
            map = zzgzdVar.zzd();
        }
        zzhz zzhzVar = new zzhz();
        zzhzVar.zza(this.zzc);
        zzhzVar.zzc(j);
        zzhzVar.zzd(6);
        zzhzVar.zzb(map);
        return zzhzVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    public final void zza(zzey zzeyVar) {
        long max = !this.zzn ? this.zzk : Math.max(this.zza.zzJ(true), this.zzk);
        int zzd = zzeyVar.zzd();
        zzaia zzaiaVar = this.zzm;
        zzaiaVar.getClass();
        zzaiaVar.zzc(zzeyVar, zzd);
        zzaiaVar.zze(max, 1, zzd, 0, null);
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzack
    public final void zzb() {
        this.zzi = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cf A[Catch: all -> 0x00b2, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e6 A[Catch: all -> 0x00b2, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fd A[Catch: all -> 0x00b2, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0114 A[Catch: all -> 0x00b2, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0131 A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0171 A[Catch: all -> 0x00b2, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0187 A[Catch: all -> 0x00b2, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c0 A[Catch: all -> 0x00b2, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c7 A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #3 {all -> 0x00b2, blocks: (B:116:0x0080, B:118:0x0086, B:21:0x00c5, B:23:0x00cf, B:24:0x00dc, B:26:0x00e6, B:27:0x00f3, B:29:0x00fd, B:30:0x010a, B:32:0x0114, B:33:0x0127, B:35:0x0131, B:37:0x0138, B:41:0x0171, B:42:0x017a, B:44:0x0187, B:46:0x0190, B:47:0x01ab, B:49:0x01c0, B:50:0x01c3, B:52:0x01c7, B:104:0x0142, B:107:0x0162, B:123:0x0092, B:126:0x00b7), top: B:115:0x0080 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x020e A[EDGE_INSN: B:96:0x020e->B:76:0x020e BREAK  A[LOOP:1: B:57:0x01d5->B:68:0x01d5], SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzack
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzc() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzyq.zzc():void");
    }

    public final /* synthetic */ void zzd(long j, long j2) {
        this.zzh.zza = j;
        this.zzk = j2;
        this.zzj = true;
        this.zzn = false;
    }

    public final /* synthetic */ long zze() {
        return this.zzb;
    }

    public final /* synthetic */ zzit zzf() {
        return this.zzd;
    }

    public final /* synthetic */ long zzg() {
        return this.zzk;
    }

    public final /* synthetic */ zzia zzh() {
        return this.zzl;
    }
}
