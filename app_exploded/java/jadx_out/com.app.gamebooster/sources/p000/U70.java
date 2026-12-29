package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U70 implements InterfaceC12571pQ1 {

    /* renamed from: a */
    public final InterfaceC12571pQ1 f15208a;

    /* renamed from: b */
    public final boolean f15209b;

    /* renamed from: c */
    public final Function1 f15210c;

    public U70(InterfaceC12571pQ1 interfaceC12571pQ1, boolean z, Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "predicate");
        this.f15208a = interfaceC12571pQ1;
        this.f15209b = z;
        this.f15210c = function1;
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        return new C0840MX(this);
    }
}
