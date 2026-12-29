package p000;

import kotlinx.serialization.json.internal.JsonDecodingException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class QB0 {

    /* renamed from: a */
    public static final C12493ow0 f12289a = QF0.m5969a(C13488v12.f58779a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    /* renamed from: a */
    public static final AbstractC11723kC0 m5933a(Number number) {
        return number == null ? C10255bC0.INSTANCE : new YB0(number, false, null);
    }

    /* renamed from: b */
    public static final AbstractC11723kC0 m5934b(String str) {
        return str == null ? C10255bC0.INSTANCE : new YB0(str, true, null);
    }

    /* renamed from: c */
    public static final void m5935c(OB0 ob0, String str) {
        throw new IllegalArgumentException("Element " + IF1.f6249a.mo3768b(ob0.getClass()) + " is not a " + str);
    }

    /* renamed from: d */
    public static final int m5936d(AbstractC11723kC0 abstractC11723kC0) {
        AbstractC10379bz0.m10865q(abstractC11723kC0, "<this>");
        try {
            long m10911i = new C12836r12(abstractC11723kC0.mo8471a()).m10911i();
            if (-2147483648L <= m10911i && m10911i <= 2147483647L) {
                return (int) m10911i;
            }
            throw new NumberFormatException(abstractC11723kC0.mo8471a() + " is not an Int");
        } catch (JsonDecodingException e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    /* renamed from: e */
    public static final AbstractC11723kC0 m5937e(OB0 ob0) {
        AbstractC10379bz0.m10865q(ob0, "<this>");
        AbstractC11723kC0 abstractC11723kC0 = ob0 instanceof AbstractC11723kC0 ? (AbstractC11723kC0) ob0 : null;
        if (abstractC11723kC0 != null) {
            return abstractC11723kC0;
        }
        m5935c(ob0, "JsonPrimitive");
        throw null;
    }
}
