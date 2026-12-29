package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: gR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11103gR1 extends AbstractC10940fR1 {

    /* renamed from: b */
    public final Function1 f45598b;

    /* renamed from: c */
    public Object f45599c;

    public C11103gR1(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "create");
        this.f45598b = function1;
    }

    @Override // p000.AbstractC10940fR1
    /* renamed from: a */
    public final Object mo29427a(C10777eR1 c10777eR1) {
        Object obj = this.f45599c;
        if (obj != null) {
            return obj;
        }
        Object invoke = this.f45598b.invoke(c10777eR1);
        this.f45599c = invoke;
        return invoke;
    }
}
