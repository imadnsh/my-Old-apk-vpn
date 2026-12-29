package p000;

/* renamed from: cS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10452cS1 implements InterfaceC6572fZ {

    /* renamed from: a */
    public final C8380wd f22505a;

    /* renamed from: b */
    public final int f22506b;

    public C10452cS1(String str, int i) {
        this.f22505a = new C8380wd(str);
        this.f22506b = i;
    }

    @Override // p000.InterfaceC6572fZ
    /* renamed from: a */
    public final void mo458a(C1970bj c1970bj) {
        int i = c1970bj.f21965d;
        C8380wd c8380wd = this.f22505a;
        if (i != -1) {
            int i2 = c1970bj.f21966e;
            String str = c8380wd.f59823b;
            String str2 = c8380wd.f59823b;
            c1970bj.m10705d(i, i2, str);
            if (str2.length() > 0) {
                c1970bj.m10706e(i, str2.length() + i);
            }
        } else {
            int i3 = c1970bj.f21963b;
            int i4 = c1970bj.f21964c;
            String str3 = c8380wd.f59823b;
            String str4 = c8380wd.f59823b;
            c1970bj.m10705d(i3, i4, str3);
            if (str4.length() > 0) {
                c1970bj.m10706e(i3, str4.length() + i3);
            }
        }
        int i5 = c1970bj.f21963b;
        int i6 = c1970bj.f21964c;
        int i7 = i5 == i6 ? i6 : -1;
        int i8 = this.f22506b;
        int m29587r = C10987fk0.m29587r(i8 > 0 ? (i7 + i8) - 1 : (i7 + i8) - c8380wd.f59823b.length(), 0, ((C1774aj) c1970bj.f21967f).m9337n());
        c1970bj.m10707f(m29587r, m29587r);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10452cS1)) {
            return false;
        }
        C10452cS1 c10452cS1 = (C10452cS1) obj;
        return AbstractC10379bz0.m10859k(this.f22505a.f59823b, c10452cS1.f22505a.f59823b) && this.f22506b == c10452cS1.f22506b;
    }

    public final int hashCode() {
        return (this.f22505a.f59823b.hashCode() * 31) + this.f22506b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.f22505a.f59823b);
        sb.append("', newCursorPosition=");
        return AbstractC8323vk.m35204o(sb, this.f22506b, ')');
    }
}
