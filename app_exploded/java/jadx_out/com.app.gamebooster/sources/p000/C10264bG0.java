package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: bG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10264bG0 implements InterfaceC10427cG0 {

    /* renamed from: a */
    public final InterfaceC13400uX1 f21726a;

    /* renamed from: b */
    public C10591dG0 f21727b;

    /* renamed from: c */
    public InterfaceC9624Sa0 f21728c;

    public C10264bG0(InterfaceC13400uX1 interfaceC13400uX1) {
        this.f21726a = interfaceC13400uX1;
    }

    /* renamed from: a */
    public final C10591dG0 m10634a() {
        C10591dG0 c10591dG0 = this.f21727b;
        if (c10591dG0 != null) {
            return c10591dG0;
        }
        AbstractC10379bz0.m10851d0("keyboardActions");
        throw null;
    }

    /* renamed from: b */
    public final boolean m10635b(int i) {
        Function1 function1;
        InterfaceC13400uX1 interfaceC13400uX1;
        if (i == 7) {
            function1 = m10634a().f43266a;
        } else if (i == 2) {
            function1 = m10634a().f43267b;
        } else if (i == 6) {
            function1 = m10634a().f43268c;
        } else if (i == 5) {
            function1 = m10634a().f43269d;
        } else if (i == 3) {
            function1 = m10634a().f43270e;
        } else if (i == 4) {
            function1 = m10634a().f43271f;
        } else {
            if (i != 1 && i != 0) {
                throw new IllegalStateException("invalid ImeAction");
            }
            function1 = null;
        }
        if (function1 != null) {
            function1.invoke(this);
            return true;
        }
        if (i == 6) {
            InterfaceC9624Sa0 interfaceC9624Sa0 = this.f21728c;
            if (interfaceC9624Sa0 != null) {
                ((C9786Va0) interfaceC9624Sa0).m7679g(1, true);
                return true;
            }
            AbstractC10379bz0.m10851d0("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (interfaceC13400uX1 = this.f21726a) == null) {
                return false;
            }
            ((C1028PQ) interfaceC13400uX1).m5618a();
            return true;
        }
        InterfaceC9624Sa0 interfaceC9624Sa02 = this.f21728c;
        if (interfaceC9624Sa02 != null) {
            ((C9786Va0) interfaceC9624Sa02).m7679g(2, true);
            return true;
        }
        AbstractC10379bz0.m10851d0("focusManager");
        throw null;
    }
}
