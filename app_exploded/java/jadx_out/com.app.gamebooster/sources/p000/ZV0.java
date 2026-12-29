package p000;

import com.google.gson.JsonSyntaxException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZV0 extends AbstractC12607pf2 {

    /* renamed from: a */
    public final /* synthetic */ int f19302a;

    /* renamed from: b */
    public final Object f19303b;

    /* renamed from: c */
    public final Object f19304c;

    /* renamed from: d */
    public final Object f19305d;

    public ZV0(C8138sz c8138sz, C9696Ti0 c9696Ti0, Type type, AbstractC12607pf2 abstractC12607pf2, Type type2, AbstractC12607pf2 abstractC12607pf22, InterfaceC9469Pc1 interfaceC9469Pc1) {
        this.f19302a = 0;
        this.f19303b = new ZV0(c9696Ti0, abstractC12607pf2, type);
        this.f19304c = new ZV0(c9696Ti0, abstractC12607pf22, type2);
        this.f19305d = interfaceC9469Pc1;
    }

    @Override // p000.AbstractC12607pf2
    public final Object read(C12541pC0 c12541pC0) {
        IllegalStateException m33180Q;
        switch (this.f19302a) {
            case 0:
                EnumC13193tC0 peek = c12541pC0.peek();
                if (peek == EnumC13193tC0.f57615i) {
                    c12541pC0.nextNull();
                    return null;
                }
                Map map = (Map) ((InterfaceC9469Pc1) this.f19305d).mo5470w();
                if (peek == EnumC13193tC0.f57607a) {
                    c12541pC0.beginArray();
                    while (c12541pC0.hasNext()) {
                        c12541pC0.beginArray();
                        Object read = ((AbstractC12607pf2) ((ZV0) this.f19303b).f19304c).read(c12541pC0);
                        if (map.put(read, ((AbstractC12607pf2) ((ZV0) this.f19304c).f19304c).read(c12541pC0)) != null) {
                            throw new JsonSyntaxException(AbstractC8323vk.m35201l(read, "duplicate key: "));
                        }
                        c12541pC0.endArray();
                    }
                    c12541pC0.endArray();
                } else {
                    c12541pC0.beginObject();
                    while (c12541pC0.hasNext()) {
                        X81.f17441g.getClass();
                        if (c12541pC0 instanceof CC0) {
                            CC0 cc0 = (CC0) c12541pC0;
                            cc0.m1128g0(EnumC13193tC0.f57611e);
                            Map.Entry entry = (Map.Entry) ((Iterator) cc0.m1132k0()).next();
                            cc0.m1134m0(entry.getValue());
                            cc0.m1134m0(new C11886lC0((String) entry.getKey()));
                        } else {
                            int i = c12541pC0.peeked;
                            if (i == 0) {
                                i = c12541pC0.doPeek();
                            }
                            if (i == 13) {
                                c12541pC0.peeked = 9;
                            } else if (i == 12) {
                                c12541pC0.peeked = 8;
                            } else {
                                if (i != 14) {
                                    m33180Q = c12541pC0.m33180Q("a name");
                                    throw m33180Q;
                                }
                                c12541pC0.peeked = 10;
                            }
                        }
                        Object read2 = ((AbstractC12607pf2) ((ZV0) this.f19303b).f19304c).read(c12541pC0);
                        if (map.put(read2, ((AbstractC12607pf2) ((ZV0) this.f19304c).f19304c).read(c12541pC0)) != null) {
                            throw new JsonSyntaxException(AbstractC8323vk.m35201l(read2, "duplicate key: "));
                        }
                    }
                    c12541pC0.endObject();
                }
                return map;
            case 1:
                return ((AbstractC12607pf2) this.f19304c).read(c12541pC0);
            default:
                if (c12541pC0.peek() == EnumC13193tC0.f57615i) {
                    c12541pC0.nextNull();
                    return null;
                }
                String nextString = c12541pC0.nextString();
                Enum r0 = (Enum) ((HashMap) this.f19303b).get(nextString);
                return r0 == null ? (Enum) ((HashMap) this.f19304c).get(nextString) : r0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        if ((r2 instanceof p000.SF1) == false) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.reflect.Type] */
    @Override // p000.AbstractC12607pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void write(p000.HC0 r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.f19302a
            switch(r0) {
                case 0: goto L5f;
                case 1: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Enum r6 = (java.lang.Enum) r6
            if (r6 != 0) goto Lb
            r6 = 0
            goto L15
        Lb:
            java.lang.Object r0 = r4.f19305d
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r6 = r0.get(r6)
            java.lang.String r6 = (java.lang.String) r6
        L15:
            r5.mo1833Q(r6)
            return
        L19:
            java.lang.Object r0 = r4.f19304c
            pf2 r0 = (p000.AbstractC12607pf2) r0
            java.lang.Object r1 = r4.f19305d
            java.lang.reflect.Type r1 = (java.lang.reflect.Type) r1
            if (r6 == 0) goto L30
            boolean r2 = r1 instanceof java.lang.Class
            if (r2 != 0) goto L2b
            boolean r2 = r1 instanceof java.lang.reflect.TypeVariable
            if (r2 == 0) goto L30
        L2b:
            java.lang.Class r2 = r6.getClass()
            goto L31
        L30:
            r2 = r1
        L31:
            if (r2 == r1) goto L5b
            java.lang.Object r1 = r4.f19303b
            Ti0 r1 = (p000.C9696Ti0) r1
            Rg2 r2 = p000.Rg2.get(r2)
            pf2 r1 = r1.m7076f(r2)
            boolean r2 = r1 instanceof p000.SF1
            if (r2 != 0) goto L44
            goto L5a
        L44:
            r2 = r0
        L45:
            boolean r3 = r2 instanceof p000.IQ1
            if (r3 == 0) goto L55
            r3 = r2
            IQ1 r3 = (p000.IQ1) r3
            pf2 r3 = r3.mo1572a()
            if (r3 != r2) goto L53
            goto L55
        L53:
            r2 = r3
            goto L45
        L55:
            boolean r2 = r2 instanceof p000.SF1
            if (r2 != 0) goto L5a
            goto L5b
        L5a:
            r0 = r1
        L5b:
            r0.write(r5, r6)
            return
        L5f:
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r0 = r4.f19304c
            ZV0 r0 = (p000.ZV0) r0
            if (r6 != 0) goto L6b
            r5.mo1836i()
            goto L98
        L6b:
            r5.beginObject()
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L76:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L95
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r5.mo1834g(r2)
            java.lang.Object r1 = r1.getValue()
            r0.write(r5, r1)
            goto L76
        L95:
            r5.endObject()
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZV0.write(HC0, java.lang.Object):void");
    }

    public ZV0(C9696Ti0 c9696Ti0, AbstractC12607pf2 abstractC12607pf2, Type type) {
        this.f19302a = 1;
        this.f19303b = c9696Ti0;
        this.f19304c = abstractC12607pf2;
        this.f19305d = type;
    }

    public ZV0(Class cls) {
        this.f19302a = 2;
        this.f19303b = new HashMap();
        this.f19304c = new HashMap();
        this.f19305d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new Wf2(cls))) {
                Enum r4 = (Enum) field.get(null);
                String name = r4.name();
                String str = r4.toString();
                JQ1 jq1 = (JQ1) field.getAnnotation(JQ1.class);
                if (jq1 != null) {
                    name = jq1.value();
                    for (String str2 : jq1.alternate()) {
                        ((HashMap) this.f19303b).put(str2, r4);
                    }
                }
                ((HashMap) this.f19303b).put(name, r4);
                ((HashMap) this.f19304c).put(str, r4);
                ((HashMap) this.f19305d).put(r4, name);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }
}
