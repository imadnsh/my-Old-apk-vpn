package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import p000.AbstractC10379bz0;
import p000.InterfaceC0048Ai;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzwx implements InterfaceC0048Ai {
    final /* synthetic */ zzws zza;
    final /* synthetic */ InterfaceC0048Ai zzb;

    public zzwx(zzws zzwsVar, InterfaceC0048Ai interfaceC0048Ai) {
        this.zza = zzwsVar;
        this.zzb = interfaceC0048Ai;
    }

    @Override // p000.InterfaceC0048Ai
    public final ListenableFuture call() {
        zzws zzwsVar = this.zza;
        AbstractC10379bz0.m10862n(zzwsVar);
        zzwq zzd = zzvy.zzd();
        zzws zzc = zzvy.zzc(zzd, zzwsVar);
        try {
            ListenableFuture call = this.zzb.call();
            zzvy.zzc(zzd, zzc);
            AbstractC10379bz0.m10864p(call, "wrapInTrace(...)");
            return call;
        } finally {
        }
    }

    public final String toString() {
        InterfaceC0048Ai interfaceC0048Ai = this.zzb;
        StringBuilder sb = new StringBuilder(interfaceC0048Ai.toString().length() + 14);
        sb.append("propagating=[");
        sb.append(interfaceC0048Ai);
        sb.append(C5126m4.j.f36039e);
        return sb.toString();
    }
}
