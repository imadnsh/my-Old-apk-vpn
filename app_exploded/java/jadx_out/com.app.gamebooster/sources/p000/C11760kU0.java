package p000;

import java.lang.ref.WeakReference;

/* renamed from: kU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11760kU0 implements MU0 {

    /* renamed from: a */
    public final /* synthetic */ int f50874a;

    /* renamed from: b */
    public final WeakReference f50875b;

    public C11760kU0(C11923lU0 c11923lU0, int i) {
        this.f50874a = i;
        switch (i) {
            case 1:
                this.f50875b = new WeakReference(c11923lU0);
                break;
            default:
                this.f50875b = new WeakReference(c11923lU0);
                break;
        }
    }

    @Override // p000.MU0
    public final void onResult(Object obj) {
        switch (this.f50874a) {
            case 0:
                Throwable th = (Throwable) obj;
                C11923lU0 c11923lU0 = (C11923lU0) this.f50875b.get();
                if (c11923lU0 != null) {
                    int i = c11923lU0.f51596g;
                    if (i != 0) {
                        c11923lU0.setImageResource(i);
                    }
                    MU0 mu0 = c11923lU0.f51595f;
                    if (mu0 == null) {
                        mu0 = C11923lU0.f51592q;
                    }
                    mu0.onResult(th);
                    break;
                }
                break;
            default:
                C13393uU0 c13393uU0 = (C13393uU0) obj;
                C11923lU0 c11923lU02 = (C11923lU0) this.f50875b.get();
                if (c11923lU02 != null) {
                    c11923lU02.setComposition(c13393uU0);
                    break;
                }
                break;
        }
    }
}
