package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: eR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10777eR1 implements InterfaceC9978Yo0 {

    /* renamed from: a */
    public final LinkedHashMap f44093a;

    /* renamed from: eR1$a */
    public static final class C6496a {
        public /* synthetic */ C6496a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C6496a() {
        }
    }

    static {
        new C6496a(null);
    }

    public C10777eR1(List<? extends AbstractC10940fR1> list) {
        AbstractC10379bz0.m10865q(list, "registrations");
        this.f44093a = new LinkedHashMap();
        for (AbstractC10940fR1 abstractC10940fR1 : list) {
            for (Class cls : abstractC10940fR1.f44974a) {
                if (this.f44093a.containsKey(cls)) {
                    Object obj = this.f44093a.get(cls);
                    AbstractC10379bz0.m10862n(obj);
                    ((List) obj).add(abstractC10940fR1);
                } else {
                    this.f44093a.put(cls, Uv2.m7487V(abstractC10940fR1));
                }
            }
        }
    }

    @Override // p000.InterfaceC9978Yo0
    /* renamed from: a */
    public final Object mo3855a(Class cls) {
        AbstractC10379bz0.m10865q(cls, "c");
        Object m29112c = m29112c(cls);
        if (m29112c != null) {
            return m29112c;
        }
        throw new Exception(AbstractC9327Mm1.m4811r("Service ", " could not be instantiated", cls));
    }

    /* renamed from: b */
    public final ArrayList m29111b(Class cls) {
        ArrayList arrayList;
        AbstractC10379bz0.m10865q(cls, "c");
        synchronized (this.f44093a) {
            try {
                arrayList = new ArrayList();
                if (this.f44093a.containsKey(cls)) {
                    LinkedHashMap linkedHashMap = this.f44093a;
                    AbstractC10379bz0.m10862n(linkedHashMap);
                    Object obj = linkedHashMap.get(cls);
                    AbstractC10379bz0.m10862n(obj);
                    for (AbstractC10940fR1 abstractC10940fR1 : (List) obj) {
                        Object mo29427a = abstractC10940fR1.mo29427a(this);
                        if (mo29427a == null) {
                            throw new Exception("Could not instantiate service: " + abstractC10940fR1);
                        }
                        arrayList.add(mo29427a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final Object m29112c(Class cls) {
        Object mo29427a;
        AbstractC10940fR1 abstractC10940fR1;
        synchronized (this.f44093a) {
            List list = (List) this.f44093a.get(cls);
            mo29427a = (list == null || (abstractC10940fR1 = (AbstractC10940fR1) AbstractC8207tz.m34804Z0(list)) == null) ? null : abstractC10940fR1.mo29427a(this);
        }
        return mo29427a;
    }

    /* renamed from: d */
    public final boolean m29113d(Class cls) {
        boolean containsKey;
        AbstractC10379bz0.m10865q(cls, "c");
        synchronized (this.f44093a) {
            containsKey = this.f44093a.containsKey(cls);
        }
        return containsKey;
    }
}
