package p000;

import android.view.KeyEvent;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OF0 {

    /* renamed from: a */
    public final KeyEvent f10742a;

    public /* synthetic */ OF0(KeyEvent keyEvent) {
        this.f10742a = keyEvent;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof OF0) {
            return AbstractC10379bz0.m10859k(this.f10742a, ((OF0) obj).f10742a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10742a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f10742a + ')';
    }
}
