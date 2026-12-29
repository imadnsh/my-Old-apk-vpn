package p000;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* renamed from: Ud1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9741Ud1 {

    /* renamed from: a */
    public final Runnable f15600a;

    /* renamed from: b */
    public final C1181Rh f15601b = new C1181Rh();

    /* renamed from: c */
    public AbstractC9309Md1 f15602c;

    /* renamed from: d */
    public final OnBackInvokedCallback f15603d;

    /* renamed from: e */
    public OnBackInvokedDispatcher f15604e;

    /* renamed from: f */
    public boolean f15605f;

    /* renamed from: g */
    public boolean f15606g;

    public C9741Ud1(Runnable runnable) {
        OnBackInvokedCallback m5657a;
        this.f15600a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                m5657a = C9579Rd1.f13266a.m6450a(new C9363Nd1(this, 0), new C9363Nd1(this, 1), new C9417Od1(this, 0), new C9417Od1(this, 1));
            } else {
                m5657a = C9471Pd1.f11725a.m5657a(new C9417Od1(this, 2));
            }
            this.f15603d = m5657a;
        }
    }

    /* renamed from: a */
    public final void m7369a(XN0 xn0, AbstractC9309Md1 abstractC9309Md1) {
        AbstractC10379bz0.m10865q(abstractC9309Md1, "onBackPressedCallback");
        HN0 lifecycle = xn0.getLifecycle();
        if (((ZN0) lifecycle).f19234d == FN0.f4188a) {
            return;
        }
        abstractC9309Md1.addCancellable(new C9633Sd1(this, lifecycle, abstractC9309Md1));
        m7374f();
        abstractC9309Md1.setEnabledChangedCallback$activity_release(new C7870p8(0, this, C9741Ud1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 7));
    }

    /* renamed from: b */
    public final C9687Td1 m7370b(AbstractC9309Md1 abstractC9309Md1) {
        AbstractC10379bz0.m10865q(abstractC9309Md1, "onBackPressedCallback");
        this.f15601b.addLast(abstractC9309Md1);
        C9687Td1 c9687Td1 = new C9687Td1(this, abstractC9309Md1);
        abstractC9309Md1.addCancellable(c9687Td1);
        m7374f();
        abstractC9309Md1.setEnabledChangedCallback$activity_release(new C7870p8(0, this, C9741Ud1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 8));
        return c9687Td1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* renamed from: c */
    public final void m7371c() {
        AbstractC9309Md1 abstractC9309Md1;
        AbstractC9309Md1 abstractC9309Md12 = this.f15602c;
        if (abstractC9309Md12 == null) {
            C1181Rh c1181Rh = this.f15601b;
            ListIterator listIterator = c1181Rh.listIterator(c1181Rh.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC9309Md1 = 0;
                    break;
                } else {
                    abstractC9309Md1 = listIterator.previous();
                    if (((AbstractC9309Md1) abstractC9309Md1).isEnabled()) {
                        break;
                    }
                }
            }
            abstractC9309Md12 = abstractC9309Md1;
        }
        this.f15602c = null;
        if (abstractC9309Md12 != null) {
            abstractC9309Md12.handleOnBackCancelled();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* renamed from: d */
    public final void m7372d() {
        AbstractC9309Md1 abstractC9309Md1;
        AbstractC9309Md1 abstractC9309Md12 = this.f15602c;
        if (abstractC9309Md12 == null) {
            C1181Rh c1181Rh = this.f15601b;
            ListIterator listIterator = c1181Rh.listIterator(c1181Rh.mo1984a());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC9309Md1 = 0;
                    break;
                } else {
                    abstractC9309Md1 = listIterator.previous();
                    if (((AbstractC9309Md1) abstractC9309Md1).isEnabled()) {
                        break;
                    }
                }
            }
            abstractC9309Md12 = abstractC9309Md1;
        }
        this.f15602c = null;
        if (abstractC9309Md12 != null) {
            abstractC9309Md12.handleOnBackPressed();
        } else {
            this.f15600a.run();
        }
    }

    /* renamed from: e */
    public final void m7373e(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f15604e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f15603d) == null) {
            return;
        }
        C9471Pd1 c9471Pd1 = C9471Pd1.f11725a;
        if (z && !this.f15605f) {
            c9471Pd1.m5658b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f15605f = true;
        } else {
            if (z || !this.f15605f) {
                return;
            }
            c9471Pd1.m5659c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f15605f = false;
        }
    }

    /* renamed from: f */
    public final void m7374f() {
        boolean z = this.f15606g;
        boolean z2 = false;
        C1181Rh c1181Rh = this.f15601b;
        if (c1181Rh == null || !c1181Rh.isEmpty()) {
            Iterator<E> it = c1181Rh.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((AbstractC9309Md1) it.next()).isEnabled()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.f15606g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        m7373e(z2);
    }
}
