package p000;

import com.google.gson.stream.MalformedJsonException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import org.apache.commons.p027io.FilenameUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CC0 extends C12541pC0 {

    /* renamed from: e */
    public static final C14170zC0 f1723e = new C14170zC0();

    /* renamed from: f */
    public static final Object f1724f = new Object();

    /* renamed from: a */
    public Object[] f1725a;

    /* renamed from: b */
    public int f1726b;

    /* renamed from: c */
    public String[] f1727c;

    /* renamed from: d */
    public int[] f1728d;

    public CC0(PB0 pb0) {
        super(f1723e);
        this.f1725a = new Object[32];
        this.f1726b = 0;
        this.f1727c = new String[32];
        this.f1728d = new int[32];
        m1134m0(pb0);
    }

    @Override // p000.C12541pC0
    public final void beginArray() {
        m1128g0(EnumC13193tC0.f57607a);
        m1134m0(((C14167zB0) m1132k0()).f61712a.iterator());
        this.f1728d[this.f1726b - 1] = 0;
    }

    @Override // p000.C12541pC0
    public final void beginObject() {
        m1128g0(EnumC13193tC0.f57609c);
        m1134m0(((PO0) ((C11071gC0) m1132k0()).f45433a.entrySet()).iterator());
    }

    @Override // p000.C12541pC0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f1725a = new Object[]{f1724f};
        this.f1726b = 1;
    }

    @Override // p000.C12541pC0
    public final void endArray() {
        m1128g0(EnumC13193tC0.f57608b);
        m1133l0();
        m1133l0();
        int i = this.f1726b;
        if (i > 0) {
            int[] iArr = this.f1728d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p000.C12541pC0
    public final void endObject() {
        m1128g0(EnumC13193tC0.f57610d);
        this.f1727c[this.f1726b - 1] = null;
        m1133l0();
        m1133l0();
        int i = this.f1726b;
        if (i > 0) {
            int[] iArr = this.f1728d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    /* renamed from: g0 */
    public final void m1128g0(EnumC13193tC0 enumC13193tC0) {
        if (peek() == enumC13193tC0) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC13193tC0 + " but was " + peek() + m1130i0());
    }

    @Override // p000.C12541pC0
    public final String getPath() {
        return m1129h0(false);
    }

    @Override // p000.C12541pC0
    public final String getPreviousPath() {
        return m1129h0(true);
    }

    /* renamed from: h0 */
    public final String m1129h0(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.f1726b;
            if (i >= i2) {
                return sb.toString();
            }
            Object[] objArr = this.f1725a;
            Object obj = objArr[i];
            if (obj instanceof C14167zB0) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = this.f1728d[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                }
            } else if ((obj instanceof C11071gC0) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                String str = this.f1727c[i];
                if (str != null) {
                    sb.append(str);
                }
            }
            i++;
        }
    }

    @Override // p000.C12541pC0
    public final boolean hasNext() {
        EnumC13193tC0 peek = peek();
        return (peek == EnumC13193tC0.f57610d || peek == EnumC13193tC0.f57608b || peek == EnumC13193tC0.f57616j) ? false : true;
    }

    /* renamed from: i0 */
    public final String m1130i0() {
        return " at path " + m1129h0(false);
    }

    /* renamed from: j0 */
    public final String m1131j0(boolean z) {
        m1128g0(EnumC13193tC0.f57611e);
        Map.Entry entry = (Map.Entry) ((Iterator) m1132k0()).next();
        String str = (String) entry.getKey();
        this.f1727c[this.f1726b - 1] = z ? "<skipped>" : str;
        m1134m0(entry.getValue());
        return str;
    }

    /* renamed from: k0 */
    public final Object m1132k0() {
        return this.f1725a[this.f1726b - 1];
    }

    /* renamed from: l0 */
    public final Object m1133l0() {
        Object[] objArr = this.f1725a;
        int i = this.f1726b - 1;
        this.f1726b = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* renamed from: m0 */
    public final void m1134m0(Object obj) {
        int i = this.f1726b;
        Object[] objArr = this.f1725a;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.f1725a = Arrays.copyOf(objArr, i2);
            this.f1728d = Arrays.copyOf(this.f1728d, i2);
            this.f1727c = (String[]) Arrays.copyOf(this.f1727c, i2);
        }
        Object[] objArr2 = this.f1725a;
        int i3 = this.f1726b;
        this.f1726b = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // p000.C12541pC0
    public final boolean nextBoolean() {
        m1128g0(EnumC13193tC0.f57614h);
        boolean mo5554b = ((C11886lC0) m1133l0()).mo5554b();
        int i = this.f1726b;
        if (i > 0) {
            int[] iArr = this.f1728d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return mo5554b;
    }

    @Override // p000.C12541pC0
    public final double nextDouble() {
        EnumC13193tC0 peek = peek();
        EnumC13193tC0 enumC13193tC0 = EnumC13193tC0.f57613g;
        if (peek != enumC13193tC0 && peek != EnumC13193tC0.f57612f) {
            throw new IllegalStateException("Expected " + enumC13193tC0 + " but was " + peek + m1130i0());
        }
        double m32158q = ((C11886lC0) m1132k0()).m32158q();
        if (!isLenient() && (Double.isNaN(m32158q) || Double.isInfinite(m32158q))) {
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + m32158q);
        }
        m1133l0();
        int i = this.f1726b;
        if (i > 0) {
            int[] iArr = this.f1728d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m32158q;
    }

    @Override // p000.C12541pC0
    public final int nextInt() {
        EnumC13193tC0 peek = peek();
        EnumC13193tC0 enumC13193tC0 = EnumC13193tC0.f57613g;
        if (peek != enumC13193tC0 && peek != EnumC13193tC0.f57612f) {
            throw new IllegalStateException("Expected " + enumC13193tC0 + " but was " + peek + m1130i0());
        }
        int mo5555d = ((C11886lC0) m1132k0()).mo5555d();
        m1133l0();
        int i = this.f1726b;
        if (i > 0) {
            int[] iArr = this.f1728d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return mo5555d;
    }

    @Override // p000.C12541pC0
    public final long nextLong() {
        EnumC13193tC0 peek = peek();
        EnumC13193tC0 enumC13193tC0 = EnumC13193tC0.f57613g;
        if (peek != enumC13193tC0 && peek != EnumC13193tC0.f57612f) {
            throw new IllegalStateException("Expected " + enumC13193tC0 + " but was " + peek + m1130i0());
        }
        long mo5559l = ((C11886lC0) m1132k0()).mo5559l();
        m1133l0();
        int i = this.f1726b;
        if (i > 0) {
            int[] iArr = this.f1728d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return mo5559l;
    }

    @Override // p000.C12541pC0
    public final String nextName() {
        return m1131j0(false);
    }

    @Override // p000.C12541pC0
    public final void nextNull() {
        m1128g0(EnumC13193tC0.f57615i);
        m1133l0();
        int i = this.f1726b;
        if (i > 0) {
            int[] iArr = this.f1728d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p000.C12541pC0
    public final String nextString() {
        EnumC13193tC0 peek = peek();
        EnumC13193tC0 enumC13193tC0 = EnumC13193tC0.f57612f;
        if (peek != enumC13193tC0 && peek != EnumC13193tC0.f57613g) {
            throw new IllegalStateException("Expected " + enumC13193tC0 + " but was " + peek + m1130i0());
        }
        String mo5561n = ((C11886lC0) m1133l0()).mo5561n();
        int i = this.f1726b;
        if (i > 0) {
            int[] iArr = this.f1728d;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return mo5561n;
    }

    @Override // p000.C12541pC0
    public final EnumC13193tC0 peek() {
        if (this.f1726b == 0) {
            return EnumC13193tC0.f57616j;
        }
        Object m1132k0 = m1132k0();
        if (m1132k0 instanceof Iterator) {
            boolean z = this.f1725a[this.f1726b - 2] instanceof C11071gC0;
            Iterator it = (Iterator) m1132k0;
            if (!it.hasNext()) {
                return z ? EnumC13193tC0.f57610d : EnumC13193tC0.f57608b;
            }
            if (z) {
                return EnumC13193tC0.f57611e;
            }
            m1134m0(it.next());
            return peek();
        }
        if (m1132k0 instanceof C11071gC0) {
            return EnumC13193tC0.f57609c;
        }
        if (m1132k0 instanceof C14167zB0) {
            return EnumC13193tC0.f57607a;
        }
        if (m1132k0 instanceof C11886lC0) {
            Serializable serializable = ((C11886lC0) m1132k0).f51401a;
            if (serializable instanceof String) {
                return EnumC13193tC0.f57612f;
            }
            if (serializable instanceof Boolean) {
                return EnumC13193tC0.f57614h;
            }
            if (serializable instanceof Number) {
                return EnumC13193tC0.f57613g;
            }
            throw new AssertionError();
        }
        if (m1132k0 instanceof C10418cC0) {
            return EnumC13193tC0.f57615i;
        }
        if (m1132k0 == f1724f) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new MalformedJsonException("Custom JsonElement subclass " + m1132k0.getClass().getName() + " is not supported");
    }

    @Override // p000.C12541pC0
    public final void skipValue() {
        int ordinal = peek().ordinal();
        if (ordinal == 1) {
            endArray();
            return;
        }
        if (ordinal != 9) {
            if (ordinal == 3) {
                endObject();
                return;
            }
            if (ordinal == 4) {
                m1131j0(true);
                return;
            }
            m1133l0();
            int i = this.f1726b;
            if (i > 0) {
                int[] iArr = this.f1728d;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
        }
    }

    @Override // p000.C12541pC0
    public final String toString() {
        return CC0.class.getSimpleName() + m1130i0();
    }
}
