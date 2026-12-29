package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: aR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1751aR implements InterfaceC12571pQ1 {

    /* renamed from: a */
    public final CharSequence f20049a;

    /* renamed from: b */
    public final int f20050b;

    /* renamed from: c */
    public final Function2 f20051c;

    public C1751aR(CharSequence charSequence, int i, Function2 function2) {
        AbstractC10379bz0.m10865q(charSequence, "input");
        this.f20049a = charSequence;
        this.f20050b = i;
        this.f20051c = function2;
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        return new C1684ZQ(this);
    }
}
