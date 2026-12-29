package p000;

import java.util.List;

/* renamed from: r00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12831r00 implements InterfaceC14176zF0 {

    /* renamed from: a */
    public final XD0 f55886a;

    /* renamed from: b */
    public final boolean f55887b;

    public C12831r00(XD0 xd0, boolean z) {
        AbstractC10379bz0.m10865q(xd0, "classifier");
        this.f55886a = xd0;
        this.f55887b = z;
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: c */
    public final boolean mo491c() {
        return this.f55887b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12831r00)) {
            return false;
        }
        C12831r00 c12831r00 = (C12831r00) obj;
        return AbstractC10379bz0.m10859k(this.f55886a, c12831r00.f55886a) && this.f55887b == c12831r00.f55887b;
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: f */
    public final InterfaceC11728kE0 mo492f() {
        return this.f55886a;
    }

    @Override // p000.RD0
    public final List getAnnotations() {
        return C12994s00.f56619a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f55887b) + (this.f55886a.hashCode() * 31);
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: j */
    public final List mo493j() {
        return C12994s00.f56619a;
    }
}
