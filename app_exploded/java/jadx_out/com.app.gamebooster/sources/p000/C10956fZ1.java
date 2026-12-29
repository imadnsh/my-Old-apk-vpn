package p000;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: fZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10956fZ1 extends AbstractC11619jd1 {

    /* renamed from: b */
    public final /* synthetic */ int f45049b;

    /* renamed from: c */
    public final /* synthetic */ C11119gZ1 f45050c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C10956fZ1(p000.C11119gZ1 r1, int r2) {
        /*
            r0 = this;
            r0.f45049b = r2
            switch(r2) {
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.f45050c = r1
            r0.<init>(r2)
            return
        Ld:
            eZ1 r2 = p000.EnumC10793eZ1.f44234a
            r0.f45050c = r1
            r0.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10956fZ1.<init>(gZ1, int):void");
    }

    @Override // p000.AbstractC11619jd1
    /* renamed from: a */
    public final void mo29488a(InterfaceC12711qF0 interfaceC12711qF0, Object obj, Object obj2) {
        InterfaceC9283Lr1 m29797x7de63874;
        switch (this.f45049b) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                if (((Boolean) obj).booleanValue() == ((Boolean) obj2).booleanValue() || (m29797x7de63874 = this.f45050c.m29797x7de63874()) == null) {
                    return;
                }
                ((C9229Kr1) m29797x7de63874).m4201a();
                return;
            default:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                if (((EnumC10793eZ1) obj) != ((EnumC10793eZ1) obj2)) {
                    C11119gZ1 c11119gZ1 = this.f45050c;
                    C10466cZ1 c10466cZ1 = c11119gZ1.getStackHost$react_native_screens_release().get();
                    if (c10466cZ1 != null) {
                        FH0 fh0 = c10466cZ1.f22606c;
                        int ordinal = c11119gZ1.getActivityMode().ordinal();
                        if (ordinal == 0) {
                            fh0.getClass();
                            fh0.f4130b.add(new C13617vq1(c11119gZ1));
                            return;
                        } else {
                            if (ordinal != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            fh0.getClass();
                            fh0.f4129a.add(new C12162mv1(c11119gZ1));
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
