package p000;

import android.app.Activity;
import java.util.Arrays;
import kotlin.jvm.functions.Function2;

/* renamed from: hs2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11339hs2 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Vr2 f46638f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11339hs2(Vr2 vr2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46638f = vr2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11339hs2(this.f46638f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C11339hs2 c11339hs2 = (C11339hs2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c11339hs2.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Ti2 ti2 = Ti2.f14964a;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9253Lc1 c9253Lc1 = this.f46638f.f16526h;
        if (c9253Lc1 == null) {
            return ti2;
        }
        C11493ip2 c11493ip2 = C11493ip2.f49568a;
        Activity activity = this.f46638f.f16520b;
        c11493ip2.getClass();
        int[] m31335b = C11493ip2.m31335b(activity);
        c9253Lc1.evaluateJavascript(String.format("setSafeAreaInsets(%s)", Arrays.copyOf(new Object[]{String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", Arrays.copyOf(new Object[]{new Integer(m31335b[0]), new Integer(m31335b[1]), new Integer(m31335b[2]), new Integer(m31335b[3])}, 4))}, 1)), null);
        return ti2;
    }
}
