package com.google.android.gms.internal.ads;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgdr {
    private final zzgdo zza;

    public /* synthetic */ zzgdr(zzgdo zzgdoVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = zzgdoVar;
    }

    public final /* synthetic */ zzgdp zza() {
        zzihc zzbu = this.zza.zzbu();
        AbstractC10379bz0.m10864p(zzbu, "build(...)");
        return (zzgdp) zzbu;
    }

    public final /* synthetic */ zzijz zzb() {
        Map zzb = this.zza.zzb();
        AbstractC10379bz0.m10864p(zzb, "getQueryIdToAdQualityDataMapMap(...)");
        return new zzijz(zzb);
    }

    public final void zzc(zzijz zzijzVar, String str, zzgdm zzgdmVar) {
        AbstractC10379bz0.m10865q(zzijzVar, "<this>");
        AbstractC10379bz0.m10865q(str, "key");
        AbstractC10379bz0.m10865q(zzgdmVar, "value");
        this.zza.zzc(str, zzgdmVar);
    }

    public final /* synthetic */ void zzd(zzijz zzijzVar, String str) {
        AbstractC10379bz0.m10865q(zzijzVar, "<this>");
        AbstractC10379bz0.m10865q(str, "key");
        this.zza.zza(str);
    }
}
