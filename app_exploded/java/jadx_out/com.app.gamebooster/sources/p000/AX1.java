package p000;

import android.graphics.Shader;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AX1 extends AbstractC1191Rq {

    /* renamed from: a */
    public final long f271a;

    public AX1(long j) {
        this.f271a = j;
    }

    @Override // p000.AbstractC1191Rq
    /* renamed from: applyTo-Pq9zytI, reason: not valid java name */
    public final void mo36417applyToPq9zytI(long j, InterfaceC10991fl1 interfaceC10991fl1, float f) {
        C1760aa c1760aa = (C1760aa) interfaceC10991fl1;
        c1760aa.m9291e(1.0f);
        long j2 = this.f271a;
        if (f != 1.0f) {
            j2 = C8604zz.m36408b(C8604zz.m36410d(j2) * f, j2);
        }
        c1760aa.m9293g(j2);
        if (((Shader) c1760aa.f20130c) != null) {
            c1760aa.m9296j(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AX1) {
            return C8604zz.m36409c(this.f271a, ((AX1) obj).f271a);
        }
        return false;
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f271a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) C8604zz.m36415i(this.f271a)) + ')';
    }
}
