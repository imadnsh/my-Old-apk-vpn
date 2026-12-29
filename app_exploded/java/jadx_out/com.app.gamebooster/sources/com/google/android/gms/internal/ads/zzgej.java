package com.google.android.gms.internal.ads;

import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzgej extends P32 implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzgdm zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgej(zzgdm zzgdmVar, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.zzb = zzgdmVar;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        zzgej zzgejVar = new zzgej(this.zzb, interfaceC8489yF);
        zzgejVar.zza = obj;
        return zzgejVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgej) create((zzgdp) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        zzgdr zza = zzgdq.zza((zzgdo) ((zzgdp) this.zza).zzcd());
        zzijz zzb = zza.zzb();
        zzgdm zzgdmVar = this.zzb;
        String zza2 = zzgdmVar.zza();
        AbstractC10379bz0.m10864p(zza2, "getGwsQueryId(...)");
        zza.zzc(zzb, zza2, zzgdmVar);
        return zza.zza();
    }
}
