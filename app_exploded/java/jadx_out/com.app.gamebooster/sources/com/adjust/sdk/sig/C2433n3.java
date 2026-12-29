package com.adjust.sdk.sig;

import java.io.Serializable;

/* renamed from: com.adjust.sdk.sig.n3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2433n3 implements InterfaceC2463u1, Serializable {

    /* renamed from: a */
    public InterfaceC2395g0 f23025a;

    /* renamed from: b */
    public Object f23026b = C2423l3.f23016a;

    public C2433n3(InterfaceC2395g0 interfaceC2395g0) {
        this.f23025a = interfaceC2395g0;
    }

    @Override // com.adjust.sdk.sig.InterfaceC2463u1
    public final Object getValue() {
        if (this.f23026b == C2423l3.f23016a) {
            this.f23026b = this.f23025a.mo11404a();
            this.f23025a = null;
        }
        return this.f23026b;
    }

    public final String toString() {
        return this.f23026b != C2423l3.f23016a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
