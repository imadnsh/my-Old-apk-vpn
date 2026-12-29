package p000;

import androidx.compose.material.ripple.RippleNode;
import java.util.LinkedHashMap;

/* renamed from: Ea */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0300Ea extends RippleNode implements InterfaceC11087gJ1 {

    /* renamed from: j */
    public C10924fJ1 f3491j;

    /* renamed from: k */
    public C11413iJ1 f3492k;

    @Override // p000.InterfaceC11087gJ1
    /* renamed from: W */
    public final void mo1532W() {
        this.f3492k = null;
        AbstractC10216az0.m10525u(this);
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        C10924fJ1 c10924fJ1 = this.f3491j;
        if (c10924fJ1 != null) {
            mo1532W();
            C11250hJ1 c11250hJ1 = c10924fJ1.f44890d;
            C11413iJ1 c11413iJ1 = (C11413iJ1) ((LinkedHashMap) c11250hJ1.f46215a).get(this);
            if (c11413iJ1 != null) {
                c11413iJ1.m30278c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c11250hJ1.f46215a;
                C11413iJ1 c11413iJ12 = (C11413iJ1) linkedHashMap.get(this);
                if (c11413iJ12 != null) {
                }
                linkedHashMap.remove(this);
                c10924fJ1.f44889c.add(c11413iJ1);
            }
        }
    }
}
