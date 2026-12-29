package p000;

import android.content.Context;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: bj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10332bj1 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C11637jj1 f21976f;

    /* renamed from: g */
    public final /* synthetic */ Context f21977g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10332bj1(InterfaceC8489yF interfaceC8489yF, C11637jj1 c11637jj1, Context context) {
        super(1, interfaceC8489yF);
        this.f21976f = c11637jj1;
        this.f21977g = context;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10332bj1(interfaceC8489yF, this.f21976f, this.f21977g);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C10332bj1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C11637jj1 c11637jj1 = this.f21976f;
        C1181Rh c1181Rh = c11637jj1.f50293k;
        C9911Xh1 c9911Xh1 = (C9911Xh1) c11637jj1.f50284b.getValue();
        EnumC12693q81 enumC12693q81 = c9911Xh1.f17899j.f59598b;
        EnumC12693q81 enumC12693q812 = EnumC12693q81.f55327a;
        int i = 2131951932;
        Context context = this.f21977g;
        if (enumC12693q81 == enumC12693q812) {
            EnumC8288vD enumC8288vD = EnumC8288vD.f58901a;
            if (c1181Rh.f13290c == 6) {
                c1181Rh.removeFirst();
            }
            c1181Rh.addLast(enumC8288vD);
            List m34825u1 = AbstractC8207tz.m34825u1(c1181Rh);
            AbstractC10379bz0.m10865q(context, "context");
            return new C13596vj1(2131231110, 2131099885, null, null, context.getString(2131951932), m34825u1, 2131099885, 12);
        }
        C9923Xn1 c9923Xn1 = c9911Xh1.f17898i;
        EnumC8288vD m33283k = AbstractC12586pY0.m33283k(c9923Xn1.f17993a, c9923Xn1.f17994b);
        if (c1181Rh.f13290c == 6) {
            c1181Rh.removeFirst();
        }
        c1181Rh.addLast(m33283k);
        List m34825u12 = AbstractC8207tz.m34825u1(c1181Rh);
        AbstractC10379bz0.m10865q(context, "context");
        int ordinal = m33283k.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                i = 2131951702;
            } else if (ordinal == 2) {
                i = 2131952138;
            } else if (ordinal == 3) {
                i = 2131951891;
            } else {
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i = 2131951814;
            }
        }
        return new C13596vj1(2131231124, null, null, context.getString(2131951790), context.getString(i), m34825u12, 2131099884, 6);
    }
}
