package com.google.android.gms.internal.ads;

import p000.AbstractC0017AF;
import p000.InterfaceC8489yF;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzged extends AbstractC0017AF {
    long zza;
    Object zzb;
    /* synthetic */ Object zzc;
    final /* synthetic */ zzgew zzd;
    int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzged(zzgew zzgewVar, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.zzd = zzgewVar;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object zzB;
        this.zzc = obj;
        this.zze |= Integer.MIN_VALUE;
        zzB = this.zzd.zzB(0L, this);
        return zzB;
    }
}
