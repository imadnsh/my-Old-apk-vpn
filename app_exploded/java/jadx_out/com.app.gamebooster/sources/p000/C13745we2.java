package p000;

import java.util.Set;

/* renamed from: we2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13745we2 implements InterfaceC13582ve2 {

    /* renamed from: a */
    public final Set f59841a;

    /* renamed from: b */
    public final C1572Xk f59842b;

    /* renamed from: c */
    public final C13908xe2 f59843c;

    public C13745we2(Set set, C1572Xk c1572Xk, C13908xe2 c13908xe2) {
        this.f59841a = set;
        this.f59842b = c1572Xk;
        this.f59843c = c13908xe2;
    }

    /* renamed from: a */
    public final O02 m35490a(String str, L00 l00, Nd2 nd2) {
        Set set = this.f59841a;
        if (set.contains(l00)) {
            return new O02(this.f59842b, str, l00, nd2, this.f59843c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", l00, set));
    }
}
