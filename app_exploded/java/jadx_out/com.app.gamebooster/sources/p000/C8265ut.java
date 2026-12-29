package p000;

/* renamed from: ut */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8265ut {

    /* renamed from: a */
    public Object f58690a;

    /* renamed from: b */
    public C8533yt f58691b;

    /* renamed from: c */
    public HH1 f58692c;

    /* renamed from: d */
    public boolean f58693d;

    /* renamed from: a */
    public final void m35005a(Object obj) {
        this.f58693d = true;
        C8533yt c8533yt = this.f58691b;
        if (c8533yt == null || !c8533yt.f61474b.set(obj)) {
            return;
        }
        this.f58690a = null;
        this.f58691b = null;
        this.f58692c = null;
    }

    /* renamed from: b */
    public final void m35006b(Throwable th) {
        this.f58693d = true;
        C8533yt c8533yt = this.f58691b;
        if (c8533yt == null || !c8533yt.f61474b.setException(th)) {
            return;
        }
        this.f58690a = null;
        this.f58691b = null;
        this.f58692c = null;
    }

    public final void finalize() {
        HH1 hh1;
        C8533yt c8533yt = this.f58691b;
        if (c8533yt != null) {
            C8465xt c8465xt = c8533yt.f61474b;
            if (!c8465xt.isDone()) {
                c8465xt.setException(new C8332vt("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f58690a));
            }
        }
        if (this.f58693d || (hh1 = this.f58692c) == null) {
            return;
        }
        hh1.set(null);
    }
}
