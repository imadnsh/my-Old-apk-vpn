package p000;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: l10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11853l10 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f51319i;

    /* renamed from: j */
    public final /* synthetic */ C12179n10 f51320j;

    /* renamed from: k */
    public final /* synthetic */ long f51321k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11853l10(C12179n10 c12179n10, long j, int i) {
        super(1);
        this.f51319i = i;
        this.f51320j = c12179n10;
        this.f51321k = j;
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [EI0, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v15, types: [EI0, kotlin.jvm.functions.Function1] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        Function1 function12;
        long j;
        int ordinal;
        switch (this.f51319i) {
            case 0:
                int ordinal2 = ((EnumC10549d10) obj).ordinal();
                C12179n10 c12179n10 = this.f51320j;
                long j2 = this.f51321k;
                if (ordinal2 == 0) {
                    C8068rv c8068rv = c12179n10.f52867f.f53705a.f44280c;
                    if (c8068rv != null && (function1 = c8068rv.f56548b) != null) {
                        j2 = ((C9024Gx0) function1.invoke(new C9024Gx0(j2))).f5379a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    C8068rv c8068rv2 = c12179n10.f52868g.f11322a.f44280c;
                    if (c8068rv2 != null && (function12 = c8068rv2.f56548b) != null) {
                        j2 = ((C9024Gx0) function12.invoke(new C9024Gx0(j2))).f5379a;
                    }
                }
                return new C9024Gx0(j2);
            case 1:
                EnumC10549d10 enumC10549d10 = (EnumC10549d10) obj;
                C12179n10 c12179n102 = this.f51320j;
                if (c12179n102.f52872k != null && c12179n102.m32570t0() != null && !AbstractC10379bz0.m10859k(c12179n102.f52872k, c12179n102.m32570t0()) && (ordinal = enumC10549d10.ordinal()) != 0 && ordinal != 1) {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    C8068rv c8068rv3 = c12179n102.f52868g.f11322a.f44280c;
                    if (c8068rv3 != null) {
                        Function1 function13 = c8068rv3.f56548b;
                        long j3 = this.f51321k;
                        long j4 = ((C9024Gx0) function13.invoke(new C9024Gx0(j3))).f5379a;
                        InterfaceC7869p7 m32570t0 = c12179n102.m32570t0();
                        AbstractC10379bz0.m10862n(m32570t0);
                        EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
                        long mo312a = m32570t0.mo312a(j3, j4, enumC10270bJ0);
                        InterfaceC7869p7 interfaceC7869p7 = c12179n102.f52872k;
                        AbstractC10379bz0.m10862n(interfaceC7869p7);
                        j = C14125yx0.m36233b(mo312a, interfaceC7869p7.mo312a(j3, j4, enumC10270bJ0));
                        return new C14125yx0(j);
                    }
                }
                j = 0;
                return new C14125yx0(j);
            default:
                EnumC10549d10 enumC10549d102 = (EnumC10549d10) obj;
                C12179n10 c12179n103 = this.f51320j;
                OV1 ov1 = c12179n103.f52867f.f53705a.f44279b;
                long j5 = this.f51321k;
                long j6 = 0;
                long j7 = ov1 != null ? ((C14125yx0) ov1.f10920a.invoke(new C9024Gx0(j5))).f61522a : 0L;
                OV1 ov12 = c12179n103.f52868g.f11322a.f44279b;
                long j8 = ov12 != null ? ((C14125yx0) ov12.f10920a.invoke(new C9024Gx0(j5))).f61522a : 0L;
                int ordinal3 = enumC10549d102.ordinal();
                if (ordinal3 == 0) {
                    j6 = j7;
                } else if (ordinal3 != 1) {
                    if (ordinal3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    j6 = j8;
                }
                return new C14125yx0(j6);
        }
    }
}
