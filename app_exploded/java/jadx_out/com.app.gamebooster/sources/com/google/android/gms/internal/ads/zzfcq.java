package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfcq implements zzfdt {
    private zzgey zza;
    private zzgey zzb;
    private boolean zzc;
    private boolean zzd;
    private final boolean zze = false;
    private final boolean zzf;

    public zzfcq(zzgey zzgeyVar, zzgey zzgeyVar2, boolean z, boolean z2, boolean z3) {
        this.zza = zzgeyVar;
        this.zzb = zzgeyVar2;
        this.zzc = z;
        this.zzd = z2;
        this.zzf = z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0068, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzej)).booleanValue() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0084, code lost:
    
        if (r6.zzb.zzc() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0086, code lost:
    
        r1.putString("paidv2_id_android", r6.zzb.zza());
        r1.putLong("paidv2_creation_time_android", r6.zzb.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009c, code lost:
    
        r1.putBoolean("paidv2_pub_option_android", r6.zzc);
        r1.putBoolean("paidv2_user_option_android", r6.zzd);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzel)).booleanValue() != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0036, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzek)).booleanValue() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0022, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(com.google.android.gms.internal.ads.zzbjr.zzei)).booleanValue() == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003e, code lost:
    
        if (r6.zza.zzc() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0040, code lost:
    
        r1.putString("paidv1_id_android", r6.zza.zza());
        r1.putLong("paidv1_creation_time_android", r6.zza.zzb());
     */
    @Override // com.google.android.gms.internal.ads.zzfdt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* bridge */ /* synthetic */ void zza(java.lang.Object r7) {
        /*
            r6 = this;
            android.os.Bundle r7 = (android.os.Bundle) r7
            boolean r0 = r6.zze
            if (r0 == 0) goto L8
            goto Lb3
        L8:
            java.lang.String r0 = "pii"
            android.os.Bundle r1 = com.google.android.gms.internal.ads.zzfmy.zza(r7, r0)
            boolean r2 = r6.zzf
            if (r2 != 0) goto L24
            com.google.android.gms.internal.ads.zzbji r3 = com.google.android.gms.internal.ads.zzbjr.zzei
            com.google.android.gms.internal.ads.zzbjp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r3 = r4.zzd(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L38
        L24:
            if (r2 == 0) goto L56
            com.google.android.gms.internal.ads.zzbji r3 = com.google.android.gms.internal.ads.zzbjr.zzek
            com.google.android.gms.internal.ads.zzbjp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r3 = r4.zzd(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L56
        L38:
            com.google.android.gms.internal.ads.zzgey r3 = r6.zza
            boolean r3 = r3.zzc()
            if (r3 == 0) goto L56
            com.google.android.gms.internal.ads.zzgey r3 = r6.zza
            java.lang.String r3 = r3.zza()
            java.lang.String r4 = "paidv1_id_android"
            r1.putString(r4, r3)
            com.google.android.gms.internal.ads.zzgey r3 = r6.zza
            long r3 = r3.zzb()
            java.lang.String r5 = "paidv1_creation_time_android"
            r1.putLong(r5, r3)
        L56:
            if (r2 != 0) goto L6a
            com.google.android.gms.internal.ads.zzbji r3 = com.google.android.gms.internal.ads.zzbjr.zzej
            com.google.android.gms.internal.ads.zzbjp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r3 = r4.zzd(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L7e
        L6a:
            if (r2 == 0) goto Laa
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzel
            com.google.android.gms.internal.ads.zzbjp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r3.zzd(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto Laa
        L7e:
            com.google.android.gms.internal.ads.zzgey r2 = r6.zzb
            boolean r2 = r2.zzc()
            if (r2 == 0) goto L9c
            com.google.android.gms.internal.ads.zzgey r2 = r6.zzb
            java.lang.String r2 = r2.zza()
            java.lang.String r3 = "paidv2_id_android"
            r1.putString(r3, r2)
            com.google.android.gms.internal.ads.zzgey r2 = r6.zzb
            long r2 = r2.zzb()
            java.lang.String r4 = "paidv2_creation_time_android"
            r1.putLong(r4, r2)
        L9c:
            boolean r2 = r6.zzc
            java.lang.String r3 = "paidv2_pub_option_android"
            r1.putBoolean(r3, r2)
            boolean r2 = r6.zzd
            java.lang.String r3 = "paidv2_user_option_android"
            r1.putBoolean(r3, r2)
        Laa:
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto Lb3
            r7.putBundle(r0, r1)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfcq.zza(java.lang.Object):void");
    }

    public zzfcq(boolean z) {
        this.zzf = z;
    }
}
