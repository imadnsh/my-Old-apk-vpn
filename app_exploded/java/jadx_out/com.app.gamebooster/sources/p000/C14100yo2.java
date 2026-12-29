package p000;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* renamed from: yo2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14100yo2 extends Bo2 {

    /* renamed from: a */
    public final /* synthetic */ int f61428a;

    /* renamed from: b */
    public final Object f61429b;

    public /* synthetic */ C14100yo2(int i, Go2 go2) {
        this.f61428a = i;
        this.f61429b = go2;
    }

    @Override // p000.Bo2
    public void onPageScrollStateChanged(int i) {
        switch (this.f61428a) {
            case 0:
                if (i == 0) {
                    ((Go2) this.f61429b).m2795d();
                    return;
                }
                return;
            case 1:
            default:
                super.onPageScrollStateChanged(i);
                return;
            case 2:
                try {
                    Iterator it = ((ArrayList) this.f61429b).iterator();
                    while (it.hasNext()) {
                        ((Bo2) it.next()).onPageScrollStateChanged(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
        }
    }

    @Override // p000.Bo2
    public void onPageScrolled(int i, float f, int i2) {
        switch (this.f61428a) {
            case 2:
                try {
                    Iterator it = ((ArrayList) this.f61429b).iterator();
                    while (it.hasNext()) {
                        ((Bo2) it.next()).onPageScrolled(i, f, i2);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                super.onPageScrolled(i, f, i2);
                return;
        }
    }

    @Override // p000.Bo2
    public final void onPageSelected(int i) {
        switch (this.f61428a) {
            case 0:
                Go2 go2 = (Go2) this.f61429b;
                if (go2.f5262d != i) {
                    go2.f5262d = i;
                    go2.f5278t.m6395s();
                    return;
                }
                return;
            case 1:
                Go2 go22 = (Go2) this.f61429b;
                go22.clearFocus();
                if (go22.hasFocus()) {
                    go22.f5268j.requestFocus(2);
                    return;
                }
                return;
            default:
                try {
                    Iterator it = ((ArrayList) this.f61429b).iterator();
                    while (it.hasNext()) {
                        ((Bo2) it.next()).onPageSelected(i);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
        }
    }

    public C14100yo2() {
        this.f61428a = 2;
        this.f61429b = new ArrayList(3);
    }
}
