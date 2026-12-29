package p000;

import android.view.Choreographer;
import com.facebook.react.bridge.ReactContext;

/* renamed from: Nc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ChoreographerFrameCallbackC9360Nc0 implements Choreographer.FrameCallback {

    /* renamed from: a */
    public final ReactContext f10290a;

    /* renamed from: b */
    public Choreographer f10291b;

    /* renamed from: c */
    public final C0359FT f10292c;

    /* renamed from: d */
    public long f10293d;

    /* renamed from: e */
    public long f10294e;

    /* renamed from: f */
    public int f10295f;

    /* renamed from: g */
    public int f10296g;

    /* renamed from: h */
    public int f10297h;

    /* renamed from: i */
    public int f10298i;

    /* renamed from: j */
    public double f10299j;

    /* renamed from: k */
    public boolean f10300k;

    public ChoreographerFrameCallbackC9360Nc0(ReactContext reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        this.f10290a = reactContext;
        this.f10292c = new C0359FT();
        this.f10293d = -1L;
        this.f10294e = -1L;
        this.f10299j = 60.0d;
        this.f10300k = true;
    }

    /* renamed from: a */
    public final int m5013a() {
        return (int) (((this.f10299j * ((int) ((this.f10294e - this.f10293d) / 1000000.0d))) / 1000) + 1);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z;
        if (this.f10293d == -1) {
            this.f10293d = j;
        }
        long j2 = this.f10294e;
        this.f10294e = j;
        C0359FT c0359ft = this.f10292c;
        synchronized (c0359ft) {
            try {
                boolean m4037m = AbstractC0677K8.m4037m(c0359ft.f4269d, j2, j);
                long m4036l = AbstractC0677K8.m4036l(c0359ft.f4266a, j2, j);
                long m4036l2 = AbstractC0677K8.m4036l(c0359ft.f4267b, j2, j);
                z = false;
                boolean z2 = (m4036l == -1 && m4036l2 == -1) ? c0359ft.f4270e : m4036l > m4036l2;
                if (!m4037m) {
                    if (z2 && !AbstractC0677K8.m4037m(c0359ft.f4268c, j2, j)) {
                    }
                    AbstractC0677K8.m4032j(c0359ft.f4266a, j);
                    AbstractC0677K8.m4032j(c0359ft.f4267b, j);
                    AbstractC0677K8.m4032j(c0359ft.f4268c, j);
                    AbstractC0677K8.m4032j(c0359ft.f4269d, j);
                    c0359ft.f4270e = z2;
                }
                z = true;
                AbstractC0677K8.m4032j(c0359ft.f4266a, j);
                AbstractC0677K8.m4032j(c0359ft.f4267b, j);
                AbstractC0677K8.m4032j(c0359ft.f4268c, j);
                AbstractC0677K8.m4032j(c0359ft.f4269d, j);
                c0359ft.f4270e = z2;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.f10298i++;
        }
        this.f10295f++;
        int m5013a = m5013a();
        if ((m5013a - this.f10296g) - 1 >= 4) {
            this.f10297h++;
        }
        this.f10296g = m5013a;
        Choreographer choreographer = this.f10291b;
        if (choreographer != null) {
            choreographer.postFrameCallback(this);
        }
    }
}
