package p000;

/* renamed from: eS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10779eS1 implements InterfaceC6572fZ {

    /* renamed from: a */
    public final int f44099a;

    /* renamed from: b */
    public final int f44100b;

    public C10779eS1(int i, int i2) {
        this.f44099a = i;
        this.f44100b = i2;
    }

    @Override // p000.InterfaceC6572fZ
    /* renamed from: a */
    public final void mo458a(C1970bj c1970bj) {
        int m29587r = C10987fk0.m29587r(this.f44099a, 0, ((C1774aj) c1970bj.f21967f).m9337n());
        int m29587r2 = C10987fk0.m29587r(this.f44100b, 0, ((C1774aj) c1970bj.f21967f).m9337n());
        if (m29587r < m29587r2) {
            c1970bj.m10707f(m29587r, m29587r2);
        } else {
            c1970bj.m10707f(m29587r2, m29587r);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10779eS1)) {
            return false;
        }
        C10779eS1 c10779eS1 = (C10779eS1) obj;
        return this.f44099a == c10779eS1.f44099a && this.f44100b == c10779eS1.f44100b;
    }

    public final int hashCode() {
        return (this.f44099a * 31) + this.f44100b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.f44099a);
        sb.append(", end=");
        return AbstractC8323vk.m35204o(sb, this.f44100b, ')');
    }
}
