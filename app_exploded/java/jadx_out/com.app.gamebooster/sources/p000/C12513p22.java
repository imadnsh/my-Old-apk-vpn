package p000;

/* renamed from: p22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12513p22 extends C12577pT1 implements InterfaceC10711e02 {
    @Override // p000.InterfaceC10711e02
    public final Object getValue() {
        Integer valueOf;
        synchronized (this) {
            Object[] objArr = this.f54836h;
            AbstractC10379bz0.m10862n(objArr);
            valueOf = Integer.valueOf(((Number) objArr[((int) ((this.f54837i + ((int) ((m33240o() + this.f54839k) - this.f54837i))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return valueOf;
    }

    /* renamed from: v */
    public final void m33130v(int i) {
        synchronized (this) {
            Object[] objArr = this.f54836h;
            AbstractC10379bz0.m10862n(objArr);
            mo6630b(Integer.valueOf(((Number) objArr[((int) ((this.f54837i + ((int) ((m33240o() + this.f54839k) - this.f54837i))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
