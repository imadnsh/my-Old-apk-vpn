package p000;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;

/* renamed from: hc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11289hc0 {

    /* renamed from: a */
    public final int f46402a;

    public final boolean equals(Object obj) {
        if (obj instanceof C11289hc0) {
            return this.f46402a == ((C11289hc0) obj).f46402a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f46402a);
    }

    public final String toString() {
        int i = this.f46402a;
        return i == 0 ? ReactProgressBarViewManager.DEFAULT_STYLE : i == 1 ? "Italic" : "Invalid";
    }
}
