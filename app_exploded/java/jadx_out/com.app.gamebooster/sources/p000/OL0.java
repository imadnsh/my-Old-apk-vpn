package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OL0 {

    /* renamed from: a */
    public final Object f10851a;

    /* renamed from: b */
    public final PL0 f10852b;

    /* renamed from: d */
    public int f10854d;

    /* renamed from: e */
    public OL0 f10855e;

    /* renamed from: f */
    public boolean f10856f;

    /* renamed from: c */
    public int f10853c = -1;

    /* renamed from: g */
    public final C9433Ol1 f10857g = AbstractC11621je0.m31648I(null);

    public OL0(Object obj, PL0 pl0) {
        this.f10851a = obj;
        this.f10852b = pl0;
    }

    /* renamed from: a */
    public final OL0 m5195a() {
        if (this.f10856f) {
            AbstractC13634vw0.m35246c("Pin should not be called on an already disposed item ");
        }
        if (this.f10854d == 0) {
            this.f10852b.f11486a.add(this);
            OL0 ol0 = (OL0) this.f10857g.getValue();
            if (ol0 != null) {
                ol0.m5195a();
            } else {
                ol0 = null;
            }
            this.f10855e = ol0;
        }
        this.f10854d++;
        return this;
    }

    /* renamed from: b */
    public final void m5196b() {
        if (this.f10856f) {
            return;
        }
        if (this.f10854d <= 0) {
            AbstractC13634vw0.m35246c("Release should only be called once");
        }
        int i = this.f10854d - 1;
        this.f10854d = i;
        if (i == 0) {
            this.f10852b.f11486a.remove(this);
            OL0 ol0 = this.f10855e;
            if (ol0 != null) {
                ol0.m5196b();
            }
            this.f10855e = null;
        }
    }
}
