package p000;

/* renamed from: Lv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0800Lv extends C0864Mv {

    /* renamed from: a */
    public final Throwable f9024a;

    public C0800Lv(Throwable th) {
        this.f9024a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0800Lv) {
            return AbstractC10379bz0.m10859k(this.f9024a, ((C0800Lv) obj).f9024a);
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f9024a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // p000.C0864Mv
    public final String toString() {
        return "Closed(" + this.f9024a + ')';
    }
}
