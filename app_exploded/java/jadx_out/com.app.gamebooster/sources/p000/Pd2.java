package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Pd2 implements InterfaceC12571pQ1 {

    /* renamed from: a */
    public final InterfaceC12571pQ1 f11726a;

    /* renamed from: b */
    public final Function1 f11727b;

    public Pd2(InterfaceC12571pQ1 interfaceC12571pQ1, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC12571pQ1, "sequence");
        AbstractC10379bz0.m10865q(function1, "transformer");
        this.f11726a = interfaceC12571pQ1;
        this.f11727b = function1;
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        return new Od2(this);
    }
}
