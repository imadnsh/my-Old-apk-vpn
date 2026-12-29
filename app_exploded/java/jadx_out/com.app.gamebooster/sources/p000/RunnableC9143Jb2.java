package p000;

import kotlinx.coroutines.TimeoutCancellationException;

/* renamed from: Jb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC9143Jb2 extends C13215tM1 implements Runnable {

    /* renamed from: e */
    public final long f7262e;

    public RunnableC9143Jb2(long j, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF, abstractC0017AF.get$context());
        this.f7262e = j;
    }

    @Override // p000.C12209nB0
    /* renamed from: V */
    public final String mo3836V() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.mo3836V());
        sb.append("(timeMillis=");
        return AbstractC8432xM.m35721g(sb, this.f7262e, ')');
    }

    @Override // java.lang.Runnable
    public final void run() {
        FB1.m2158f0(this.f55247c);
        m32634t(new TimeoutCancellationException("Timed out waiting for " + this.f7262e + " ms", this));
    }
}
