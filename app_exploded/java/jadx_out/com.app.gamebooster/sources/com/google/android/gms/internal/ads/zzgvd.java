package com.google.android.gms.internal.ads;

import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgvd extends P32 implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgvb zzc;
    final /* synthetic */ Function2 zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgvd(zzgvb zzgvbVar, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.zzc = zzgvbVar;
        this.zzd = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        zzgvd zzgvdVar = new zzgvd(this.zzc, this.zzd, interfaceC8489yF);
        zzgvdVar.zze = obj;
        return zzgvdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgvd) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
    
        if (r4 != r0) goto L25;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.zzb
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L21
            if (r1 == r2) goto L14
            java.lang.Object r0 = r6.zze
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L12
            goto L52
        L12:
            r7 = move-exception
            goto L5a
        L14:
            java.lang.Object r1 = r6.zza
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r4 = r6.zze
            kotlinx.coroutines.sync.Mutex r4 = (kotlinx.coroutines.sync.Mutex) r4
            p000.AbstractC13426uh0.m34954S(r7)
            r7 = r4
            goto L43
        L21:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r6.zze
            SG r7 = (p000.InterfaceC1218SG) r7
            HG r7 = r7.getCoroutineContext()
            p000.AbstractC13426uh0.m34977v(r7)
            com.google.android.gms.internal.ads.zzgvb r7 = r6.zzc
            kotlin.jvm.functions.Function2 r1 = r6.zzd
            kotlinx.coroutines.sync.Mutex r7 = r7.zza()
            r6.zze = r7
            r6.zza = r1
            r6.zzb = r2
            java.lang.Object r4 = com.google.android.gms.internal.ads.zzgve.zzb(r7, r6)
            if (r4 == r0) goto L5e
        L43:
            r6.zze = r7     // Catch: java.lang.Throwable -> L56
            r6.zza = r3     // Catch: java.lang.Throwable -> L56
            r4 = 2
            r6.zzb = r4     // Catch: java.lang.Throwable -> L56
            java.lang.Object r1 = p000.AbstractC1676ZI.m8934m(r1, r6)     // Catch: java.lang.Throwable -> L56
            if (r1 == r0) goto L5e
            r0 = r7
            r7 = r1
        L52:
            kotlinx.coroutines.sync.Mutex.unlock$default(r0, r3, r2, r3)
            return r7
        L56:
            r0 = move-exception
            r5 = r0
            r0 = r7
            r7 = r5
        L5a:
            kotlinx.coroutines.sync.Mutex.unlock$default(r0, r3, r2, r3)
            throw r7
        L5e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgvd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
