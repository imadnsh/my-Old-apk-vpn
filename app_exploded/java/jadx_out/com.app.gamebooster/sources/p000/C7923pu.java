package p000;

import android.os.CancellationSignal;
import androidx.fragment.app.FragmentActivity;

/* renamed from: pu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7923pu {

    /* renamed from: a */
    public boolean f55170a;

    /* renamed from: b */
    public boolean f55171b;

    /* renamed from: c */
    public Object f55172c;

    /* renamed from: d */
    public Object f55173d;

    /* renamed from: a */
    public void m33439a() {
        synchronized (this) {
            try {
                if (this.f55170a) {
                    return;
                }
                this.f55170a = true;
                this.f55171b = true;
                C1531X5 c1531x5 = (C1531X5) this.f55172c;
                CancellationSignal cancellationSignal = (CancellationSignal) this.f55173d;
                if (c1531x5 != null) {
                    try {
                        Runnable runnable = (Runnable) c1531x5.f17393b;
                        AbstractC10481ce2 abstractC10481ce2 = (AbstractC10481ce2) c1531x5.f17394c;
                        Runnable runnable2 = (Runnable) c1531x5.f17395d;
                        if (runnable == null) {
                            abstractC10481ce2.cancel();
                            runnable2.run();
                        } else {
                            runnable.run();
                        }
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f55171b = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.cancel();
                }
                synchronized (this) {
                    this.f55171b = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public Object m33440b() {
        CancellationSignal cancellationSignal;
        synchronized (this) {
            try {
                if (((CancellationSignal) this.f55173d) == null) {
                    CancellationSignal cancellationSignal2 = new CancellationSignal();
                    this.f55173d = cancellationSignal2;
                    if (this.f55170a) {
                        cancellationSignal2.cancel();
                    }
                }
                cancellationSignal = (CancellationSignal) this.f55173d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cancellationSignal;
    }

    /* renamed from: c */
    public void m33441c() {
        C9741Ud1 onBackPressedDispatcher;
        C10116aN1 c10116aN1 = (C10116aN1) this.f55172c;
        if (this.f55170a || !this.f55171b) {
            return;
        }
        FragmentActivity activity = c10116aN1.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.m7369a(c10116aN1, (C8293vI) this.f55173d);
        }
        this.f55170a = true;
    }
}
