package p000;

/* renamed from: Bq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0120Bq extends AbstractC11039g11 {

    /* renamed from: a */
    public InterfaceC8462xq f1312a;

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        InterfaceC8462xq interfaceC8462xq = this.f1312a;
        if (interfaceC8462xq instanceof C0056Aq) {
            AbstractC10379bz0.m10863o(interfaceC8462xq, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((C0056Aq) interfaceC8462xq).f529a.m8115k(this);
        }
        if (interfaceC8462xq instanceof C0056Aq) {
            ((C0056Aq) interfaceC8462xq).f529a.m8107b(this);
        }
        this.f1312a = interfaceC8462xq;
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        InterfaceC8462xq interfaceC8462xq = this.f1312a;
        if (interfaceC8462xq instanceof C0056Aq) {
            AbstractC10379bz0.m10863o(interfaceC8462xq, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((C0056Aq) interfaceC8462xq).f529a.m8115k(this);
        }
    }
}
