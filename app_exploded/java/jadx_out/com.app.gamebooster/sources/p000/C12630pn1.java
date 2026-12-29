package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: pn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12630pn1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f55077f;

    /* renamed from: g */
    public final /* synthetic */ String[] f55078g;

    /* renamed from: h */
    public final /* synthetic */ int[] f55079h;

    /* renamed from: i */
    public final /* synthetic */ C12301nn1 f55080i;

    /* renamed from: j */
    public final /* synthetic */ boolean f55081j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12630pn1(String[] strArr, int[] iArr, C12301nn1 c12301nn1, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f55078g = strArr;
        this.f55079h = iArr;
        this.f55080i = c12301nn1;
        this.f55081j = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12630pn1(this.f55078g, this.f55079h, this.f55080i, this.f55081j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12630pn1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Ti2 ti2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f55077f;
        boolean z2 = true;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f55077f = 1;
            if (FB1.m2152Y(500L, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        String[] strArr = this.f55078g;
        int length = strArr.length;
        C12301nn1 c12301nn1 = this.f55080i;
        boolean z3 = false;
        if (length == 0) {
            z = false;
        } else {
            String str = strArr[0];
            int[] iArr = this.f55079h;
            boolean z4 = iArr.length != 0 && iArr[0] == 0;
            if (z4) {
                int i2 = C12301nn1.f53446g;
                InterfaceC8790Co0 m32811a = c12301nn1.m32811a();
                String m35202m = AbstractC8323vk.m35202m("USER_RESOLVED_PERMISSION_", str);
                Boolean bool = Boolean.TRUE;
                C11987lr1 c11987lr1 = (C11987lr1) m32811a;
                c11987lr1.getClass();
                AbstractC10379bz0.m10865q(m35202m, "key");
                c11987lr1.m32329e(bool, "OneSignal", m35202m);
            } else {
                int i3 = C12301nn1.f53446g;
                if (((C14181zH1) c12301nn1.f53447a.getValue()).f61759b) {
                    String m35202m2 = AbstractC8323vk.m35202m("USER_RESOLVED_PERMISSION_", str);
                    boolean z5 = ((C14181zH1) c12301nn1.f53447a.getValue()).f61760c;
                    boolean z6 = this.f55081j;
                    if (!z5 || z6) {
                        InterfaceC8790Co0 m32811a2 = c12301nn1.m32811a();
                        String m35202m3 = AbstractC8323vk.m35202m("PROMPTED_PERMISSION_", str);
                        Boolean bool2 = Boolean.FALSE;
                        Boolean m32326b = ((C11987lr1) m32811a2).m32326b("OneSignal", m35202m3, bool2);
                        if (!(m32326b != null ? m32326b.booleanValue() : false) || z5 || z6) {
                            Boolean m32326b2 = ((C11987lr1) c12301nn1.m32811a()).m32326b("OneSignal", m35202m2, bool2);
                            if (m32326b2 != null) {
                                z2 = m32326b2.booleanValue();
                            }
                        } else {
                            InterfaceC8790Co0 m32811a3 = c12301nn1.m32811a();
                            Boolean bool3 = Boolean.TRUE;
                            C11987lr1 c11987lr12 = (C11987lr1) m32811a3;
                            c11987lr12.getClass();
                            AbstractC10379bz0.m10865q(m35202m2, "key");
                            c11987lr12.m32329e(bool3, "OneSignal", m35202m2);
                        }
                        z3 = z2;
                    } else {
                        InterfaceC8790Co0 m32811a4 = c12301nn1.m32811a();
                        Boolean bool4 = Boolean.TRUE;
                        C11987lr1 c11987lr13 = (C11987lr1) m32811a4;
                        c11987lr13.getClass();
                        AbstractC10379bz0.m10865q(m35202m2, "key");
                        c11987lr13.m32329e(bool4, "OneSignal", m35202m2);
                    }
                }
                z2 = false;
                z3 = z2;
            }
            InterfaceC8790Co0 m32811a5 = c12301nn1.m32811a();
            String m35202m4 = AbstractC8323vk.m35202m("PROMPTED_PERMISSION_", str);
            Boolean bool5 = Boolean.TRUE;
            C11987lr1 c11987lr14 = (C11987lr1) m32811a5;
            c11987lr14.getClass();
            AbstractC10379bz0.m10865q(m35202m4, "key");
            c11987lr14.m32329e(bool5, "OneSignal", m35202m4);
            z = z3;
            z3 = z4;
        }
        String str2 = c12301nn1.f53452f;
        C11037g02 c11037g02 = c12301nn1.f53449c;
        Ti2 ti22 = Ti2.f14964a;
        if (str2 != null) {
            C14181zH1 c14181zH1 = (C14181zH1) c12301nn1.f53447a.getValue();
            c14181zH1.getClass();
            InterfaceC9708To0 interfaceC9708To0 = (InterfaceC9708To0) c14181zH1.f61761d.get(str2);
            if (interfaceC9708To0 == null) {
                throw new RuntimeException("Missing handler for permissionRequestType: ".concat(str2));
            }
            if (z3) {
                interfaceC9708To0.mo7101a();
            } else {
                interfaceC9708To0.mo7102b(z);
            }
            ti2 = ti22;
        } else {
            ti2 = null;
        }
        if (ti2 == null) {
            PS0.m5635b("PermissionsViewModel: Cannot resolve callback because permissionRequestType is null. Ending permission flow.", null);
            Boolean bool6 = Boolean.TRUE;
            c11037g02.getClass();
            c11037g02.m29682k(null, bool6);
        }
        Boolean bool7 = Boolean.TRUE;
        c11037g02.getClass();
        c11037g02.m29682k(null, bool7);
        return ti22;
    }
}
