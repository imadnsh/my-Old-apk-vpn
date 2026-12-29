package com.adjust.sdk.sig;

/* renamed from: com.adjust.sdk.sig.z1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C2483z1 implements InterfaceC2451r1 {

    /* renamed from: a */
    public final C2427m2 f23066a = new C2427m2(C2476x2.f23063b);

    @Override // com.adjust.sdk.sig.InterfaceC2451r1
    /* renamed from: a */
    public final InterfaceC2422l2 mo11420a() {
        return this.f23066a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2483z1.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return C2476x2.f23062a.hashCode();
    }

    @Override // com.adjust.sdk.sig.InterfaceC2451r1
    /* renamed from: a */
    public final void mo11421a(C2468v2 c2468v2, Object obj) {
        if (obj != null) {
            c2468v2.m11428a(C2476x2.f23062a, obj);
            return;
        }
        C2436o1 c2436o1 = c2468v2.f23049a.f23058a;
        c2436o1.m11414a(c2436o1.f23028b, 4);
        "null".getChars(0, 4, c2436o1.f23027a, c2436o1.f23028b);
        c2436o1.f23028b += 4;
    }
}
