package p000;

/* renamed from: Nv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0930Nv {

    /* renamed from: b */
    public static final C0864Mv f10535b = new C0864Mv();

    /* renamed from: a */
    public final Object f10536a;

    public /* synthetic */ C0930Nv(Object obj) {
        this.f10536a = obj;
    }

    /* renamed from: a */
    public static final Throwable m5060a(Object obj) {
        C0800Lv c0800Lv = obj instanceof C0800Lv ? (C0800Lv) obj : null;
        if (c0800Lv != null) {
            return c0800Lv.f9024a;
        }
        return null;
    }

    /* renamed from: b */
    public static final Object m5061b(Object obj) {
        if (obj instanceof C0864Mv) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0930Nv) {
            return AbstractC10379bz0.m10859k(this.f10536a, ((C0930Nv) obj).f10536a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f10536a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f10536a;
        if (obj instanceof C0800Lv) {
            return ((C0800Lv) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
