package com.google.android.gms.internal.ads;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;
import p000.AbstractC0677K8;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.C12505p00;
import p000.C8301vQ;
import p000.EnumC1281TG;
import p000.EnumC1408VG;
import p000.InterfaceC0481HG;
import p000.InterfaceC1218SG;
import p000.InterfaceC8235uQ;
import p000.InterfaceC8489yF;
import p000.Ti2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgve {
    public static final InterfaceC8235uQ zza(InterfaceC1218SG interfaceC1218SG, zzgvb zzgvbVar, Function2 function2) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "<this>");
        AbstractC10379bz0.m10865q(zzgvbVar, "coroutineSequence");
        AbstractC10379bz0.m10865q(function2, "block");
        EnumC1408VG enumC1408VG = EnumC1408VG.f16170d;
        Function2 zzgvdVar = new zzgvd(zzgvbVar, function2, null);
        InterfaceC0481HG m4022T = AbstractC0677K8.m4022T(interfaceC1218SG, C12505p00.f54523a);
        EnumC1408VG enumC1408VG2 = EnumC1408VG.f16167a;
        C8301vQ c8301vQ = new C8301vQ(m4022T, true);
        c8301vQ.m33463i0(enumC1408VG, c8301vQ, zzgvdVar);
        return c8301vQ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object zzc(Mutex mutex, InterfaceC8489yF interfaceC8489yF) {
        Object m10778Q = AbstractC10369bv2.m10778Q(zzgvc.zza, mutex, interfaceC8489yF);
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (m10778Q != enumC1281TG) {
            AbstractC10369bv2.m10803y(interfaceC8489yF).resumeWith(Ti2.f14964a);
        }
        AbstractC10379bz0.m10865q(interfaceC8489yF, "frame");
        return enumC1281TG;
    }
}
