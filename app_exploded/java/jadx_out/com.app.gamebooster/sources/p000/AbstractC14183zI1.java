package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: zI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC14183zI1 implements InterfaceC6726hw {

    /* renamed from: a */
    public final Function1 f61763a;

    /* renamed from: b */
    public final String f61764b;

    public AbstractC14183zI1(String str, Function1 function1) {
        this.f61763a = function1;
        this.f61764b = "must return ".concat(str);
    }

    @Override // p000.InterfaceC6726hw
    /* renamed from: a */
    public final String mo8636a(C12369oA0 c12369oA0) {
        return AbstractC9028Gz0.m2860R(this, c12369oA0);
    }

    @Override // p000.InterfaceC6726hw
    /* renamed from: b */
    public final boolean mo3887b(C12369oA0 c12369oA0) {
        return AbstractC10379bz0.m10859k(c12369oA0.f18718h, this.f61763a.invoke(AbstractC0557IR.m3544e(c12369oA0)));
    }

    @Override // p000.InterfaceC6726hw
    public final String getDescription() {
        return this.f61764b;
    }
}
