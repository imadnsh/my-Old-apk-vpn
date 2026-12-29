package p000;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.internal.JsonEncodingException;

/* renamed from: nC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C12212nC0 implements VB0, I00, InterfaceC7592lC {

    /* renamed from: a */
    public final ArrayList f53011a;

    /* renamed from: b */
    public final AbstractC13190tB0 f53012b;

    /* renamed from: c */
    public final Function1 f53013c;

    /* renamed from: d */
    public final EB0 f53014d;

    /* renamed from: e */
    public String f53015e;

    /* renamed from: f */
    public String f53016f;

    /* renamed from: g */
    public final /* synthetic */ int f53017g;

    /* renamed from: h */
    public Object f53018h;

    public C12212nC0(AbstractC13190tB0 abstractC13190tB0, Function1 function1, char c) {
        this.f53011a = new ArrayList();
        this.f53012b = abstractC13190tB0;
        this.f53013c = function1;
        this.f53014d = abstractC13190tB0.f57601a;
    }

    @Override // p000.I00
    /* renamed from: A */
    public final void mo3393A(char c) {
        String str = (String) m32646M();
        AbstractC10379bz0.m10865q(str, "tag");
        mo32647N(QB0.m5934b(String.valueOf(c)), str);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: B */
    public final void mo3502B(int i, int i2, AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        mo32647N(QB0.m5933a(Integer.valueOf(i2)), m32645L(aq1, i));
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: C */
    public final void mo3503C(C9445Or1 c9445Or1, int i, char c) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        mo32647N(QB0.m5934b(String.valueOf(c)), m32645L(c9445Or1, i));
    }

    @Override // p000.I00
    /* renamed from: D */
    public final void mo3394D(int i) {
        String str = (String) m32646M();
        AbstractC10379bz0.m10865q(str, "tag");
        mo32647N(QB0.m5933a(Integer.valueOf(i)), str);
    }

    @Override // p000.I00
    /* renamed from: E */
    public final void mo3395E(String str) {
        AbstractC10379bz0.m10865q(str, "value");
        String str2 = (String) m32646M();
        AbstractC10379bz0.m10865q(str2, "tag");
        mo32647N(QB0.m5934b(str), str2);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: F */
    public final void mo3504F(AQ1 aq1, int i, float f) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        m32642I(m32645L(aq1, i), f);
    }

    /* renamed from: G */
    public final void m32640G(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        this.f53011a.add(m32645L(aq1, i));
        AbstractC14007yB2.m36040q(this, interfaceC14014yF0, obj);
    }

    /* renamed from: H */
    public final void m32641H(Object obj, double d) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        mo32647N(QB0.m5933a(Double.valueOf(d)), str);
        this.f53014d.getClass();
        if (Double.isInfinite(d) || Double.isNaN(d)) {
            Double valueOf = Double.valueOf(d);
            String obj2 = mo32644K().toString();
            AbstractC10379bz0.m10865q(obj2, "output");
            throw new JsonEncodingException(C10987fk0.m29596v0(valueOf, str, obj2));
        }
    }

    /* renamed from: I */
    public final void m32642I(Object obj, float f) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        mo32647N(QB0.m5933a(Float.valueOf(f)), str);
        this.f53014d.getClass();
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            Float valueOf = Float.valueOf(f);
            String obj2 = mo32644K().toString();
            AbstractC10379bz0.m10865q(obj2, "output");
            throw new JsonEncodingException(C10987fk0.m29596v0(valueOf, str, obj2));
        }
    }

    /* renamed from: J */
    public final I00 m32643J(Object obj, AQ1 aq1) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        AbstractC10379bz0.m10865q(aq1, "inlineDescriptor");
        if (AbstractC11855l12.m32123a(aq1)) {
            return new C6469e1(this, str);
        }
        if (aq1.isInline() && aq1.equals(QB0.f12289a)) {
            return new C6469e1(this, str, aq1);
        }
        this.f53011a.add(str);
        return this;
    }

    /* renamed from: K */
    public OB0 mo32644K() {
        switch (this.f53017g) {
            case 0:
                OB0 ob0 = (OB0) this.f53018h;
                if (ob0 != null) {
                    return ob0;
                }
                throw new IllegalArgumentException("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
            case 1:
                return new C10908fC0((LinkedHashMap) this.f53018h);
            default:
                return new C14005yB0((ArrayList) this.f53018h);
        }
    }

    /* renamed from: L */
    public final String m32645L(AQ1 aq1, int i) {
        String valueOf;
        AbstractC10379bz0.m10865q(aq1, "<this>");
        switch (this.f53017g) {
            case 2:
                AbstractC10379bz0.m10865q(aq1, "descriptor");
                valueOf = String.valueOf(i);
                break;
            default:
                AbstractC10379bz0.m10865q(aq1, "descriptor");
                AbstractC13190tB0 abstractC13190tB0 = this.f53012b;
                AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
                LV1.m4358N(abstractC13190tB0, aq1);
                valueOf = aq1.mo110f(i);
                break;
        }
        AbstractC10379bz0.m10865q(valueOf, "nestedName");
        return valueOf;
    }

    /* renamed from: M */
    public final Object m32646M() {
        ArrayList arrayList = this.f53011a;
        if (arrayList.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        return arrayList.remove(Uv2.m7475H(arrayList));
    }

    /* renamed from: N */
    public void mo32647N(OB0 ob0, String str) {
        switch (this.f53017g) {
            case 0:
                AbstractC10379bz0.m10865q(str, "key");
                AbstractC10379bz0.m10865q(ob0, "element");
                if (str != "primitive") {
                    throw new IllegalArgumentException("This output can only consume primitives with 'primitive' tag");
                }
                if (((OB0) this.f53018h) != null) {
                    throw new IllegalArgumentException("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                }
                this.f53018h = ob0;
                this.f53013c.invoke(ob0);
                return;
            case 1:
                AbstractC10379bz0.m10865q(str, "key");
                AbstractC10379bz0.m10865q(ob0, "element");
                ((LinkedHashMap) this.f53018h).put(str, ob0);
                return;
            default:
                AbstractC10379bz0.m10865q(str, "key");
                AbstractC10379bz0.m10865q(ob0, "element");
                ((ArrayList) this.f53018h).add(Integer.parseInt(str), ob0);
                return;
        }
    }

    @Override // p000.I00
    /* renamed from: a */
    public final C14084yj1 mo3396a() {
        return this.f53012b.f57602b;
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: b */
    public final void mo3508b(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        if (!this.f53011a.isEmpty()) {
            m32646M();
        }
        this.f53013c.invoke(mo32644K());
    }

    @Override // p000.I00
    /* renamed from: c */
    public final InterfaceC7592lC mo3397c(AQ1 aq1) {
        C12212nC0 c12212nC0;
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        Function1 c7507k0 = AbstractC8207tz.m34806b1(this.f53011a) == null ? this.f53013c : new C7507k0(this, 1);
        QF0 mo106b = aq1.mo106b();
        boolean m10859k = AbstractC10379bz0.m10859k(mo106b, H12.f5432g);
        AbstractC13190tB0 abstractC13190tB0 = this.f53012b;
        if (m10859k || (mo106b instanceof AbstractC11169gq1)) {
            c12212nC0 = new C12212nC0(abstractC13190tB0, c7507k0, 2);
        } else if (AbstractC10379bz0.m10859k(mo106b, H12.f5433h)) {
            AQ1 m9066a = Zo2.m9066a(aq1.mo112h(0), abstractC13190tB0.f57602b);
            QF0 mo106b2 = m9066a.mo106b();
            if ((mo106b2 instanceof AbstractC9607Rr1) || AbstractC10379bz0.m10859k(mo106b2, FQ1.f4233g)) {
                AbstractC10379bz0.m10865q(c7507k0, "nodeConsumer");
                C14008yC0 c14008yC0 = new C14008yC0(abstractC13190tB0, c7507k0, 1);
                c14008yC0.f60967j = true;
                c12212nC0 = c14008yC0;
            } else {
                if (!abstractC13190tB0.f57601a.f3193c) {
                    throw C10987fk0.m29559d(m9066a);
                }
                c12212nC0 = new C12212nC0(abstractC13190tB0, c7507k0, 2);
            }
        } else {
            c12212nC0 = new C12212nC0(abstractC13190tB0, c7507k0, 1);
        }
        String str = this.f53015e;
        if (str != null) {
            if (c12212nC0 instanceof C14008yC0) {
                C14008yC0 c14008yC02 = (C14008yC0) c12212nC0;
                c14008yC02.mo32647N(QB0.m5934b(str), "key");
                String str2 = this.f53016f;
                if (str2 == null) {
                    str2 = aq1.mo113i();
                }
                c14008yC02.mo32647N(QB0.m5934b(str2), "value");
            } else {
                String str3 = this.f53016f;
                if (str3 == null) {
                    str3 = aq1.mo113i();
                }
                c12212nC0.mo32647N(QB0.m5934b(str3), str);
            }
            this.f53015e = null;
            this.f53016f = null;
        }
        return c12212nC0;
    }

    @Override // p000.VB0
    /* renamed from: d */
    public final AbstractC13190tB0 mo7592d() {
        return this.f53012b;
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: e */
    public final boolean mo3509e(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return this.f53014d.f3191a;
    }

    @Override // p000.I00
    /* renamed from: f */
    public final void mo3398f(double d) {
        m32641H(m32646M(), d);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: g */
    public final void mo3510g(AQ1 aq1, int i, long j) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        mo32647N(QB0.m5933a(Long.valueOf(j)), m32645L(aq1, i));
    }

    @Override // p000.I00
    /* renamed from: h */
    public final void mo3399h(byte b) {
        String str = (String) m32646M();
        AbstractC10379bz0.m10865q(str, "tag");
        mo32647N(QB0.m5933a(Byte.valueOf(b)), str);
    }

    @Override // p000.I00
    /* renamed from: i */
    public final I00 mo3400i(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        if (AbstractC8207tz.m34806b1(this.f53011a) == null) {
            return new C12212nC0(this.f53012b, this.f53013c, 0).mo3400i(aq1);
        }
        if (this.f53015e != null) {
            this.f53016f = aq1.mo113i();
        }
        return m32643J(m32646M(), aq1);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: j */
    public final void mo3511j(AQ1 aq1, int i, boolean z) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        String m32645L = m32645L(aq1, i);
        Boolean valueOf = Boolean.valueOf(z);
        C12493ow0 c12493ow0 = QB0.f12289a;
        mo32647N(new YB0(valueOf, false, null), m32645L);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: k */
    public final void mo3512k(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
        this.f53011a.add(m32645L(aq1, i));
        mo3405v(interfaceC14014yF0, obj);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: l */
    public final void mo3513l(AQ1 aq1, int i, double d) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        m32641H(m32645L(aq1, i), d);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: m */
    public final void mo3514m(C9445Or1 c9445Or1, int i, byte b) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        mo32647N(QB0.m5933a(Byte.valueOf(b)), m32645L(c9445Or1, i));
    }

    @Override // p000.I00
    /* renamed from: n */
    public final void mo3401n(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "enumDescriptor");
        String str = (String) m32646M();
        AbstractC10379bz0.m10865q(str, "tag");
        mo32647N(QB0.m5934b(aq1.mo110f(i)), str);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: o */
    public final void mo3515o(C9445Or1 c9445Or1, int i, short s) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        mo32647N(QB0.m5933a(Short.valueOf(s)), m32645L(c9445Or1, i));
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: p */
    public final void mo3516p(AQ1 aq1, int i, String str) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(str, "value");
        mo32647N(QB0.m5934b(str), m32645L(aq1, i));
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: q */
    public void mo3517q(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        switch (this.f53017g) {
            case 1:
                AbstractC10379bz0.m10865q(aq1, "descriptor");
                AbstractC10379bz0.m10865q(interfaceC14014yF0, "serializer");
                if (obj != null || this.f53014d.f3195e) {
                    m32640G(aq1, i, interfaceC14014yF0, obj);
                    break;
                }
                break;
            default:
                m32640G(aq1, i, interfaceC14014yF0, obj);
                break;
        }
    }

    @Override // p000.I00
    /* renamed from: r */
    public final void mo3402r(long j) {
        String str = (String) m32646M();
        AbstractC10379bz0.m10865q(str, "tag");
        mo32647N(QB0.m5933a(Long.valueOf(j)), str);
    }

    @Override // p000.InterfaceC7592lC
    /* renamed from: s */
    public final I00 mo3518s(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return m32643J(m32645L(c9445Or1, i), c9445Or1.mo112h(i));
    }

    @Override // p000.I00
    /* renamed from: t */
    public final InterfaceC7592lC mo3403t(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return mo3397c(aq1);
    }

    @Override // p000.I00
    /* renamed from: u */
    public final void mo3404u() {
        String str = (String) AbstractC8207tz.m34806b1(this.f53011a);
        if (str == null) {
            this.f53013c.invoke(C10255bC0.INSTANCE);
        } else {
            mo32647N(C10255bC0.INSTANCE, str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r0.f3199i != p000.EnumC7503jx.f50496a) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006e, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(r0, p000.H12.f5434i) == false) goto L29;
     */
    @Override // p000.I00
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3405v(p000.InterfaceC14014yF0 r6, java.lang.Object r7) {
        /*
            r5 = this;
            java.lang.String r0 = "serializer"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            java.util.ArrayList r0 = r5.f53011a
            java.lang.Object r0 = p000.AbstractC8207tz.m34806b1(r0)
            tB0 r1 = r5.f53012b
            if (r0 != 0) goto L35
            AQ1 r0 = r6.getDescriptor()
            yj1 r2 = r1.f57602b
            AQ1 r0 = p000.Zo2.m9066a(r0, r2)
            QF0 r2 = r0.mo106b()
            boolean r2 = r2 instanceof p000.AbstractC9607Rr1
            if (r2 != 0) goto L29
            QF0 r0 = r0.mo106b()
            FQ1 r2 = p000.FQ1.f4233g
            if (r0 != r2) goto L35
        L29:
            nC0 r0 = new nC0
            kotlin.jvm.functions.Function1 r2 = r5.f53013c
            r3 = 0
            r0.<init>(r1, r2, r3)
            r0.mo3405v(r6, r7)
            return
        L35:
            EB0 r0 = r1.f57601a
            boolean r2 = r6 instanceof p000.C11332hq1
            r3 = 0
            if (r2 == 0) goto L43
            jx r0 = r0.f3199i
            jx r4 = p000.EnumC7503jx.f50496a
            if (r0 == r4) goto L79
            goto L70
        L43:
            jx r0 = r0.f3199i
            int r0 = r0.ordinal()
            if (r0 == 0) goto L79
            r4 = 1
            if (r0 == r4) goto L58
            r1 = 2
            if (r0 != r1) goto L52
            goto L79
        L52:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L58:
            AQ1 r0 = r6.getDescriptor()
            QF0 r0 = r0.mo106b()
            H12 r4 = p000.H12.f5431f
            boolean r4 = p000.AbstractC10379bz0.m10859k(r0, r4)
            if (r4 != 0) goto L70
            H12 r4 = p000.H12.f5434i
            boolean r0 = p000.AbstractC10379bz0.m10859k(r0, r4)
            if (r0 == 0) goto L79
        L70:
            AQ1 r0 = r6.getDescriptor()
            java.lang.String r0 = p000.AbstractC13019s81.m34110n(r1, r0)
            goto L7a
        L79:
            r0 = r3
        L7a:
            if (r2 == 0) goto La5
            hq1 r6 = (p000.C11332hq1) r6
            if (r7 != 0) goto La1
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Value for serializer "
            r7.<init>(r0)
            AQ1 r6 = r6.getDescriptor()
            r7.append(r6)
            java.lang.String r6 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        La1:
            p000.R81.m6249z(r6, r5, r7)
            throw r3
        La5:
            if (r0 == 0) goto Lb3
            AQ1 r1 = r6.getDescriptor()
            java.lang.String r1 = r1.mo113i()
            r5.f53015e = r0
            r5.f53016f = r1
        Lb3:
            r6.serialize(r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12212nC0.mo3405v(yF0, java.lang.Object):void");
    }

    @Override // p000.I00
    /* renamed from: w */
    public final void mo3406w(short s) {
        String str = (String) m32646M();
        AbstractC10379bz0.m10865q(str, "tag");
        mo32647N(QB0.m5933a(Short.valueOf(s)), str);
    }

    @Override // p000.I00
    /* renamed from: x */
    public final void mo3407x(boolean z) {
        String str = (String) m32646M();
        AbstractC10379bz0.m10865q(str, "tag");
        Boolean valueOf = Boolean.valueOf(z);
        C12493ow0 c12493ow0 = QB0.f12289a;
        mo32647N(new YB0(valueOf, false, null), str);
    }

    @Override // p000.VB0
    /* renamed from: y */
    public final void mo7593y(OB0 ob0) {
        AbstractC10379bz0.m10865q(ob0, "element");
        if (this.f53015e == null || (ob0 instanceof C10908fC0)) {
            mo3405v(TB0.f14540a, ob0);
        } else {
            AbstractC13019s81.m34101i0(ob0, this.f53016f);
            throw null;
        }
    }

    @Override // p000.I00
    /* renamed from: z */
    public final void mo3408z(float f) {
        m32642I(m32646M(), f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C12212nC0(AbstractC13190tB0 abstractC13190tB0, Function1 function1, int i) {
        this(abstractC13190tB0, function1, (char) 0);
        this.f53017g = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
                AbstractC10379bz0.m10865q(function1, "nodeConsumer");
                this(abstractC13190tB0, function1, (char) 0);
                this.f53018h = new LinkedHashMap();
                break;
            case 2:
                AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
                AbstractC10379bz0.m10865q(function1, "nodeConsumer");
                this(abstractC13190tB0, function1, (char) 0);
                this.f53018h = new ArrayList();
                break;
            default:
                AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
                AbstractC10379bz0.m10865q(function1, "nodeConsumer");
                this.f53011a.add("primitive");
                break;
        }
    }
}
