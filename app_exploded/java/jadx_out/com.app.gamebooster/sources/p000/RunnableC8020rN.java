package p000;

import android.graphics.Bitmap;
import android.util.SparseArray;

/* renamed from: rN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC8020rN implements Runnable {

    /* renamed from: a */
    public final C8061ro f56094a;

    /* renamed from: b */
    public final InterfaceC8528yo f56095b;

    /* renamed from: c */
    public final int f56096c;

    /* renamed from: d */
    public final int f56097d;

    /* renamed from: e */
    public final /* synthetic */ C8097sN f56098e;

    public RunnableC8020rN(C8097sN c8097sN, C8061ro c8061ro, InterfaceC8528yo interfaceC8528yo, int i, int i2) {
        this.f56098e = c8097sN;
        this.f56094a = c8061ro;
        this.f56095b = interfaceC8528yo;
        this.f56096c = i;
        this.f56097d = i2;
    }

    /* renamed from: a */
    public final boolean m33805a(int i, int i2) {
        C0025AN mo8825l;
        C8097sN c8097sN = this.f56098e;
        C8061ro c8061ro = this.f56094a;
        int i3 = 2;
        try {
            if (i2 == 1) {
                mo8825l = this.f56095b.mo8825l();
            } else {
                if (i2 != 2) {
                    return false;
                }
                try {
                    mo8825l = ((AbstractC12141mo1) c8097sN.f56938b).mo32539a(c8061ro.f56468k, c8061ro.f56469l, (Bitmap.Config) c8097sN.f56940d);
                    i3 = -1;
                } catch (RuntimeException e) {
                    c8097sN.getClass();
                    AbstractC13498v50.m35070p(C8097sN.class, "Failed to create frame bitmap", e);
                    return false;
                }
            }
            C0025AN c0025an = mo8825l;
            boolean m33806b = m33806b(i, c0025an, i2);
            C0025AN.m164h(c0025an);
            return (m33806b || i3 == -1) ? m33806b : m33805a(i, i3);
        } catch (Throwable th) {
            C0025AN.m164h(null);
            throw th;
        }
    }

    /* renamed from: b */
    public final boolean m33806b(int i, C0025AN c0025an, int i2) {
        if (!C0025AN.m160C(c0025an) || c0025an == null || !((C8112sc) this.f56098e.f56939c).m34274f(i, (Bitmap) c0025an.m169p())) {
            return false;
        }
        this.f56098e.getClass();
        AbstractC13498v50.m35066l(C8097sN.class, "Frame %d ready.", Integer.valueOf(i));
        synchronized (((SparseArray) this.f56098e.f56942f)) {
            this.f56095b.mo8823i(i, c0025an);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f56095b.mo8822h(this.f56096c)) {
                this.f56098e.getClass();
                AbstractC13498v50.m35066l(C8097sN.class, "Frame %d is cached already.", Integer.valueOf(this.f56096c));
                C8097sN c8097sN = this.f56098e;
                synchronized (((SparseArray) c8097sN.f56942f)) {
                    ((SparseArray) c8097sN.f56942f).remove(this.f56097d);
                }
                return;
            }
            if (m33805a(this.f56096c, 1)) {
                this.f56098e.getClass();
                AbstractC13498v50.m35066l(C8097sN.class, "Prepared frame %d.", Integer.valueOf(this.f56096c));
            } else {
                this.f56098e.getClass();
                AbstractC13498v50.m35061g(C8097sN.class, "Could not prepare frame %d.", Integer.valueOf(this.f56096c));
            }
            C8097sN c8097sN2 = this.f56098e;
            synchronized (((SparseArray) c8097sN2.f56942f)) {
                ((SparseArray) c8097sN2.f56942f).remove(this.f56097d);
            }
        } catch (Throwable th) {
            C8097sN c8097sN3 = this.f56098e;
            synchronized (((SparseArray) c8097sN3.f56942f)) {
                ((SparseArray) c8097sN3.f56942f).remove(this.f56097d);
                throw th;
            }
        }
    }
}
