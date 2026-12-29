package p000;

import android.database.Observable;

/* renamed from: sE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13036sE1 extends Observable {
    /* renamed from: a */
    public final boolean m34203a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    /* renamed from: b */
    public final void m34204b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC13199tE1) ((Observable) this).mObservers.get(size)).onChanged();
        }
    }

    /* renamed from: c */
    public final void m34205c(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC13199tE1) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i, i2, 1);
        }
    }

    /* renamed from: d */
    public final void m34206d(int i, int i2, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC13199tE1) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i, i2, obj);
        }
    }

    /* renamed from: e */
    public final void m34207e(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC13199tE1) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i, i2);
        }
    }

    /* renamed from: f */
    public final void m34208f(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC13199tE1) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i, i2);
        }
    }

    /* renamed from: g */
    public final void m34209g() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            ((AbstractC13199tE1) ((Observable) this).mObservers.get(size)).onStateRestorationPolicyChanged();
        }
    }
}
