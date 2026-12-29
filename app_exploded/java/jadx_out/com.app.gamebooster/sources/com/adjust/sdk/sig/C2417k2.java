package com.adjust.sdk.sig;

import com.vungle.ads.internal.executor.FutureC5932b;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.adjust.sdk.sig.k2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2417k2 implements InterfaceC2463u1, Serializable {

    /* renamed from: c */
    public static final AtomicReferenceFieldUpdater f23010c = AtomicReferenceFieldUpdater.newUpdater(C2417k2.class, Object.class, FutureC5932b.f41786b);

    /* renamed from: a */
    public volatile InterfaceC2395g0 f23011a;

    /* renamed from: b */
    public volatile Object f23012b = C2423l3.f23016a;

    public C2417k2(InterfaceC2395g0 interfaceC2395g0) {
        this.f23011a = interfaceC2395g0;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2463u1
    public final Object getValue() {
        Object obj = this.f23012b;
        C2423l3 c2423l3 = C2423l3.f23016a;
        if (obj != c2423l3) {
            return obj;
        }
        InterfaceC2395g0 interfaceC2395g0 = this.f23011a;
        if (interfaceC2395g0 != null) {
            Object mo11404a = interfaceC2395g0.mo11404a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23010c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c2423l3, mo11404a)) {
                if (atomicReferenceFieldUpdater.get(this) != c2423l3) {
                }
            }
            this.f23011a = null;
            return mo11404a;
        }
        return this.f23012b;
    }

    public final String toString() {
        return this.f23012b != C2423l3.f23016a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
