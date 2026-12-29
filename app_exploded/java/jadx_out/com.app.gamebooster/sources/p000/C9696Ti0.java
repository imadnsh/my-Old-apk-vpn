package p000;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* renamed from: Ti0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9696Ti0 {

    /* renamed from: k */
    public static final C14224zc0 f14940k = C14224zc0.f61901d;

    /* renamed from: l */
    public static final C14152z60 f14941l = G60.f4777a;

    /* renamed from: m */
    public static final C10312bc2 f14942m = EnumC10965fc2.f45076a;

    /* renamed from: n */
    public static final C10475cc2 f14943n = EnumC10965fc2.f45077b;

    /* renamed from: a */
    public final ThreadLocal f14944a;

    /* renamed from: b */
    public final ConcurrentHashMap f14945b;

    /* renamed from: c */
    public final C11437iV1 f14946c;

    /* renamed from: d */
    public final C13679wB0 f14947d;

    /* renamed from: e */
    public final List f14948e;

    /* renamed from: f */
    public final boolean f14949f;

    /* renamed from: g */
    public final C14224zc0 f14950g;

    /* renamed from: h */
    public final List f14951h;

    /* renamed from: i */
    public final List f14952i;

    /* renamed from: j */
    public final List f14953j;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C9696Ti0() {
        /*
            r14 = this;
            M20 r1 = p000.M20.f9139c
            java.util.Map r3 = java.util.Collections.EMPTY_MAP
            java.util.List r8 = java.util.Collections.EMPTY_LIST
            bc2 r11 = p000.C9696Ti0.f14942m
            cc2 r12 = p000.C9696Ti0.f14943n
            z60 r2 = p000.C9696Ti0.f14941l
            r4 = 1
            zc0 r5 = p000.C9696Ti0.f14940k
            r6 = 1
            r7 = 1
            r9 = r8
            r10 = r8
            r13 = r8
            r0 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9696Ti0.<init>():void");
    }

    /* renamed from: a */
    public static void m7071a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: b */
    public final Object m7072b(C12541pC0 c12541pC0, Rg2 rg2) {
        boolean z;
        EnumC12510p12 strictness = c12541pC0.getStrictness();
        if (c12541pC0.getStrictness() == EnumC12510p12.f54529b) {
            c12541pC0.setStrictness(EnumC12510p12.f54528a);
        }
        try {
            try {
                try {
                    try {
                        c12541pC0.peek();
                        z = false;
                    } finally {
                        c12541pC0.setStrictness(strictness);
                    }
                } catch (EOFException e) {
                    e = e;
                    z = true;
                }
                try {
                    return m7076f(rg2).read(c12541pC0);
                } catch (EOFException e2) {
                    e = e2;
                    if (!z) {
                        throw new JsonSyntaxException(e);
                    }
                    c12541pC0.setStrictness(strictness);
                    return null;
                }
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.11.0): " + e3.getMessage(), e3);
            }
        } catch (IOException e4) {
            throw new JsonSyntaxException(e4);
        } catch (IllegalStateException e5) {
            throw new JsonSyntaxException(e5);
        }
    }

    /* renamed from: c */
    public final Object m7073c(Reader reader, Rg2 rg2) {
        C12541pC0 c12541pC0 = new C12541pC0(reader);
        c12541pC0.setStrictness(EnumC12510p12.f54529b);
        Object m7072b = m7072b(c12541pC0, rg2);
        if (m7072b != null) {
            try {
                if (c12541pC0.peek() != EnumC13193tC0.f57616j) {
                    throw new JsonSyntaxException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e) {
                throw new JsonSyntaxException(e);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        }
        return m7072b;
    }

    /* renamed from: d */
    public final Object m7074d(String str, Class cls) {
        return AbstractC14007yB2.m36027d0(cls).cast(str == null ? null : m7073c(new StringReader(str), Rg2.get(cls)));
    }

    /* renamed from: e */
    public final Object m7075e(String str, Type type) {
        return m7073c(new StringReader(str), Rg2.get(type));
    }

    /* renamed from: f */
    public final AbstractC12607pf2 m7076f(Rg2 rg2) {
        boolean z;
        Objects.requireNonNull(rg2, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.f14945b;
        AbstractC12607pf2 abstractC12607pf2 = (AbstractC12607pf2) concurrentHashMap.get(rg2);
        if (abstractC12607pf2 != null) {
            return abstractC12607pf2;
        }
        ThreadLocal threadLocal = this.f14944a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z = true;
        } else {
            AbstractC12607pf2 abstractC12607pf22 = (AbstractC12607pf2) map.get(rg2);
            if (abstractC12607pf22 != null) {
                return abstractC12607pf22;
            }
            z = false;
        }
        try {
            C9642Si0 c9642Si0 = new C9642Si0();
            map.put(rg2, c9642Si0);
            Iterator it = this.f14948e.iterator();
            AbstractC12607pf2 abstractC12607pf23 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                abstractC12607pf23 = ((InterfaceC12770qf2) it.next()).create(this, rg2);
                if (abstractC12607pf23 != null) {
                    if (c9642Si0.f14081a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    c9642Si0.f14081a = abstractC12607pf23;
                    map.put(rg2, abstractC12607pf23);
                }
            }
            if (z) {
                threadLocal.remove();
            }
            if (abstractC12607pf23 != null) {
                if (z) {
                    concurrentHashMap.putAll(map);
                }
                return abstractC12607pf23;
            }
            throw new IllegalArgumentException("GSON (2.11.0) cannot handle " + rg2);
        } catch (Throwable th) {
            if (z) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    /* renamed from: g */
    public final AbstractC12607pf2 m7077g(Class cls) {
        return m7076f(Rg2.get(cls));
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0056, code lost:
    
        if (r3 == r6) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        if (r3 == r6) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0066  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC12607pf2 m7078h(p000.InterfaceC12770qf2 r6, p000.Rg2 r7) {
        /*
            r5 = this;
            java.lang.String r0 = "skipPast must not be null"
            java.util.Objects.requireNonNull(r6, r0)
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            wB0 r0 = r5.f14947d
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap r1 = r0.f59579b
            vB0 r2 = p000.C13679wB0.f59576c
            if (r6 != r2) goto L16
            goto L58
        L16:
            java.lang.Class r2 = r7.getRawType()
            java.lang.Object r3 = r1.get(r2)
            qf2 r3 = (p000.InterfaceC12770qf2) r3
            if (r3 == 0) goto L25
            if (r3 != r6) goto L59
            goto L58
        L25:
            java.lang.Class<uB0> r3 = p000.InterfaceC13353uB0.class
            java.lang.annotation.Annotation r3 = r2.getAnnotation(r3)
            uB0 r3 = (p000.InterfaceC13353uB0) r3
            if (r3 != 0) goto L30
            goto L59
        L30:
            java.lang.Class r3 = r3.value()
            java.lang.Class<qf2> r4 = p000.InterfaceC12770qf2.class
            boolean r4 = r4.isAssignableFrom(r3)
            if (r4 != 0) goto L3d
            goto L59
        L3d:
            iV1 r4 = r0.f59578a
            Rg2 r3 = p000.Rg2.get(r3)
            Pc1 r3 = r4.m30301h(r3)
            java.lang.Object r3 = r3.mo5470w()
            qf2 r3 = (p000.InterfaceC12770qf2) r3
            java.lang.Object r1 = r1.putIfAbsent(r2, r3)
            qf2 r1 = (p000.InterfaceC12770qf2) r1
            if (r1 == 0) goto L56
            r3 = r1
        L56:
            if (r3 != r6) goto L59
        L58:
            r6 = r0
        L59:
            java.util.List r0 = r5.f14948e
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L60:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L79
            java.lang.Object r2 = r0.next()
            qf2 r2 = (p000.InterfaceC12770qf2) r2
            if (r1 != 0) goto L72
            if (r2 != r6) goto L60
            r1 = 1
            goto L60
        L72:
            pf2 r2 = r2.create(r5, r7)
            if (r2 == 0) goto L60
            return r2
        L79:
            if (r1 != 0) goto L80
            pf2 r6 = r5.m7076f(r7)
            return r6
        L80:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GSON cannot serialize or deserialize "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9696Ti0.m7078h(qf2, Rg2):pf2");
    }

    /* renamed from: i */
    public final HC0 m7079i(Writer writer) {
        HC0 hc0 = new HC0(writer);
        hc0.m3011A(this.f14950g);
        hc0.f5562i = this.f14949f;
        hc0.m3012C(EnumC12510p12.f54529b);
        hc0.f5564k = false;
        return hc0;
    }

    /* renamed from: j */
    public final String m7080j(Object obj) {
        if (obj == null) {
            StringWriter stringWriter = new StringWriter();
            try {
                m7081k(m7079i(stringWriter));
                return stringWriter.toString();
            } catch (IOException e) {
                throw new JsonIOException(e);
            }
        }
        Type type = obj.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            m7082l(obj, type, m7079i(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e2) {
            throw new JsonIOException(e2);
        }
    }

    /* renamed from: k */
    public final void m7081k(HC0 hc0) {
        C10418cC0 c10418cC0 = C10418cC0.f22312a;
        EnumC12510p12 enumC12510p12 = hc0.f5561h;
        boolean z = hc0.f5562i;
        boolean z2 = hc0.f5564k;
        hc0.f5562i = this.f14949f;
        hc0.f5564k = false;
        if (enumC12510p12 == EnumC12510p12.f54529b) {
            hc0.f5561h = EnumC12510p12.f54528a;
        }
        try {
            try {
                try {
                    Xf2.f17865z.getClass();
                    Kf2.m4159b(hc0, c10418cC0);
                    hc0.m3012C(enumC12510p12);
                    hc0.f5562i = z;
                    hc0.f5564k = z2;
                } catch (AssertionError e) {
                    throw new AssertionError("AssertionError (GSON 2.11.0): " + e.getMessage(), e);
                }
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        } catch (Throwable th) {
            hc0.m3012C(enumC12510p12);
            hc0.f5562i = z;
            hc0.f5564k = z2;
            throw th;
        }
    }

    /* renamed from: l */
    public final void m7082l(Object obj, Type type, HC0 hc0) {
        AbstractC12607pf2 m7076f = m7076f(Rg2.get(type));
        EnumC12510p12 enumC12510p12 = hc0.f5561h;
        if (enumC12510p12 == EnumC12510p12.f54529b) {
            hc0.f5561h = EnumC12510p12.f54528a;
        }
        boolean z = hc0.f5562i;
        boolean z2 = hc0.f5564k;
        hc0.f5562i = this.f14949f;
        hc0.f5564k = false;
        try {
            try {
                m7076f.write(hc0, obj);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.11.0): " + e2.getMessage(), e2);
            }
        } finally {
            hc0.m3012C(enumC12510p12);
            hc0.f5562i = z;
            hc0.f5564k = z2;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f14948e + ",instanceCreators:" + this.f14946c + "}";
    }

    public C9696Ti0(M20 m20, H60 h60, Map map, boolean z, C14224zc0 c14224zc0, boolean z2, int i, List list, List list2, List list3, EnumC10965fc2 enumC10965fc2, EnumC10965fc2 enumC10965fc22, List list4) {
        C8821Dc1 c8821Dc1;
        AbstractC12607pf2 c9534Qi0;
        C8821Dc1 c8821Dc12;
        this.f14944a = new ThreadLocal();
        this.f14945b = new ConcurrentHashMap();
        C11437iV1 c11437iV1 = new C11437iV1(map, z2, list4);
        this.f14946c = c11437iV1;
        this.f14949f = z;
        this.f14950g = c14224zc0;
        this.f14951h = list;
        this.f14952i = list2;
        this.f14953j = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Xf2.f17838A);
        if (enumC10965fc2 == EnumC10965fc2.f45076a) {
            c8821Dc1 = C9955Yc1.f18698c;
        } else {
            c8821Dc1 = new C8821Dc1(enumC10965fc2, 1);
        }
        arrayList.add(c8821Dc1);
        arrayList.add(m20);
        arrayList.addAll(list3);
        arrayList.add(Xf2.f17855p);
        arrayList.add(Xf2.f17846g);
        arrayList.add(Xf2.f17843d);
        arrayList.add(Xf2.f17844e);
        arrayList.add(Xf2.f17845f);
        if (i == 1) {
            c9534Qi0 = Xf2.f17850k;
        } else {
            c9534Qi0 = new C9534Qi0();
        }
        arrayList.add(new Of2(Long.TYPE, Long.class, c9534Qi0));
        arrayList.add(new Of2(Double.TYPE, Double.class, new C9480Pi0(0)));
        arrayList.add(new Of2(Float.TYPE, Float.class, new C9480Pi0(1)));
        if (enumC10965fc22 == EnumC10965fc2.f45077b) {
            c8821Dc12 = C9588Ri0.f13298c;
        } else {
            c8821Dc12 = new C8821Dc1(new C9588Ri0(enumC10965fc22, 3), 0);
        }
        arrayList.add(c8821Dc12);
        arrayList.add(Xf2.f17847h);
        arrayList.add(Xf2.f17848i);
        arrayList.add(new Nf2(AtomicLong.class, new C9588Ri0(c9534Qi0, 0).nullSafe(), 0));
        int i2 = 0;
        arrayList.add(new Nf2(AtomicLongArray.class, new C9588Ri0(c9534Qi0, 1).nullSafe(), i2));
        arrayList.add(Xf2.f17849j);
        arrayList.add(Xf2.f17851l);
        arrayList.add(Xf2.f17856q);
        arrayList.add(Xf2.f17857r);
        arrayList.add(new Nf2(BigDecimal.class, Xf2.f17852m, i2));
        arrayList.add(new Nf2(BigInteger.class, Xf2.f17853n, i2));
        arrayList.add(new Nf2(C11088gK0.class, Xf2.f17854o, i2));
        arrayList.add(Xf2.f17858s);
        arrayList.add(Xf2.f17859t);
        arrayList.add(Xf2.f17861v);
        arrayList.add(Xf2.f17862w);
        arrayList.add(Xf2.f17864y);
        arrayList.add(Xf2.f17860u);
        arrayList.add(Xf2.f17841b);
        arrayList.add(C0692KN.f7877c);
        arrayList.add(Xf2.f17863x);
        if (SY1.f13969a) {
            arrayList.add(SY1.f13973e);
            arrayList.add(SY1.f13972d);
            arrayList.add(SY1.f13974f);
        }
        arrayList.add(C6775ii.f47262c);
        arrayList.add(Xf2.f17840a);
        arrayList.add(new C8138sz(c11437iV1, 0));
        arrayList.add(new C8138sz(c11437iV1, 1));
        C13679wB0 c13679wB0 = new C13679wB0(c11437iV1);
        this.f14947d = c13679wB0;
        arrayList.add(c13679wB0);
        arrayList.add(Xf2.f17839B);
        arrayList.add(new WF1(c11437iV1, h60, m20, c13679wB0, list4));
        this.f14948e = Collections.unmodifiableList(arrayList);
    }
}
