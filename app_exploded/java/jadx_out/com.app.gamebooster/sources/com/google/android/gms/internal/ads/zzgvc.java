package com.google.android.gms.internal.ads;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;
import p000.C10319bf0;
import p000.C11537j41;
import p000.InterfaceC8489yF;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final /* synthetic */ class zzgvc extends C10319bf0 implements Function2 {
    public static final zzgvc zza = new zzgvc();

    public zzgvc() {
        super(2, zzgve.class, "lockWithoutOwner", "lockWithoutOwner(Lkotlinx/coroutines/sync/Mutex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C11537j41) ((Mutex) obj)).m31419e((InterfaceC8489yF) obj2);
    }
}
