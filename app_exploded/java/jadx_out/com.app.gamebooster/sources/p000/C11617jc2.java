package p000;

import android.view.autofill.AutofillValue;
import kotlin.jvm.functions.Function1;

/* renamed from: jc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11617jc2 extends C0866Mx {

    /* renamed from: A */
    public Function1 f50146A;

    /* renamed from: B */
    public final KN1 f50147B;

    /* renamed from: z */
    public boolean f50148z;

    public C11617jc2(boolean z, InterfaceC13004s31 interfaceC13004s31, boolean z2, C12720qJ1 c12720qJ1, Function1 function1) {
        super(interfaceC13004s31, null, false, z2, null, c12720qJ1, new C11533j30(function1, z, 1));
        this.f50148z = z;
        this.f50146A = function1;
        this.f50147B = new KN1(this, 12);
    }

    @Override // p000.AbstractC7442j0
    /* renamed from: u0 */
    public final void mo31400u0(YP1 yp1) {
        EnumC11780kc2 enumC11780kc2 = this.f50148z ? EnumC11780kc2.f51024a : EnumC11780kc2.f51025b;
        InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
        XP1 xp1 = UP1.f15402J;
        InterfaceC12711qF0[] interfaceC12711qF0Arr2 = WP1.f16935a;
        InterfaceC12711qF0 interfaceC12711qF0 = interfaceC12711qF0Arr2[25];
        yp1.mo100a(xp1, enumC11780kc2);
        C1273T8 c1273t8 = C14046yV0.f61207r;
        XP1 xp12 = UP1.f15426r;
        InterfaceC12711qF0 interfaceC12711qF02 = interfaceC12711qF0Arr2[9];
        yp1.mo100a(xp12, c1273t8);
        C8483y9 c8483y9 = new C8483y9(AutofillValue.forToggle(this.f50148z));
        XP1 xp13 = UP1.f15427s;
        InterfaceC12711qF0 interfaceC12711qF03 = interfaceC12711qF0Arr2[10];
        yp1.mo100a(xp13, c8483y9);
        yp1.mo100a(JP1.f7112h, new C8543z2(null, new C11441iX1(yp1, 7)));
    }
}
