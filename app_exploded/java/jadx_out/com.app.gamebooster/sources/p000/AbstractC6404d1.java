package p000;

import com.adjust.sdk.Constants;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.internal.JsonDecodingException;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: d1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6404d1 implements JB0, InterfaceC0415GM, InterfaceC7519kC {

    /* renamed from: a */
    public final ArrayList f42974a = new ArrayList();

    /* renamed from: b */
    public boolean f42975b;

    /* renamed from: c */
    public final AbstractC13190tB0 f42976c;

    /* renamed from: d */
    public final String f42977d;

    /* renamed from: e */
    public final EB0 f42978e;

    public AbstractC6404d1(AbstractC13190tB0 abstractC13190tB0, String str) {
        this.f42976c = abstractC13190tB0;
        this.f42977d = str;
        this.f42978e = abstractC13190tB0.f57601a;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: A */
    public final String mo2177A() {
        return m28642Q(m28646U());
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: B */
    public final int mo2178B(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "enumDescriptor");
        String str = (String) m28646U();
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        String mo113i = aq1.mo113i();
        if (mo28650n instanceof AbstractC11723kC0) {
            return LV1.m4346B(aq1, this.f42976c, ((AbstractC11723kC0) mo28650n).mo8471a(), "");
        }
        StringBuilder sb = new StringBuilder("Expected ");
        JF1 jf1 = IF1.f6249a;
        sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
        sb.append(", but had ");
        sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
        AbstractC0804Lz.m4606w(" as the serialized body of ", mo113i, sb, " at element: ");
        sb.append(m28648W(str));
        throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: C */
    public boolean mo2179C() {
        return !(m28632G() instanceof C10255bC0);
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: D */
    public final boolean mo2180D(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return m28633H(m28644S(aq1, i));
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: E */
    public final byte mo2181E() {
        return m28634I(m28646U());
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: F */
    public final double mo2182F(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return m28636K(m28644S(aq1, i));
    }

    /* renamed from: G */
    public final OB0 m28632G() {
        OB0 mo28650n;
        String str = (String) AbstractC8207tz.m34806b1(this.f42974a);
        return (str == null || (mo28650n = mo28650n(str)) == null) ? mo28645T() : mo28650n;
    }

    /* renamed from: H */
    public final boolean m28633H(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (!(mo28650n instanceof AbstractC11723kC0)) {
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
            sb.append(" as the serialized body of boolean at element: ");
            sb.append(m28648W(str));
            throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
        }
        AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
        try {
            C12493ow0 c12493ow0 = QB0.f12289a;
            AbstractC10379bz0.m10865q(abstractC11723kC0, "<this>");
            String mo8471a = abstractC11723kC0.mo8471a();
            String[] strArr = AbstractC13162t12.f57512a;
            AbstractC10379bz0.m10865q(mo8471a, "<this>");
            Boolean bool = mo8471a.equalsIgnoreCase("true") ? Boolean.TRUE : mo8471a.equalsIgnoreCase("false") ? Boolean.FALSE : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            m28649X(abstractC11723kC0, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m28649X(abstractC11723kC0, "boolean", str);
            throw null;
        }
    }

    /* renamed from: I */
    public final byte m28634I(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (!(mo28650n instanceof AbstractC11723kC0)) {
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
            sb.append(" as the serialized body of byte at element: ");
            sb.append(m28648W(str));
            throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
        }
        AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
        try {
            int m5936d = QB0.m5936d(abstractC11723kC0);
            Byte valueOf = (-128 > m5936d || m5936d > 127) ? null : Byte.valueOf((byte) m5936d);
            if (valueOf != null) {
                return valueOf.byteValue();
            }
            m28649X(abstractC11723kC0, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m28649X(abstractC11723kC0, "byte", str);
            throw null;
        }
    }

    /* renamed from: J */
    public final char m28635J(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (!(mo28650n instanceof AbstractC11723kC0)) {
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
            sb.append(" as the serialized body of char at element: ");
            sb.append(m28648W(str));
            throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
        }
        AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
        try {
            String mo8471a = abstractC11723kC0.mo8471a();
            AbstractC10379bz0.m10865q(mo8471a, "<this>");
            int length = mo8471a.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return mo8471a.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            m28649X(abstractC11723kC0, "char", str);
            throw null;
        }
    }

    /* renamed from: K */
    public final double m28636K(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (!(mo28650n instanceof AbstractC11723kC0)) {
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
            sb.append(" as the serialized body of double at element: ");
            sb.append(m28648W(str));
            throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
        }
        AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
        try {
            C12493ow0 c12493ow0 = QB0.f12289a;
            AbstractC10379bz0.m10865q(abstractC11723kC0, "<this>");
            double parseDouble = Double.parseDouble(abstractC11723kC0.mo8471a());
            EB0 eb0 = this.f42976c.f57601a;
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return parseDouble;
            }
            Double valueOf = Double.valueOf(parseDouble);
            String obj2 = m28632G().toString();
            AbstractC10379bz0.m10865q(obj2, "output");
            throw C10987fk0.m29561e(-1, C10987fk0.m29596v0(valueOf, str, obj2));
        } catch (IllegalArgumentException unused) {
            m28649X(abstractC11723kC0, "double", str);
            throw null;
        }
    }

    /* renamed from: L */
    public final float m28637L(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (!(mo28650n instanceof AbstractC11723kC0)) {
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
            sb.append(" as the serialized body of float at element: ");
            sb.append(m28648W(str));
            throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
        }
        AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
        try {
            C12493ow0 c12493ow0 = QB0.f12289a;
            AbstractC10379bz0.m10865q(abstractC11723kC0, "<this>");
            float parseFloat = Float.parseFloat(abstractC11723kC0.mo8471a());
            EB0 eb0 = this.f42976c.f57601a;
            if (!Float.isInfinite(parseFloat) && !Float.isNaN(parseFloat)) {
                return parseFloat;
            }
            Float valueOf = Float.valueOf(parseFloat);
            String obj2 = m28632G().toString();
            AbstractC10379bz0.m10865q(obj2, "output");
            throw C10987fk0.m29561e(-1, C10987fk0.m29596v0(valueOf, str, obj2));
        } catch (IllegalArgumentException unused) {
            m28649X(abstractC11723kC0, "float", str);
            throw null;
        }
    }

    /* renamed from: M */
    public final InterfaceC0415GM m28638M(Object obj, AQ1 aq1) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        AbstractC10379bz0.m10865q(aq1, "inlineDescriptor");
        if (!AbstractC11855l12.m32123a(aq1)) {
            this.f42974a.add(str);
            return this;
        }
        OB0 mo28650n = mo28650n(str);
        String mo113i = aq1.mo113i();
        if (mo28650n instanceof AbstractC11723kC0) {
            String mo8471a = ((AbstractC11723kC0) mo28650n).mo8471a();
            AbstractC13190tB0 abstractC13190tB0 = this.f42976c;
            AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
            AbstractC10379bz0.m10865q(mo8471a, "source");
            return new KB0(new C12836r12(mo8471a), abstractC13190tB0);
        }
        StringBuilder sb = new StringBuilder("Expected ");
        JF1 jf1 = IF1.f6249a;
        sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
        sb.append(", but had ");
        sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
        AbstractC0804Lz.m4606w(" as the serialized body of ", mo113i, sb, " at element: ");
        sb.append(m28648W(str));
        throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
    }

    /* renamed from: N */
    public final int m28639N(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (mo28650n instanceof AbstractC11723kC0) {
            AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
            try {
                return QB0.m5936d(abstractC11723kC0);
            } catch (IllegalArgumentException unused) {
                m28649X(abstractC11723kC0, C5626m.f40487w, str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        JF1 jf1 = IF1.f6249a;
        sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
        sb.append(", but had ");
        sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
        sb.append(" as the serialized body of int at element: ");
        sb.append(m28648W(str));
        throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
    }

    /* renamed from: O */
    public final long m28640O(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (mo28650n instanceof AbstractC11723kC0) {
            AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
            try {
                C12493ow0 c12493ow0 = QB0.f12289a;
                AbstractC10379bz0.m10865q(abstractC11723kC0, "<this>");
                try {
                    return new C12836r12(abstractC11723kC0.mo8471a()).m10911i();
                } catch (JsonDecodingException e) {
                    throw new NumberFormatException(e.getMessage());
                }
            } catch (IllegalArgumentException unused) {
                m28649X(abstractC11723kC0, Constants.LONG, str);
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Expected ");
        JF1 jf1 = IF1.f6249a;
        sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
        sb.append(", but had ");
        sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
        sb.append(" as the serialized body of long at element: ");
        sb.append(m28648W(str));
        throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
    }

    /* renamed from: P */
    public final short m28641P(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (!(mo28650n instanceof AbstractC11723kC0)) {
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
            sb.append(" as the serialized body of short at element: ");
            sb.append(m28648W(str));
            throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
        }
        AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
        try {
            int m5936d = QB0.m5936d(abstractC11723kC0);
            Short valueOf = (-32768 > m5936d || m5936d > 32767) ? null : Short.valueOf((short) m5936d);
            if (valueOf != null) {
                return valueOf.shortValue();
            }
            m28649X(abstractC11723kC0, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            m28649X(abstractC11723kC0, "short", str);
            throw null;
        }
    }

    /* renamed from: Q */
    public final String m28642Q(Object obj) {
        String str = (String) obj;
        AbstractC10379bz0.m10865q(str, "tag");
        OB0 mo28650n = mo28650n(str);
        if (!(mo28650n instanceof AbstractC11723kC0)) {
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(AbstractC11723kC0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(mo28650n.getClass()).mo8168i());
            sb.append(" as the serialized body of string at element: ");
            sb.append(m28648W(str));
            throw C10987fk0.m29563f(mo28650n.toString(), sb.toString(), -1);
        }
        AbstractC11723kC0 abstractC11723kC0 = (AbstractC11723kC0) mo28650n;
        if (!(abstractC11723kC0 instanceof YB0)) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Expected string value for a non-null key '", str, "', got null literal instead at element: ");
            m4597n.append(m28648W(str));
            throw C10987fk0.m29563f(m28632G().toString(), m4597n.toString(), -1);
        }
        YB0 yb0 = (YB0) abstractC11723kC0;
        if (yb0.f18336a) {
            return yb0.f18338c;
        }
        EB0 eb0 = this.f42976c.f57601a;
        StringBuilder m4597n2 = AbstractC0804Lz.m4597n("String literal for key '", str, "' should be quoted at element: ");
        m4597n2.append(m28648W(str));
        m4597n2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw C10987fk0.m29563f(m28632G().toString(), m4597n2.toString(), -1);
    }

    /* renamed from: R */
    public String mo28643R(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return aq1.mo110f(i);
    }

    /* renamed from: S */
    public final String m28644S(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "<this>");
        String mo28643R = mo28643R(aq1, i);
        AbstractC10379bz0.m10865q(mo28643R, "nestedName");
        return mo28643R;
    }

    /* renamed from: T */
    public abstract OB0 mo28645T();

    /* renamed from: U */
    public final Object m28646U() {
        ArrayList arrayList = this.f42974a;
        Object remove = arrayList.remove(Uv2.m7475H(arrayList));
        this.f42975b = true;
        return remove;
    }

    /* renamed from: V */
    public final String m28647V() {
        ArrayList arrayList = this.f42974a;
        return arrayList.isEmpty() ? "$" : AbstractC8207tz.m34802X0(arrayList, ".", "$.", null, null, 60);
    }

    /* renamed from: W */
    public final String m28648W(String str) {
        AbstractC10379bz0.m10865q(str, "currentTag");
        return m28647V() + FilenameUtils.EXTENSION_SEPARATOR + str;
    }

    /* renamed from: X */
    public final void m28649X(AbstractC11723kC0 abstractC11723kC0, String str, String str2) {
        throw C10987fk0.m29563f(m28632G().toString(), "Failed to parse literal '" + abstractC11723kC0 + "' as " + (E12.m1735v0(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + m28648W(str2), -1);
    }

    @Override // p000.InterfaceC0415GM, p000.InterfaceC7519kC
    /* renamed from: a */
    public final C14084yj1 mo2562a() {
        return this.f42976c.f57602b;
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: b */
    public void mo2186b(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: c */
    public InterfaceC7519kC mo2187c(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        OB0 m28632G = m28632G();
        QF0 mo106b = aq1.mo106b();
        boolean m10859k = AbstractC10379bz0.m10859k(mo106b, H12.f5432g);
        AbstractC13190tB0 abstractC13190tB0 = this.f42976c;
        if (m10859k || (mo106b instanceof AbstractC11169gq1)) {
            String mo113i = aq1.mo113i();
            if (m28632G instanceof C14005yB0) {
                return new C13682wC0(abstractC13190tB0, (C14005yB0) m28632G);
            }
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(C14005yB0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(m28632G.getClass()).mo8168i());
            sb.append(" as the serialized body of ");
            sb.append(mo113i);
            sb.append(" at element: ");
            sb.append(m28647V());
            throw C10987fk0.m29563f(m28632G.toString(), sb.toString(), -1);
        }
        if (!AbstractC10379bz0.m10859k(mo106b, H12.f5433h)) {
            String mo113i2 = aq1.mo113i();
            if (m28632G instanceof C10908fC0) {
                return new C13519vC0(abstractC13190tB0, (C10908fC0) m28632G, this.f42977d, 8);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            JF1 jf12 = IF1.f6249a;
            sb2.append(jf12.mo3768b(C10908fC0.class).mo8168i());
            sb2.append(", but had ");
            sb2.append(jf12.mo3768b(m28632G.getClass()).mo8168i());
            sb2.append(" as the serialized body of ");
            sb2.append(mo113i2);
            sb2.append(" at element: ");
            sb2.append(m28647V());
            throw C10987fk0.m29563f(m28632G.toString(), sb2.toString(), -1);
        }
        AQ1 m9066a = Zo2.m9066a(aq1.mo112h(0), abstractC13190tB0.f57602b);
        QF0 mo106b2 = m9066a.mo106b();
        if ((mo106b2 instanceof AbstractC9607Rr1) || AbstractC10379bz0.m10859k(mo106b2, FQ1.f4233g)) {
            String mo113i3 = aq1.mo113i();
            if (m28632G instanceof C10908fC0) {
                return new C13845xC0(abstractC13190tB0, (C10908fC0) m28632G);
            }
            StringBuilder sb3 = new StringBuilder("Expected ");
            JF1 jf13 = IF1.f6249a;
            sb3.append(jf13.mo3768b(C10908fC0.class).mo8168i());
            sb3.append(", but had ");
            sb3.append(jf13.mo3768b(m28632G.getClass()).mo8168i());
            sb3.append(" as the serialized body of ");
            sb3.append(mo113i3);
            sb3.append(" at element: ");
            sb3.append(m28647V());
            throw C10987fk0.m29563f(m28632G.toString(), sb3.toString(), -1);
        }
        if (!abstractC13190tB0.f57601a.f3193c) {
            throw C10987fk0.m29559d(m9066a);
        }
        String mo113i4 = aq1.mo113i();
        if (m28632G instanceof C14005yB0) {
            return new C13682wC0(abstractC13190tB0, (C14005yB0) m28632G);
        }
        StringBuilder sb4 = new StringBuilder("Expected ");
        JF1 jf14 = IF1.f6249a;
        sb4.append(jf14.mo3768b(C14005yB0.class).mo8168i());
        sb4.append(", but had ");
        sb4.append(jf14.mo3768b(m28632G.getClass()).mo8168i());
        sb4.append(" as the serialized body of ");
        sb4.append(mo113i4);
        sb4.append(" at element: ");
        sb4.append(m28647V());
        throw C10987fk0.m29563f(m28632G.toString(), sb4.toString(), -1);
    }

    @Override // p000.JB0
    /* renamed from: d */
    public final AbstractC13190tB0 mo3751d() {
        return this.f42976c;
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: e */
    public final InterfaceC0415GM mo2188e(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return m28638M(m28644S(c9445Or1, i), c9445Or1.mo112h(i));
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: f */
    public final char mo2190f(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return m28635J(m28644S(c9445Or1, i));
    }

    @Override // p000.JB0
    /* renamed from: g */
    public final OB0 mo3752g() {
        return m28632G();
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: h */
    public final byte mo2192h(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return m28634I(m28644S(c9445Or1, i));
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: i */
    public final String mo2194i(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return m28642Q(m28644S(aq1, i));
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: j */
    public final int mo2195j() {
        return m28639N(m28646U());
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: k */
    public final InterfaceC0415GM mo2196k(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        if (AbstractC8207tz.m34806b1(this.f42974a) != null) {
            return m28638M(m28646U(), aq1);
        }
        return new C12049mC0(this.f42976c, mo28645T(), this.f42977d).mo2196k(aq1);
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: l */
    public final int mo2197l(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return m28639N(m28644S(aq1, i));
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: m */
    public final long mo2198m() {
        return m28640O(m28646U());
    }

    /* renamed from: n */
    public abstract OB0 mo28650n(String str);

    @Override // p000.InterfaceC7519kC
    /* renamed from: o */
    public final Object mo2199o(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        this.f42974a.add(m28644S(aq1, i));
        Object mo2204t = (interfaceC14014yF0.getDescriptor().mo107c() || mo2179C()) ? mo2204t(interfaceC14014yF0) : null;
        if (!this.f42975b) {
            m28646U();
        }
        this.f42975b = false;
        return mo2204t;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: p */
    public final short mo2200p() {
        return m28641P(m28646U());
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: q */
    public final float mo2201q() {
        return m28637L(m28646U());
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: r */
    public final long mo2202r(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return m28640O(m28644S(aq1, i));
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: s */
    public final double mo2203s() {
        return m28636K(m28646U());
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: t */
    public final Object mo2204t(InterfaceC14014yF0 interfaceC14014yF0) {
        String str;
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        if (!(interfaceC14014yF0 instanceof C11332hq1)) {
            return interfaceC14014yF0.deserialize(this);
        }
        AbstractC13190tB0 abstractC13190tB0 = this.f42976c;
        EB0 eb0 = abstractC13190tB0.f57601a;
        C11332hq1 c11332hq1 = (C11332hq1) interfaceC14014yF0;
        String m34110n = AbstractC13019s81.m34110n(abstractC13190tB0, c11332hq1.getDescriptor());
        OB0 m28632G = m28632G();
        String mo113i = c11332hq1.getDescriptor().mo113i();
        if (!(m28632G instanceof C10908fC0)) {
            StringBuilder sb = new StringBuilder("Expected ");
            JF1 jf1 = IF1.f6249a;
            sb.append(jf1.mo3768b(C10908fC0.class).mo8168i());
            sb.append(", but had ");
            sb.append(jf1.mo3768b(m28632G.getClass()).mo8168i());
            sb.append(" as the serialized body of ");
            sb.append(mo113i);
            sb.append(" at element: ");
            sb.append(m28647V());
            throw C10987fk0.m29563f(m28632G.toString(), sb.toString(), -1);
        }
        C10908fC0 c10908fC0 = (C10908fC0) m28632G;
        OB0 ob0 = (OB0) c10908fC0.get(m34110n);
        try {
            if (ob0 != null) {
                AbstractC11723kC0 m5937e = QB0.m5937e(ob0);
                if (!(m5937e instanceof C10255bC0)) {
                    str = m5937e.mo8471a();
                    R81.m6248y((C11332hq1) interfaceC14014yF0, this, str);
                    throw null;
                }
            }
            R81.m6248y((C11332hq1) interfaceC14014yF0, this, str);
            throw null;
        } catch (SerializationException e) {
            String message = e.getMessage();
            AbstractC10379bz0.m10862n(message);
            throw C10987fk0.m29563f(c10908fC0.toString(), message, -1);
        }
        str = null;
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: u */
    public final boolean mo2205u() {
        return m28633H(m28646U());
    }

    @Override // p000.InterfaceC0415GM
    /* renamed from: v */
    public final char mo2206v() {
        return m28635J(m28646U());
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: w */
    public final float mo2207w(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return m28637L(m28644S(aq1, i));
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: y */
    public final short mo2208y(C9445Or1 c9445Or1, int i) {
        AbstractC10379bz0.m10865q(c9445Or1, "descriptor");
        return m28641P(m28644S(c9445Or1, i));
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: z */
    public final Object mo2209z(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        this.f42974a.add(m28644S(aq1, i));
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        Object mo2204t = mo2204t(interfaceC14014yF0);
        if (!this.f42975b) {
            m28646U();
        }
        this.f42975b = false;
        return mo2204t;
    }
}
