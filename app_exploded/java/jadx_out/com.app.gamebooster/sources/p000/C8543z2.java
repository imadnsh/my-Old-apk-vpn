package p000;

/* renamed from: z2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8543z2 {

    /* renamed from: a */
    public final String f61602a;

    /* renamed from: b */
    public final InterfaceC8986Ge0 f61603b;

    public C8543z2(String str, InterfaceC8986Ge0 interfaceC8986Ge0) {
        this.f61602a = str;
        this.f61603b = interfaceC8986Ge0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8543z2)) {
            return false;
        }
        C8543z2 c8543z2 = (C8543z2) obj;
        return AbstractC10379bz0.m10859k(this.f61602a, c8543z2.f61602a) && AbstractC10379bz0.m10859k(this.f61603b, c8543z2.f61603b);
    }

    public final int hashCode() {
        String str = this.f61602a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC8986Ge0 interfaceC8986Ge0 = this.f61603b;
        return hashCode + (interfaceC8986Ge0 != null ? interfaceC8986Ge0.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f61602a + ", action=" + this.f61603b + ')';
    }
}
