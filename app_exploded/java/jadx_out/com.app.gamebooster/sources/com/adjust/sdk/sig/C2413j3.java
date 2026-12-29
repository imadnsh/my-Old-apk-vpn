package com.adjust.sdk.sig;

import java.io.Serializable;

/* renamed from: com.adjust.sdk.sig.j3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2413j3 implements InterfaceC2463u1, Serializable {

    /* renamed from: a */
    public InterfaceC2395g0 f23007a;

    /* renamed from: b */
    public volatile Object f23008b = C2423l3.f23016a;

    /* renamed from: c */
    public final Object f23009c = this;

    public C2413j3(InterfaceC2395g0 interfaceC2395g0) {
        this.f23007a = interfaceC2395g0;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2463u1
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f23008b;
        C2423l3 c2423l3 = C2423l3.f23016a;
        if (obj2 != c2423l3) {
            return obj2;
        }
        synchronized (this.f23009c) {
            obj = this.f23008b;
            if (obj == c2423l3) {
                obj = this.f23007a.mo11404a();
                this.f23008b = obj;
                this.f23007a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.f23008b != C2423l3.f23016a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
