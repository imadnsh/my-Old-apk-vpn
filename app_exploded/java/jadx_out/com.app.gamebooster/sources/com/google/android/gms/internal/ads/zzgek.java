package com.google.android.gms.internal.ads;

import kotlin.jvm.functions.Function2;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgek extends P32 implements Function2 {
    int zza;
    final /* synthetic */ zzgew zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgek(zzgew zzgewVar, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.zzb = zzgewVar;
        this.zzc = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new zzgek(this.zzb, this.zzc, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgek) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object zzt;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.zza;
        AbstractC13426uh0.m34954S(obj);
        if (i == 0) {
            zzgew zzgewVar = this.zzb;
            String str = this.zzc;
            this.zza = 1;
            zzt = zzgewVar.zzt(str, this);
            if (zzt == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return Ti2.f14964a;
    }
}
