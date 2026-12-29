package p000;

/* renamed from: fG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10917fG0 {

    /* renamed from: a */
    public boolean f44847a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10917fG0)) {
            return false;
        }
        C10917fG0 c10917fG0 = (C10917fG0) obj;
        c10917fG0.getClass();
        return this.f44847a == c10917fG0.f44847a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f44847a) + GD0.m2519a(1, GD0.m2519a(8, Integer.hashCode(519) * 31, 31), 31);
    }

    public final String toString() {
        return "KeyboardAnimationCallbackConfig(persistentInsetTypes=519, deferredInsetTypes=8, dispatchMode=1, hasTranslucentNavigationBar=" + this.f44847a + ")";
    }
}
