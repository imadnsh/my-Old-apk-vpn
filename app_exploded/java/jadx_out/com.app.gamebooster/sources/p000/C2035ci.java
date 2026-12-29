package p000;

/* renamed from: ci */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2035ci extends AbstractC1925b1 {

    /* renamed from: c */
    public int f22714c = -1;

    /* renamed from: d */
    public final /* synthetic */ C6450di f22715d;

    public C2035ci(C6450di c6450di) {
        this.f22715d = c6450di;
    }

    @Override // p000.AbstractC1925b1
    /* renamed from: a */
    public final void mo10531a() {
        int i;
        Object[] objArr;
        do {
            i = this.f22714c + 1;
            this.f22714c = i;
            objArr = this.f22715d.f43540a;
            if (i >= objArr.length) {
                break;
            }
        } while (objArr[i] == null);
        if (i >= objArr.length) {
            this.f21621a = 2;
            return;
        }
        Object obj = objArr[i];
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
        this.f21622b = obj;
        this.f21621a = 1;
    }
}
