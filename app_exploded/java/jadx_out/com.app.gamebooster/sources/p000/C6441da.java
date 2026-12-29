package p000;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.SegmentFinder;
import android.text.TextPaint;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: da */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6441da {

    /* renamed from: a */
    public final C6703ha f43442a;

    /* renamed from: b */
    public final int f43443b;

    /* renamed from: c */
    public final long f43444c;

    /* renamed from: d */
    public final Y82 f43445d;

    /* renamed from: e */
    public final CharSequence f43446e;

    /* renamed from: f */
    public final Object f43447f;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0275  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C6441da(p000.C6703ha r21, int r22, int r23, long r24) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6441da.<init>(ha, int, int, long):void");
    }

    /* renamed from: a */
    public final Y82 m28827a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        C8737Bo1 c8737Bo1;
        float m28830d = m28830d();
        C6703ha c6703ha = this.f43442a;
        C6507eb c6507eb = c6703ha.f46371g;
        int i8 = c6703ha.f46376l;
        C11738kJ0 c11738kJ0 = c6703ha.f46373i;
        F92 f92 = c6703ha.f46366b;
        C6506ea c6506ea = AbstractC6573fa.f45051a;
        C9817Vo1 c9817Vo1 = f92.f4062c;
        return new Y82(charSequence, m28830d, c6507eb, i, truncateAt, i8, (c9817Vo1 == null || (c8737Bo1 = c9817Vo1.f16492b) == null) ? false : c8737Bo1.f1301a, i3, i5, i6, i7, i4, i2, c11738kJ0);
    }

    /* renamed from: b */
    public final float m28828b() {
        return this.f43445d.m8454a();
    }

    /* JADX WARN: Type inference failed for: r13v26, types: [J9] */
    /* renamed from: c */
    public final long m28829c(C11403iE1 c11403iE1, int i, C12732qP1 c12732qP1) {
        InterfaceC10610dP1 c12450oi0;
        int i2;
        int[] iArr;
        SegmentFinder m10964g;
        RectF m10774M = AbstractC10369bv2.m10774M(c11403iE1);
        boolean z = i != 0 && i == 1;
        final C2025ca c2025ca = new C2025ca(c12732qP1, 0);
        Y82 y82 = this.f43445d;
        TextPaint textPaint = y82.f18288a;
        Layout layout = y82.f18293f;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            if (z) {
                m10964g = new C0108Be(new HU1(layout.getText(), y82.m8463j()));
            } else {
                AbstractC1994c6.m10967j();
                m10964g = AbstractC1994c6.m10964g(AbstractC1994c6.m10963f(layout.getText(), textPaint));
            }
            iArr = layout.getRangeForRect(m10774M, m10964g, new Layout.TextInclusionStrategy() { // from class: J9
                @Override // android.text.Layout.TextInclusionStrategy
                public final boolean isSegmentInside(RectF rectF, RectF rectF2) {
                    return ((Boolean) C2025ca.this.invoke(rectF, rectF2)).booleanValue();
                }
            });
        } else {
            O02 m8456c = y82.m8456c();
            if (z) {
                c12450oi0 = new HU1(layout.getText(), y82.m8463j());
            } else {
                CharSequence text = layout.getText();
                c12450oi0 = i3 >= 29 ? new C12450oi0(text, textPaint) : new C12614pi0(text);
            }
            InterfaceC10610dP1 interfaceC10610dP1 = c12450oi0;
            int lineForVertical = layout.getLineForVertical((int) m10774M.top);
            if (m10774M.top <= y82.m8458e(lineForVertical) || (lineForVertical = lineForVertical + 1) < y82.f18294g) {
                int i4 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) m10774M.bottom);
                if (lineForVertical2 != 0 || m10774M.bottom >= y82.m8460g(0)) {
                    int m1305U = Cg2.m1305U(y82, layout, m8456c, i4, m10774M, interfaceC10610dP1, c2025ca, true);
                    while (true) {
                        i2 = i4;
                        if (m1305U != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i4 = i2 + 1;
                        m1305U = Cg2.m1305U(y82, layout, m8456c, i4, m10774M, interfaceC10610dP1, c2025ca, true);
                    }
                    if (m1305U != -1) {
                        int i5 = lineForVertical2;
                        int m1305U2 = Cg2.m1305U(y82, layout, m8456c, i5, m10774M, interfaceC10610dP1, c2025ca, false);
                        while (m1305U2 == -1 && i2 < i5) {
                            i5--;
                            m1305U2 = Cg2.m1305U(y82, layout, m8456c, i5, m10774M, interfaceC10610dP1, c2025ca, false);
                        }
                        if (m1305U2 != -1) {
                            iArr = new int[]{interfaceC10610dP1.mo3199b(m1305U + 1), interfaceC10610dP1.mo3202e(m1305U2 - 1)};
                        }
                    }
                }
            }
            iArr = null;
        }
        return iArr == null ? C13512v92.f58875b : AbstractC10369bv2.m10785g(iArr[0], iArr[1]);
    }

    /* renamed from: d */
    public final float m28830d() {
        return C7945qE.m33513h(this.f43444c);
    }

    /* renamed from: e */
    public final void m28831e(InterfaceC8202tu interfaceC8202tu) {
        Canvas m29000a = AbstractC6476e8.m29000a(interfaceC8202tu);
        Y82 y82 = this.f43445d;
        if (y82.f18291d) {
            m29000a.save();
            m29000a.clipRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, m28830d(), m28828b());
        }
        int i = y82.f18295h;
        if (m29000a.getClipBounds(y82.f18303p)) {
            if (i != 0) {
                m29000a.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i);
            }
            ThreadLocal threadLocal = AbstractC11064g92.f45403a;
            Object obj = threadLocal.get();
            if (obj == null) {
                obj = new L62();
                threadLocal.set(obj);
            }
            L62 l62 = (L62) obj;
            l62.f8435a = m29000a;
            try {
                y82.f18293f.draw(l62);
                if (i != 0) {
                    m29000a.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (-1) * i);
                }
            } finally {
                l62.f8435a = null;
            }
        }
        if (y82.f18291d) {
            m29000a.restore();
        }
    }

    /* renamed from: f */
    public final void m28832f(InterfaceC8202tu interfaceC8202tu, long j, C13064sS1 c13064sS1, C13506v72 c13506v72, AbstractC0626JW abstractC0626JW) {
        C6507eb c6507eb = this.f43442a.f46371g;
        int i = c6507eb.f44243c;
        c6507eb.m29157d(j);
        c6507eb.m29159f(c13064sS1);
        c6507eb.m29160g(c13506v72);
        c6507eb.m29158e(abstractC0626JW);
        c6507eb.m29155b(3);
        m28831e(interfaceC8202tu);
        c6507eb.m29155b(i);
    }

    /* renamed from: g */
    public final void m28833g(InterfaceC8202tu interfaceC8202tu, AbstractC1191Rq abstractC1191Rq, float f, C13064sS1 c13064sS1, C13506v72 c13506v72, AbstractC0626JW abstractC0626JW) {
        C6507eb c6507eb = this.f43442a.f46371g;
        int i = c6507eb.f44243c;
        float m28830d = m28830d();
        float m28828b = m28828b();
        c6507eb.m29156c(abstractC1191Rq, (Float.floatToRawIntBits(m28828b) & 4294967295L) | (Float.floatToRawIntBits(m28830d) << 32), f);
        c6507eb.m29159f(c13064sS1);
        c6507eb.m29160g(c13506v72);
        c6507eb.m29158e(abstractC0626JW);
        c6507eb.m29155b(3);
        m28831e(interfaceC8202tu);
        c6507eb.m29155b(i);
    }
}
