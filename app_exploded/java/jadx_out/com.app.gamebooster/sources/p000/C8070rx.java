package p000;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: rx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8070rx {

    /* renamed from: a */
    public final String f56564a;

    /* renamed from: b */
    public List f56565b;

    /* renamed from: c */
    public final ArrayList f56566c;

    /* renamed from: d */
    public final HashSet f56567d;

    /* renamed from: e */
    public final ArrayList f56568e;

    /* renamed from: f */
    public final ArrayList f56569f;

    /* renamed from: g */
    public final ArrayList f56570g;

    public C8070rx(String str) {
        AbstractC10379bz0.m10865q(str, "serialName");
        this.f56564a = str;
        this.f56565b = C12994s00.f56619a;
        this.f56566c = new ArrayList();
        this.f56567d = new HashSet();
        this.f56568e = new ArrayList();
        this.f56569f = new ArrayList();
        this.f56570g = new ArrayList();
    }

    /* renamed from: a */
    public static void m34027a(C8070rx c8070rx, String str, AQ1 aq1) {
        c8070rx.getClass();
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        if (!c8070rx.f56567d.add(str)) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Element with name '", str, "' is already registered in ");
            m4597n.append(c8070rx.f56564a);
            throw new IllegalArgumentException(m4597n.toString().toString());
        }
        c8070rx.f56566c.add(str);
        c8070rx.f56568e.add(aq1);
        c8070rx.f56569f.add(C12994s00.f56619a);
        c8070rx.f56570g.add(false);
    }
}
