package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class RP0 {

    /* renamed from: a */
    public final InterfaceC11945ld1 f13099a;

    /* renamed from: b */
    public boolean f13100b;

    /* renamed from: c */
    public int f13101c = -1;

    /* renamed from: d */
    public final /* synthetic */ SP0 f13102d;

    public RP0(SP0 sp0, InterfaceC11945ld1 interfaceC11945ld1) {
        this.f13102d = sp0;
        this.f13099a = interfaceC11945ld1;
    }

    /* renamed from: a */
    public final void m6379a(boolean z) {
        if (z == this.f13100b) {
            return;
        }
        this.f13100b = z;
        int i = z ? 1 : -1;
        SP0 sp0 = this.f13102d;
        int i2 = sp0.f13861c;
        sp0.f13861c = i + i2;
        if (!sp0.f13862d) {
            sp0.f13862d = true;
            while (true) {
                try {
                    int i3 = sp0.f13861c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        sp0.mo6705f();
                    } else if (z3) {
                        sp0.mo6706g();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    sp0.f13862d = false;
                    throw th;
                }
            }
            sp0.f13862d = false;
        }
        if (this.f13100b) {
            sp0.m6702c(this);
        }
    }

    /* renamed from: b */
    public void mo6013b() {
    }

    /* renamed from: c */
    public boolean mo6014c(XN0 xn0) {
        return false;
    }

    /* renamed from: d */
    public abstract boolean mo5617d();
}
