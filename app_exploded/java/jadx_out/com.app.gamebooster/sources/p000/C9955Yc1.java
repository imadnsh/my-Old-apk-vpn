package p000;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: Yc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9955Yc1 extends AbstractC12607pf2 {

    /* renamed from: c */
    public static final C8821Dc1 f18698c = new C8821Dc1(EnumC10965fc2.f45076a, 1);

    /* renamed from: a */
    public final C9696Ti0 f18699a;

    /* renamed from: b */
    public final EnumC10965fc2 f18700b;

    public C9955Yc1(C9696Ti0 c9696Ti0, EnumC10965fc2 enumC10965fc2) {
        this.f18699a = c9696Ti0;
        this.f18700b = enumC10965fc2;
    }

    /* renamed from: a */
    public final Serializable m8643a(C12541pC0 c12541pC0, EnumC13193tC0 enumC13193tC0) {
        int ordinal = enumC13193tC0.ordinal();
        if (ordinal == 5) {
            return c12541pC0.nextString();
        }
        if (ordinal == 6) {
            return this.f18700b.mo10675a(c12541pC0);
        }
        if (ordinal == 7) {
            return Boolean.valueOf(c12541pC0.nextBoolean());
        }
        if (ordinal == 8) {
            c12541pC0.nextNull();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + enumC13193tC0);
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        Object arrayList;
        Serializable arrayList2;
        EnumC13193tC0 peek = c12541pC0.peek();
        int ordinal = peek.ordinal();
        if (ordinal == 0) {
            c12541pC0.beginArray();
            arrayList = new ArrayList();
        } else if (ordinal != 2) {
            arrayList = null;
        } else {
            c12541pC0.beginObject();
            arrayList = new RO0(true);
        }
        if (arrayList == null) {
            return m8643a(c12541pC0, peek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c12541pC0.hasNext()) {
                String nextName = arrayList instanceof Map ? c12541pC0.nextName() : null;
                EnumC13193tC0 peek2 = c12541pC0.peek();
                int ordinal2 = peek2.ordinal();
                if (ordinal2 == 0) {
                    c12541pC0.beginArray();
                    arrayList2 = new ArrayList();
                } else if (ordinal2 != 2) {
                    arrayList2 = null;
                } else {
                    c12541pC0.beginObject();
                    arrayList2 = new RO0(true);
                }
                boolean z = arrayList2 != null;
                if (arrayList2 == null) {
                    arrayList2 = m8643a(c12541pC0, peek2);
                }
                if (arrayList instanceof List) {
                    ((List) arrayList).add(arrayList2);
                } else {
                    ((Map) arrayList).put(nextName, arrayList2);
                }
                if (z) {
                    arrayDeque.addLast(arrayList);
                    arrayList = arrayList2;
                }
            } else {
                if (arrayList instanceof List) {
                    c12541pC0.endArray();
                } else {
                    c12541pC0.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return arrayList;
                }
                arrayList = arrayDeque.removeLast();
            }
        }
    }

    @Override // p000.AbstractC12607pf2
    public final void write(HC0 hc0, Object obj) {
        if (obj == null) {
            hc0.mo1836i();
            return;
        }
        AbstractC12607pf2 m7077g = this.f18699a.m7077g(obj.getClass());
        if (!(m7077g instanceof C9955Yc1)) {
            m7077g.write(hc0, obj);
        } else {
            hc0.beginObject();
            hc0.endObject();
        }
    }
}
