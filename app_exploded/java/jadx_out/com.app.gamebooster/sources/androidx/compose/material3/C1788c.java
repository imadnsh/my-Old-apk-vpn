package androidx.compose.material3;

import p000.AbstractC8432xM;
import p000.C0432GV;
import p000.C12065mJ1;
import p000.C8604zz;
import p000.InterfaceC0620JQ;
import p000.InterfaceC9396Nu0;
import p000.InterfaceC9672Sx0;

/* renamed from: androidx.compose.material3.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C1788c implements InterfaceC9396Nu0 {

    /* renamed from: a */
    public final boolean f20616a;

    /* renamed from: b */
    public final float f20617b;

    /* renamed from: c */
    public final long f20618c;

    public C1788c(boolean z, float f, long j) {
        this.f20616a = z;
        this.f20617b = f;
        this.f20618c = j;
    }

    @Override // p000.InterfaceC9396Nu0
    /* renamed from: a */
    public final InterfaceC0620JQ mo4970a(InterfaceC9672Sx0 interfaceC9672Sx0) {
        return new DelegatingThemeAwareRippleNode(interfaceC9672Sx0, this.f20616a, this.f20617b, new C12065mJ1(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1788c)) {
            return false;
        }
        C1788c c1788c = (C1788c) obj;
        if (this.f20616a == c1788c.f20616a && C0432GV.m2636b(this.f20617b, c1788c.f20617b)) {
            return C8604zz.m36409c(this.f20618c, c1788c.f20618c);
        }
        return false;
    }

    @Override // p000.InterfaceC9396Nu0
    public final int hashCode() {
        int m35716b = AbstractC8432xM.m35716b(this.f20617b, Boolean.hashCode(this.f20616a) * 31, 961);
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f20618c) + m35716b;
    }
}
