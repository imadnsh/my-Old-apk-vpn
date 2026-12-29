package p000;

/* renamed from: BA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0078BA implements InterfaceC6572fZ {

    /* renamed from: a */
    public final C8380wd f890a;

    /* renamed from: b */
    public final int f891b;

    public C0078BA(C8380wd c8380wd, int i) {
        this.f890a = c8380wd;
        this.f891b = i;
    }

    @Override // p000.InterfaceC6572fZ
    /* renamed from: a */
    public final void mo458a(C1970bj c1970bj) {
        int i = c1970bj.f21965d;
        C8380wd c8380wd = this.f890a;
        if (i != -1) {
            c1970bj.m10705d(i, c1970bj.f21966e, c8380wd.f59823b);
        } else {
            c1970bj.m10705d(c1970bj.f21963b, c1970bj.f21964c, c8380wd.f59823b);
        }
        int i2 = c1970bj.f21963b;
        int i3 = c1970bj.f21964c;
        int i4 = i2 == i3 ? i3 : -1;
        int i5 = this.f891b;
        int m29587r = C10987fk0.m29587r(i5 > 0 ? (i4 + i5) - 1 : (i4 + i5) - c8380wd.f59823b.length(), 0, ((C1774aj) c1970bj.f21967f).m9337n());
        c1970bj.m10707f(m29587r, m29587r);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0078BA)) {
            return false;
        }
        C0078BA c0078ba = (C0078BA) obj;
        return AbstractC10379bz0.m10859k(this.f890a.f59823b, c0078ba.f890a.f59823b) && this.f891b == c0078ba.f891b;
    }

    public final int hashCode() {
        return (this.f890a.f59823b.hashCode() * 31) + this.f891b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.f890a.f59823b);
        sb.append("', newCursorPosition=");
        return AbstractC8323vk.m35204o(sb, this.f891b, ')');
    }

    public C0078BA(String str, int i) {
        this(new C8380wd(str), i);
    }
}
