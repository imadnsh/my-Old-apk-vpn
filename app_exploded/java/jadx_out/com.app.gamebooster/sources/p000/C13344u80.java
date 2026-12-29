package p000;

import android.content.Context;

/* renamed from: u80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13344u80 implements InterfaceC0591Iz {

    /* renamed from: a */
    public final long f58215a;

    public C13344u80(long j) {
        this.f58215a = j;
    }

    @Override // p000.InterfaceC0591Iz
    /* renamed from: a */
    public final long mo3714a(Context context) {
        return this.f58215a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13344u80) && C8604zz.m36409c(this.f58215a, ((C13344u80) obj).f58215a);
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f58215a);
    }

    public final String toString() {
        return "FixedColorProvider(color=" + ((Object) C8604zz.m36415i(this.f58215a)) + ')';
    }
}
