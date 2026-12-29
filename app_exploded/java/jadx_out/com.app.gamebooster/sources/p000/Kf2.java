package p000;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Kf2 extends AbstractC12607pf2 {
    /* renamed from: a */
    public static PB0 m4158a(C12541pC0 c12541pC0, EnumC13193tC0 enumC13193tC0) {
        int ordinal = enumC13193tC0.ordinal();
        if (ordinal == 5) {
            return new C11886lC0(c12541pC0.nextString());
        }
        if (ordinal == 6) {
            return new C11886lC0(new C11088gK0(c12541pC0.nextString()));
        }
        if (ordinal == 7) {
            return new C11886lC0(Boolean.valueOf(c12541pC0.nextBoolean()));
        }
        if (ordinal == 8) {
            c12541pC0.nextNull();
            return C10418cC0.f22312a;
        }
        throw new IllegalStateException("Unexpected token: " + enumC13193tC0);
    }

    /* renamed from: b */
    public static void m4159b(HC0 hc0, PB0 pb0) {
        if (pb0 == null || (pb0 instanceof C10418cC0)) {
            hc0.mo1836i();
            return;
        }
        if (pb0 instanceof C11886lC0) {
            C11886lC0 m5558k = pb0.m5558k();
            Serializable serializable = m5558k.f51401a;
            if (serializable instanceof Number) {
                hc0.mo1832M(m5558k.mo5560m());
                return;
            } else if (serializable instanceof Boolean) {
                hc0.mo1835g0(m5558k.mo5554b());
                return;
            } else {
                hc0.mo1833Q(m5558k.mo5561n());
                return;
            }
        }
        if (pb0 instanceof C14167zB0) {
            hc0.beginArray();
            Iterator it = pb0.m5556f().f61712a.iterator();
            while (it.hasNext()) {
                m4159b(hc0, (PB0) it.next());
            }
            hc0.endArray();
            return;
        }
        if (!(pb0 instanceof C11071gC0)) {
            throw new IllegalArgumentException("Couldn't write " + pb0.getClass());
        }
        hc0.beginObject();
        Iterator it2 = ((PO0) pb0.m5557j().f45433a.entrySet()).iterator();
        while (((OO0) it2).hasNext()) {
            QO0 m5198b = ((OO0) it2).m5198b();
            hc0.mo1834g((String) m5198b.getKey());
            m4159b(hc0, (PB0) m5198b.getValue());
        }
        hc0.endObject();
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        PB0 c14167zB0;
        PB0 c14167zB02;
        if (c12541pC0 instanceof CC0) {
            CC0 cc0 = (CC0) c12541pC0;
            EnumC13193tC0 peek = cc0.peek();
            if (peek != EnumC13193tC0.f57611e && peek != EnumC13193tC0.f57608b && peek != EnumC13193tC0.f57610d && peek != EnumC13193tC0.f57616j) {
                PB0 pb0 = (PB0) cc0.m1132k0();
                cc0.skipValue();
                return pb0;
            }
            throw new IllegalStateException("Unexpected " + peek + " when reading a JsonElement.");
        }
        EnumC13193tC0 peek2 = c12541pC0.peek();
        int ordinal = peek2.ordinal();
        if (ordinal == 0) {
            c12541pC0.beginArray();
            c14167zB0 = new C14167zB0();
        } else if (ordinal != 2) {
            c14167zB0 = null;
        } else {
            c12541pC0.beginObject();
            c14167zB0 = new C11071gC0();
        }
        if (c14167zB0 == null) {
            return m4158a(c12541pC0, peek2);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c12541pC0.hasNext()) {
                String nextName = c14167zB0 instanceof C11071gC0 ? c12541pC0.nextName() : null;
                EnumC13193tC0 peek3 = c12541pC0.peek();
                int ordinal2 = peek3.ordinal();
                if (ordinal2 == 0) {
                    c12541pC0.beginArray();
                    c14167zB02 = new C14167zB0();
                } else if (ordinal2 != 2) {
                    c14167zB02 = null;
                } else {
                    c12541pC0.beginObject();
                    c14167zB02 = new C11071gC0();
                }
                boolean z = c14167zB02 != null;
                if (c14167zB02 == null) {
                    c14167zB02 = m4158a(c12541pC0, peek3);
                }
                if (c14167zB0 instanceof C14167zB0) {
                    C14167zB0 c14167zB03 = (C14167zB0) c14167zB0;
                    c14167zB03.getClass();
                    c14167zB03.f61712a.add(c14167zB02);
                } else {
                    ((C11071gC0) c14167zB0).m29749o(nextName, c14167zB02);
                }
                if (z) {
                    arrayDeque.addLast(c14167zB0);
                    c14167zB0 = c14167zB02;
                }
            } else {
                if (c14167zB0 instanceof C14167zB0) {
                    c12541pC0.endArray();
                } else {
                    c12541pC0.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return c14167zB0;
                }
                c14167zB0 = (PB0) arrayDeque.removeLast();
            }
        }
    }

    @Override // p000.AbstractC12607pf2
    public final /* bridge */ /* synthetic */ void write(HC0 hc0, Object obj) {
        m4159b(hc0, (PB0) obj);
    }
}
