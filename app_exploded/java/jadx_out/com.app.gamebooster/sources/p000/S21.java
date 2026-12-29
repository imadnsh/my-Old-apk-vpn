package p000;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S21 {

    /* renamed from: a */
    public final C8097sN f13597a;

    /* renamed from: b */
    public final int f13598b;

    /* renamed from: c */
    public final boolean f13599c;

    /* renamed from: d */
    public final float f13600d;

    /* renamed from: e */
    public final float f13601e;

    /* renamed from: f */
    public final int f13602f;

    /* renamed from: g */
    public final ArrayList f13603g;

    /* renamed from: h */
    public final ArrayList f13604h;

    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.List] */
    public S21(C8097sN c8097sN, long j, int i, int i2) {
        boolean z;
        int i3;
        int m33512g;
        int i4;
        this.f13597a = c8097sN;
        this.f13598b = i;
        if (C7945qE.m33515j(j) != 0 || C7945qE.m33514i(j) != 0) {
            AbstractC13308tw0.m34767a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) c8097sN.f56942f;
        int size = arrayList2.size();
        float f = 0.0f;
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            C12295nl1 c12295nl1 = (C12295nl1) arrayList2.get(i5);
            C6703ha c6703ha = c12295nl1.f53436a;
            int m33513h = C7945qE.m33513h(j);
            if (C7945qE.m33508c(j)) {
                i3 = i5;
                m33512g = C7945qE.m33512g(j) - ((int) Math.ceil(f));
                if (m33512g < 0) {
                    m33512g = 0;
                }
            } else {
                i3 = i5;
                m33512g = C7945qE.m33512g(j);
            }
            C6441da c6441da = new C6441da(c6703ha, this.f13598b - i6, i2, AbstractC8158tE.m34612b(m33513h, m33512g, 5));
            float m28828b = c6441da.m28828b() + f;
            Y82 y82 = c6441da.f43445d;
            int i7 = i6 + y82.f18294g;
            arrayList.add(new C12132ml1(c6441da, c12295nl1.f53437b, c12295nl1.f53438c, i6, i7, f, m28828b));
            if (!y82.f18291d) {
                if (i7 == this.f13598b) {
                    i4 = i3;
                    if (i4 != Uv2.m7475H((ArrayList) this.f13597a.f56942f)) {
                    }
                } else {
                    i4 = i3;
                }
                i5 = i4 + 1;
                i6 = i7;
                f = m28828b;
            }
            z = true;
            i6 = i7;
            f = m28828b;
            break;
        }
        z = false;
        this.f13601e = f;
        this.f13602f = i6;
        this.f13599c = z;
        this.f13604h = arrayList;
        this.f13600d = C7945qE.m33513h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i8);
            ?? r7 = c12132ml1.f52690a.f43447f;
            ArrayList arrayList4 = new ArrayList(r7.size());
            int size3 = ((Collection) r7).size();
            for (int i9 = 0; i9 < size3; i9++) {
                C11403iE1 c11403iE1 = (C11403iE1) r7.get(i9);
                arrayList4.add(c11403iE1 != null ? c12132ml1.m32527a(c11403iE1) : null);
            }
            AbstractC8539yz.m36252x0(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.f13597a.f56939c).size()) {
            int size4 = ((List) this.f13597a.f56939c).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i10 = 0; i10 < size4; i10++) {
                arrayList5.add(null);
            }
            arrayList3 = AbstractC8207tz.m34810f1(arrayList5, arrayList3);
        }
        this.f13603g = arrayList3;
    }

    /* renamed from: i */
    public static void m6604i(S21 s21, InterfaceC8202tu interfaceC8202tu, long j, C13064sS1 c13064sS1, C13506v72 c13506v72, AbstractC0626JW abstractC0626JW) {
        interfaceC8202tu.mo28761n();
        ArrayList arrayList = s21.f13604h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i);
            c12132ml1.f52690a.m28832f(interfaceC8202tu, j, c13064sS1, c13506v72, abstractC0626JW);
            interfaceC8202tu.mo28753f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c12132ml1.f52690a.m28828b());
        }
        interfaceC8202tu.mo28755h();
    }

    /* renamed from: j */
    public static void m6605j(S21 s21, InterfaceC8202tu interfaceC8202tu, AbstractC1191Rq abstractC1191Rq, float f, C13064sS1 c13064sS1, C13506v72 c13506v72, AbstractC0626JW abstractC0626JW) {
        interfaceC8202tu.mo28761n();
        ArrayList arrayList = s21.f13604h;
        if (arrayList.size() <= 1) {
            IK1.m3474W(s21, interfaceC8202tu, abstractC1191Rq, f, c13064sS1, c13506v72, abstractC0626JW);
        } else if (abstractC1191Rq instanceof AX1) {
            IK1.m3474W(s21, interfaceC8202tu, abstractC1191Rq, f, c13064sS1, c13506v72, abstractC0626JW);
        } else {
            if (!(abstractC1191Rq instanceof AbstractC12738qS1)) {
                throw new NoWhenBranchMatchedException();
            }
            int size = arrayList.size();
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i = 0; i < size; i++) {
                C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i);
                f3 += c12132ml1.f52690a.m28828b();
                f2 = Math.max(f2, c12132ml1.f52690a.m28830d());
            }
            Shader mo36438createShaderuvyYCjk = ((AbstractC12738qS1) abstractC1191Rq).mo36438createShaderuvyYCjk((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L));
            Matrix matrix = new Matrix();
            mo36438createShaderuvyYCjk.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C6441da c6441da = ((C12132ml1) arrayList.get(i2)).f52690a;
                c6441da.m28833g(interfaceC8202tu, new C1254Sq(mo36438createShaderuvyYCjk), f, c13064sS1, c13506v72, abstractC0626JW);
                interfaceC8202tu.mo28753f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c6441da.m28828b());
                matrix.setTranslate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -c6441da.m28828b());
                mo36438createShaderuvyYCjk.setLocalMatrix(matrix);
            }
        }
        interfaceC8202tu.mo28755h();
    }

    /* renamed from: a */
    public final void m6606a(long j, float[] fArr) {
        m6614k(C13512v92.m35091f(j));
        m6615l(C13512v92.m35090e(j));
        WE1 we1 = new WE1();
        we1.f16818a = 0;
        AbstractC12776qh2.m33621O(this.f13604h, j, new C0055Ap(j, fArr, we1, new VE1()));
    }

    /* renamed from: b */
    public final float m6607b(int i) {
        m6616m(i);
        ArrayList arrayList = this.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33619M(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        return c6441da.f43445d.m8458e(i - c12132ml1.f52693d) + c12132ml1.f52695f;
    }

    /* renamed from: c */
    public final int m6608c(int i, boolean z) {
        int m8459f;
        m6616m(i);
        ArrayList arrayList = this.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33619M(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        int i2 = i - c12132ml1.f52693d;
        Y82 y82 = c6441da.f43445d;
        if (z) {
            Layout layout = y82.f18293f;
            ThreadLocal threadLocal = AbstractC11064g92.f45403a;
            if (layout.getEllipsisCount(i2) <= 0 || y82.f18289b != TextUtils.TruncateAt.END) {
                O02 m8456c = y82.m8456c();
                Layout layout2 = (Layout) m8456c.f10593a;
                m8459f = m8456c.m5098g(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                m8459f = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            m8459f = y82.m8459f(i2);
        }
        return m8459f + c12132ml1.f52691b;
    }

    /* renamed from: d */
    public final int m6609d(int i) {
        int length = ((C8380wd) this.f13597a.f56938b).f59823b.length();
        ArrayList arrayList = this.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i >= length ? Uv2.m7475H(arrayList) : i < 0 ? 0 : AbstractC12776qh2.m33618L(i, arrayList));
        return c12132ml1.f52690a.f43445d.f18293f.getLineForOffset(c12132ml1.m32530d(i)) + c12132ml1.f52693d;
    }

    /* renamed from: e */
    public final int m6610e(float f) {
        ArrayList arrayList = this.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33620N(arrayList, f));
        int i = c12132ml1.f52692c - c12132ml1.f52691b;
        int i2 = c12132ml1.f52693d;
        if (i == 0) {
            return i2;
        }
        C6441da c6441da = c12132ml1.f52690a;
        float f2 = f - c12132ml1.f52695f;
        Y82 y82 = c6441da.f43445d;
        return y82.f18293f.getLineForVertical(((int) f2) - y82.f18295h) + i2;
    }

    /* renamed from: f */
    public final float m6611f(int i) {
        m6616m(i);
        ArrayList arrayList = this.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33619M(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        return c6441da.f43445d.m8460g(i - c12132ml1.f52693d) + c12132ml1.f52695f;
    }

    /* renamed from: g */
    public final int m6612g(long j) {
        int i = (int) (j & 4294967295L);
        float intBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33620N(arrayList, intBitsToFloat));
        int i2 = c12132ml1.f52692c;
        int i3 = c12132ml1.f52691b;
        if (i2 - i3 == 0) {
            return i3;
        }
        C6441da c6441da = c12132ml1.f52690a;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat(i) - c12132ml1.f52695f;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32);
        Y82 y82 = c6441da.f43445d;
        int lineForVertical = y82.f18293f.getLineForVertical(((int) Float.intBitsToFloat((int) (4294967295L & floatToRawIntBits))) - y82.f18295h);
        return y82.f18293f.getOffsetForHorizontal(lineForVertical, (y82.m8455b(lineForVertical) * (-1)) + Float.intBitsToFloat((int) (floatToRawIntBits >> 32))) + i3;
    }

    /* renamed from: h */
    public final long m6613h(C11403iE1 c11403iE1, int i, C12732qP1 c12732qP1) {
        long j;
        long j2;
        float f = c11403iE1.f47006b;
        ArrayList arrayList = this.f13604h;
        int m33620N = AbstractC12776qh2.m33620N(arrayList, f);
        float f2 = ((C12132ml1) arrayList.get(m33620N)).f52696g;
        float f3 = c11403iE1.f47008d;
        if (f2 >= f3 || m33620N == Uv2.m7475H(arrayList)) {
            C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(m33620N);
            return c12132ml1.m32528b(c12132ml1.f52690a.m28829c(c12132ml1.m32529c(c11403iE1), i, c12732qP1), true);
        }
        int m33620N2 = AbstractC12776qh2.m33620N(arrayList, f3);
        long j3 = C13512v92.f58875b;
        while (true) {
            j = C13512v92.f58875b;
            if (!C13512v92.m35087b(j3, j) || m33620N > m33620N2) {
                break;
            }
            C12132ml1 c12132ml12 = (C12132ml1) arrayList.get(m33620N);
            j3 = c12132ml12.m32528b(c12132ml12.f52690a.m28829c(c12132ml12.m32529c(c11403iE1), i, c12732qP1), true);
            m33620N++;
        }
        if (C13512v92.m35087b(j3, j)) {
            return j;
        }
        while (true) {
            j2 = C13512v92.f58875b;
            if (!C13512v92.m35087b(j, j2) || m33620N > m33620N2) {
                break;
            }
            C12132ml1 c12132ml13 = (C12132ml1) arrayList.get(m33620N2);
            j = c12132ml13.m32528b(c12132ml13.f52690a.m28829c(c12132ml13.m32529c(c11403iE1), i, c12732qP1), true);
            m33620N2--;
        }
        return C13512v92.m35087b(j, j2) ? j3 : AbstractC10369bv2.m10785g((int) (j3 >> 32), (int) (4294967295L & j));
    }

    /* renamed from: k */
    public final void m6614k(int i) {
        boolean z = false;
        C8097sN c8097sN = this.f13597a;
        if (i >= 0 && i < ((C8380wd) c8097sN.f56938b).f59823b.length()) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "offset(", ") is out of bounds [0, ");
        m4814u.append(((C8380wd) c8097sN.f56938b).f59823b.length());
        m4814u.append(')');
        AbstractC13308tw0.m34767a(m4814u.toString());
    }

    /* renamed from: l */
    public final void m6615l(int i) {
        boolean z = false;
        C8097sN c8097sN = this.f13597a;
        if (i >= 0 && i <= ((C8380wd) c8097sN.f56938b).f59823b.length()) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "offset(", ") is out of bounds [0, ");
        m4814u.append(((C8380wd) c8097sN.f56938b).f59823b.length());
        m4814u.append(']');
        AbstractC13308tw0.m34767a(m4814u.toString());
    }

    /* renamed from: m */
    public final void m6616m(int i) {
        boolean z = false;
        int i2 = this.f13602f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        AbstractC13308tw0.m34767a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')');
    }
}
