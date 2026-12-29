package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class OL1 implements KL1 {

    /* renamed from: a */
    public final /* synthetic */ Function2 f10858a;

    /* renamed from: b */
    public final /* synthetic */ Function1 f10859b;

    public OL1(Function2 function2, Function1 function1) {
        this.f10858a = function2;
        this.f10859b = function1;
    }

    @Override // p000.KL1
    /* renamed from: d */
    public final Object mo4111d(LL1 ll1, Object obj) {
        return this.f10858a.invoke(ll1, obj);
    }

    @Override // p000.KL1
    /* renamed from: e */
    public final Object mo4112e(Object obj) {
        return this.f10859b.invoke(obj);
    }
}
