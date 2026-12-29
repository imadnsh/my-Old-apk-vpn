package com.adjust.sdk.sig;

import java.io.Serializable;

/* renamed from: com.adjust.sdk.sig.j2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2412j2 implements Serializable {

    /* renamed from: a */
    public final Throwable f23006a;

    public C2412j2(Throwable th) {
        this.f23006a = th;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2412j2) && this.f23006a.equals(((C2412j2) obj).f23006a);
    }

    public final int hashCode() {
        return this.f23006a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f23006a + ')';
    }
}
