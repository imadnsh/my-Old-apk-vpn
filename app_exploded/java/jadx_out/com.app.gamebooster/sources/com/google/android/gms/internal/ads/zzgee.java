package com.google.android.gms.internal.ads;

import p000.AbstractC0017AF;
import p000.InterfaceC8489yF;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzgee extends AbstractC0017AF {
    Object zza;
    /* synthetic */ Object zzb;
    final /* synthetic */ zzgew zzc;
    int zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgee(zzgew zzgewVar, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.zzc = zzgewVar;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object zzA;
        this.zzb = obj;
        this.zzd |= Integer.MIN_VALUE;
        zzA = this.zzc.zzA(this);
        return zzA;
    }
}
