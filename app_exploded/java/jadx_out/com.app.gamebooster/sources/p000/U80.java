package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U80 implements InterfaceC12571pQ1 {

    /* renamed from: a */
    public final InterfaceC12571pQ1 f15229a;

    /* renamed from: b */
    public final Function1 f15230b;

    /* renamed from: c */
    public final Function1 f15231c;

    public U80(InterfaceC12571pQ1 interfaceC12571pQ1, Function1 function1, Function1 function12) {
        AbstractC10379bz0.m10865q(interfaceC12571pQ1, "sequence");
        AbstractC10379bz0.m10865q(function1, "transformer");
        this.f15229a = interfaceC12571pQ1;
        this.f15230b = function1;
        this.f15231c = function12;
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        return new C0840MX(this);
    }
}
