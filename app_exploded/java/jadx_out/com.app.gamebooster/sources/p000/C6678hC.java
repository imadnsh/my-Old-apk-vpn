package p000;

import org.apache.commons.p027io.IOUtils;

/* renamed from: hC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6678hC extends C0990Op {

    /* renamed from: d */
    public final AbstractC13190tB0 f46158d;

    /* renamed from: e */
    public int f46159e;

    public C6678hC(C6454dm c6454dm, AbstractC13190tB0 abstractC13190tB0) {
        super(c6454dm);
        this.f46158d = abstractC13190tB0;
    }

    @Override // p000.C0990Op
    /* renamed from: g */
    public final void mo5392g() {
        this.f11155b = true;
        this.f46159e++;
    }

    @Override // p000.C0990Op
    /* renamed from: k */
    public final void mo5396k() {
        this.f11155b = false;
        m5402q(IOUtils.LINE_SEPARATOR_UNIX);
        int i = this.f46159e;
        for (int i2 = 0; i2 < i; i2++) {
            m5402q(this.f46158d.f57601a.f3196f);
        }
    }

    @Override // p000.C0990Op
    /* renamed from: l */
    public final void mo5397l() {
        if (this.f11155b) {
            this.f11155b = false;
        } else {
            mo5396k();
        }
    }

    @Override // p000.C0990Op
    /* renamed from: w */
    public final void mo5407w() {
        m5399n(' ');
    }

    @Override // p000.C0990Op
    /* renamed from: y */
    public final void mo5408y() {
        this.f46159e--;
    }
}
