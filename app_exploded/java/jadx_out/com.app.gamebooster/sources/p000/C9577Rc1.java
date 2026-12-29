package p000;

import java.util.Arrays;
import java.util.LinkedHashMap;

/* renamed from: Rc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9577Rc1 {

    /* renamed from: a */
    public final InterfaceC13254te0 f13239a;

    /* renamed from: b */
    public final LinkedHashMap f13240b;

    /* renamed from: c */
    public final LinkedHashMap f13241c;

    /* renamed from: d */
    public final C13316ty2 f13242d;

    /* renamed from: e */
    public final LinkedHashMap f13243e;

    /* renamed from: f */
    public final LinkedHashMap f13244f;

    public C9577Rc1(InterfaceC13254te0 interfaceC13254te0, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, C13316ty2 c13316ty2, LinkedHashMap linkedHashMap3, LinkedHashMap linkedHashMap4) {
        this.f13239a = interfaceC13254te0;
        this.f13240b = linkedHashMap;
        this.f13241c = linkedHashMap2;
        this.f13242d = c13316ty2;
        this.f13243e = linkedHashMap3;
        this.f13244f = linkedHashMap4;
    }

    /* renamed from: a */
    public final C1737aD m6441a() {
        return new C1737aD(this.f13240b.values().iterator(), this.f13241c.values().iterator());
    }

    /* renamed from: b */
    public final C9577Rc1 m6442b(C9577Rc1 c9577Rc1) {
        if (c9577Rc1 == null) {
            return this;
        }
        C1401V9 c1401v9 = new C1401V9(24, this, c9577Rc1);
        LinkedHashMap m29441n0 = AbstractC10949fW0.m29441n0(this.f13240b, c9577Rc1.f13240b);
        LinkedHashMap m29441n02 = AbstractC10949fW0.m29441n0(this.f13241c, c9577Rc1.f13241c);
        C13316ty2 c13316ty2 = this.f13242d;
        if (c13316ty2 != null) {
            C13316ty2 c13316ty22 = c9577Rc1.f13242d;
            if (c13316ty22 != null) {
                String[] strArr = (String[]) c13316ty2.f58126a;
                String[] strArr2 = (String[]) c13316ty22.f58126a;
                AbstractC10379bz0.m10865q(strArr, "<this>");
                AbstractC10379bz0.m10865q(strArr2, "elements");
                int length = strArr.length;
                int length2 = strArr2.length;
                Object[] copyOf = Arrays.copyOf(strArr, length + length2);
                System.arraycopy(strArr2, 0, copyOf, length, length2);
                AbstractC10379bz0.m10862n(copyOf);
                c13316ty2 = new C13316ty2((String[]) copyOf);
            }
        } else {
            c13316ty2 = null;
        }
        return new C9577Rc1(c1401v9, m29441n0, m29441n02, c13316ty2, AbstractC10949fW0.m29441n0(this.f13243e, c9577Rc1.f13243e), AbstractC10949fW0.m29441n0(this.f13244f, c9577Rc1.f13244f));
    }
}
