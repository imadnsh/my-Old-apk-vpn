package p000;

import java.util.Iterator;
import java.util.List;

/* renamed from: dg2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10651dg2 extends AbstractC6515ej {

    /* renamed from: b */
    public static final C11250hJ1 f43522b = new C11250hJ1(5);

    /* renamed from: c */
    public static final C10651dg2 f43523c = new C10651dg2(C12994s00.f56619a);

    public C10651dg2(List list) {
        this.f44338a = C11850l00.f51300a;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1565Xd c1565Xd = (C1565Xd) it.next();
            c1565Xd.getClass();
            String mo8167h = IF1.f6249a.mo3768b(C1565Xd.class).mo8167h();
            AbstractC10379bz0.m10862n(mo8167h);
            int m30028h = f43522b.m30028h(mo8167h);
            int mo9311a = this.f44338a.mo9311a();
            if (mo9311a != 0) {
                if (mo9311a == 1) {
                    AbstractC1773ai abstractC1773ai = this.f44338a;
                    try {
                        AbstractC10379bz0.m10863o(abstractC1773ai, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                        C12603pe1 c12603pe1 = (C12603pe1) abstractC1773ai;
                        int i = c12603pe1.f54952b;
                        if (i == m30028h) {
                            this.f44338a = new C12603pe1(m30028h, c1565Xd);
                        } else {
                            C6450di c6450di = new C6450di();
                            c6450di.f43540a = new Object[20];
                            c6450di.f43541b = 0;
                            c6450di.mo9312b(i, c12603pe1.f54951a);
                            this.f44338a = c6450di;
                        }
                    } catch (ClassCastException e) {
                        throw new IllegalStateException(AbstractC6515ej.m29181a(abstractC1773ai, 1, "OneElementArrayMap"), e);
                    }
                }
                this.f44338a.mo9312b(m30028h, c1565Xd);
            } else {
                AbstractC1773ai abstractC1773ai2 = this.f44338a;
                if (!(abstractC1773ai2 instanceof C11850l00)) {
                    throw new IllegalStateException(AbstractC6515ej.m29181a(abstractC1773ai2, 0, "EmptyArrayMap"));
                }
                this.f44338a = new C12603pe1(m30028h, c1565Xd);
            }
        }
    }
}
