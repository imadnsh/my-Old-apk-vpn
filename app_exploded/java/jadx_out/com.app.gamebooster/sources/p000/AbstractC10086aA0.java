package p000;

import kotlin.Pair;

/* renamed from: aA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC10086aA0 {

    /* renamed from: a */
    public static final C12352o41 f19867a = C12352o41.m32908e("message");

    /* renamed from: b */
    public static final C12352o41 f19868b = C12352o41.m32908e("allowedTargets");

    /* renamed from: c */
    public static final C12352o41 f19869c = C12352o41.m32908e("value");

    /* renamed from: d */
    public static final Object f19870d = AbstractC10949fW0.m29437j0(new Pair(FZ1.f4365t, KC0.f7771c), new Pair(FZ1.f4368w, KC0.f7772d), new Pair(FZ1.f4369x, KC0.f7774f));

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static InterfaceC8795Cq1 m9230a(C9576Rc0 c9576Rc0, InterfaceC10249bA0 interfaceC10249bA0, C1320Ts c1320Ts) {
        C10590dF1 mo132a;
        AbstractC10379bz0.m10865q(c9576Rc0, "kotlinName");
        AbstractC10379bz0.m10865q(interfaceC10249bA0, "annotationOwner");
        AbstractC10379bz0.m10865q(c1320Ts, "c");
        if (c9576Rc0.equals(FZ1.f4358m)) {
            C9576Rc0 c9576Rc02 = KC0.f7773e;
            AbstractC10379bz0.m10864p(c9576Rc02, "DEPRECATED_ANNOTATION");
            C10590dF1 mo132a2 = interfaceC10249bA0.mo132a(c9576Rc02);
            if (mo132a2 != null) {
                return new C11554jA0(mo132a2, c1320Ts);
            }
        }
        C9576Rc0 c9576Rc03 = (C9576Rc0) f19870d.get(c9576Rc0);
        if (c9576Rc03 == null || (mo132a = interfaceC10249bA0.mo132a(c9576Rc03)) == null) {
            return null;
        }
        return m9231b(c1320Ts, mo132a, false);
    }

    /* renamed from: b */
    public static InterfaceC8795Cq1 m9231b(C1320Ts c1320Ts, C10590dF1 c10590dF1, boolean z) {
        AbstractC10379bz0.m10865q(c10590dF1, "annotation");
        AbstractC10379bz0.m10865q(c1320Ts, "c");
        C7576kx m11011a = AbstractC10426cF1.m11011a(AbstractC13019s81.m34065H(AbstractC13019s81.m34059B(c10590dF1.f43258a)));
        C9576Rc0 c9576Rc0 = KC0.f7771c;
        AbstractC10379bz0.m10864p(c9576Rc0, "TARGET_ANNOTATION");
        if (m11011a.equals(C10987fk0.m29592t0(c9576Rc0))) {
            return new FA0(c10590dF1, c1320Ts);
        }
        C9576Rc0 c9576Rc02 = KC0.f7772d;
        AbstractC10379bz0.m10864p(c9576Rc02, "RETENTION_ANNOTATION");
        if (m11011a.equals(C10987fk0.m29592t0(c9576Rc02))) {
            return new C13187tA0(c10590dF1, c1320Ts);
        }
        C9576Rc0 c9576Rc03 = KC0.f7774f;
        AbstractC10379bz0.m10864p(c9576Rc03, "DOCUMENTED_ANNOTATION");
        if (m11011a.equals(C10987fk0.m29592t0(c9576Rc03))) {
            return new C10054Zz0(c1320Ts, c10590dF1, FZ1.f4369x);
        }
        C9576Rc0 c9576Rc04 = KC0.f7773e;
        AbstractC10379bz0.m10864p(c9576Rc04, "DEPRECATED_ANNOTATION");
        if (m11011a.equals(C10987fk0.m29592t0(c9576Rc04))) {
            return null;
        }
        return new RK0(c1320Ts, c10590dF1, z);
    }
}
