package p000;

import android.graphics.RectF;
import android.text.Layout;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: e92, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10738e92 {

    /* renamed from: a */
    public final Z82 f43865a;

    /* renamed from: b */
    public final S21 f43866b;

    /* renamed from: c */
    public final long f43867c;

    /* renamed from: d */
    public final float f43868d;

    /* renamed from: e */
    public final float f43869e;

    /* renamed from: f */
    public final ArrayList f43870f;

    public C10738e92(Z82 z82, S21 s21, long j) {
        this.f43865a = z82;
        this.f43866b = s21;
        this.f43867c = j;
        ArrayList arrayList = s21.f13604h;
        boolean isEmpty = arrayList.isEmpty();
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f43868d = isEmpty ? 0.0f : ((C12132ml1) arrayList.get(0)).f52690a.f43445d.m8457d(0);
        if (!arrayList.isEmpty()) {
            C12132ml1 c12132ml1 = (C12132ml1) AbstractC8207tz.m34804Z0(arrayList);
            f = c12132ml1.f52690a.f43445d.m8457d(r4.f18294g - 1) + c12132ml1.f52695f;
        }
        this.f43869e = f;
        this.f43870f = s21.f13603g;
    }

    /* renamed from: a */
    public final IH1 m29010a(int i) {
        S21 s21 = this.f43866b;
        ArrayList arrayList = s21.f13604h;
        s21.m6615l(i);
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i == ((C8380wd) s21.f13597a.f56938b).f59823b.length() ? Uv2.m7475H(arrayList) : AbstractC12776qh2.m33618L(i, arrayList));
        return c12132ml1.f52690a.f43445d.f18293f.isRtlCharAt(c12132ml1.m32530d(i)) ? IH1.f6271b : IH1.f6270a;
    }

    /* renamed from: b */
    public final C11403iE1 m29011b(int i) {
        float m8462i;
        float m8462i2;
        float m8461h;
        float m8461h2;
        S21 s21 = this.f43866b;
        s21.m6614k(i);
        ArrayList arrayList = s21.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33618L(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        int m32530d = c12132ml1.m32530d(i);
        CharSequence charSequence = c6441da.f43446e;
        if (m32530d < 0 || m32530d >= charSequence.length()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(m32530d, "offset(", ") is out of bounds [0,");
            m4814u.append(charSequence.length());
            m4814u.append(')');
            AbstractC13308tw0.m34767a(m4814u.toString());
        }
        Y82 y82 = c6441da.f43445d;
        Layout layout = y82.f18293f;
        int lineForOffset = layout.getLineForOffset(m32530d);
        float m8460g = y82.m8460g(lineForOffset);
        float m8458e = y82.m8458e(lineForOffset);
        boolean z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean isRtlCharAt = layout.isRtlCharAt(m32530d);
        if (!z || isRtlCharAt) {
            if (z && isRtlCharAt) {
                m8461h = y82.m8462i(m32530d, false);
                m8461h2 = y82.m8462i(m32530d + 1, true);
            } else if (isRtlCharAt) {
                m8461h = y82.m8461h(m32530d, false);
                m8461h2 = y82.m8461h(m32530d + 1, true);
            } else {
                m8462i = y82.m8462i(m32530d, false);
                m8462i2 = y82.m8462i(m32530d + 1, true);
            }
            float f = m8461h;
            m8462i = m8461h2;
            m8462i2 = f;
        } else {
            m8462i = y82.m8461h(m32530d, false);
            m8462i2 = y82.m8461h(m32530d + 1, true);
        }
        RectF rectF = new RectF(m8462i, m8460g, m8462i2, m8458e);
        return c12132ml1.m32527a(new C11403iE1(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    /* renamed from: c */
    public final C11403iE1 m29012c(int i) {
        S21 s21 = this.f43866b;
        ArrayList arrayList = s21.f13604h;
        s21.m6615l(i);
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i == ((C8380wd) s21.f13597a.f56938b).f59823b.length() ? Uv2.m7475H(arrayList) : AbstractC12776qh2.m33618L(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        int m32530d = c12132ml1.m32530d(i);
        CharSequence charSequence = c6441da.f43446e;
        Y82 y82 = c6441da.f43445d;
        if (m32530d < 0 || m32530d > charSequence.length()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(m32530d, "offset(", ") is out of bounds [0,");
            m4814u.append(charSequence.length());
            m4814u.append(']');
            AbstractC13308tw0.m34767a(m4814u.toString());
        }
        float m8461h = y82.m8461h(m32530d, false);
        int lineForOffset = y82.f18293f.getLineForOffset(m32530d);
        return c12132ml1.m32527a(new C11403iE1(m8461h, y82.m8460g(lineForOffset), m8461h, y82.m8458e(lineForOffset)));
    }

    /* renamed from: d */
    public final boolean m29013d() {
        long j = this.f43867c;
        float f = (int) (j >> 32);
        S21 s21 = this.f43866b;
        return f < s21.f13600d || s21.f13599c || ((float) ((int) (j & 4294967295L))) < s21.f13601e;
    }

    /* renamed from: e */
    public final float m29014e(int i) {
        S21 s21 = this.f43866b;
        s21.m6616m(i);
        ArrayList arrayList = s21.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33619M(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        int i2 = i - c12132ml1.f52693d;
        Y82 y82 = c6441da.f43445d;
        return y82.f18293f.getLineLeft(i2) + (i2 == y82.f18294g + (-1) ? y82.f18297j : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10738e92)) {
            return false;
        }
        C10738e92 c10738e92 = (C10738e92) obj;
        return AbstractC10379bz0.m10859k(this.f43865a, c10738e92.f43865a) && this.f43866b.equals(c10738e92.f43866b) && C9024Gx0.m2832a(this.f43867c, c10738e92.f43867c) && this.f43868d == c10738e92.f43868d && this.f43869e == c10738e92.f43869e && AbstractC10379bz0.m10859k(this.f43870f, c10738e92.f43870f);
    }

    /* renamed from: f */
    public final float m29015f(int i) {
        S21 s21 = this.f43866b;
        s21.m6616m(i);
        ArrayList arrayList = s21.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33619M(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        int i2 = i - c12132ml1.f52693d;
        Y82 y82 = c6441da.f43445d;
        return y82.f18293f.getLineRight(i2) + (i2 == y82.f18294g + (-1) ? y82.f18298k : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    /* renamed from: g */
    public final int m29016g(int i) {
        S21 s21 = this.f43866b;
        s21.m6616m(i);
        ArrayList arrayList = s21.f13604h;
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(AbstractC12776qh2.m33619M(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        return c6441da.f43445d.f18293f.getLineStart(i - c12132ml1.f52693d) + c12132ml1.f52691b;
    }

    /* renamed from: h */
    public final IH1 m29017h(int i) {
        S21 s21 = this.f43866b;
        ArrayList arrayList = s21.f13604h;
        s21.m6615l(i);
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i == ((C8380wd) s21.f13597a.f56938b).f59823b.length() ? Uv2.m7475H(arrayList) : AbstractC12776qh2.m33618L(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        int m32530d = c12132ml1.m32530d(i);
        Y82 y82 = c6441da.f43445d;
        return y82.f18293f.getParagraphDirection(y82.f18293f.getLineForOffset(m32530d)) == 1 ? IH1.f6270a : IH1.f6271b;
    }

    public final int hashCode() {
        return this.f43870f.hashCode() + AbstractC8432xM.m35716b(this.f43869e, AbstractC8432xM.m35716b(this.f43868d, AbstractC9327Mm1.m4799f((this.f43866b.hashCode() + (this.f43865a.hashCode() * 31)) * 31, 31, this.f43867c), 31), 31);
    }

    /* renamed from: i */
    public final C6768ia m29018i(int i, int i2) {
        S21 s21 = this.f43866b;
        C8380wd c8380wd = (C8380wd) s21.f13597a.f56938b;
        if (i < 0 || i > i2 || i2 > c8380wd.f59823b.length()) {
            StringBuilder m2533o = GD0.m2533o(i, "Start(", i2, ") or End(", ") is out of range [0..");
            m2533o.append(c8380wd.f59823b.length());
            m2533o.append("), or start > end!");
            AbstractC13308tw0.m34767a(m2533o.toString());
        }
        if (i == i2) {
            return AbstractC7544ka.m32011a();
        }
        C6768ia m32011a = AbstractC7544ka.m32011a();
        AbstractC12776qh2.m33621O(s21.f13604h, AbstractC10369bv2.m10785g(i, i2), new C13003s30(i, i2, 1, m32011a));
        return m32011a;
    }

    /* renamed from: j */
    public final long m29019j(int i) {
        int m9345w;
        int i2;
        int m9344v;
        S21 s21 = this.f43866b;
        ArrayList arrayList = s21.f13604h;
        s21.m6615l(i);
        C12132ml1 c12132ml1 = (C12132ml1) arrayList.get(i == ((C8380wd) s21.f13597a.f56938b).f59823b.length() ? Uv2.m7475H(arrayList) : AbstractC12776qh2.m33618L(i, arrayList));
        C6441da c6441da = c12132ml1.f52690a;
        int m32530d = c12132ml1.m32530d(i);
        C1774aj m8463j = c6441da.f43445d.m8463j();
        if (m8463j.m9343t(m8463j.m9345w(m32530d))) {
            m8463j.m9335c(m32530d);
            m9345w = m32530d;
            while (m9345w != -1 && (!m8463j.m9343t(m9345w) || m8463j.m9339p(m9345w))) {
                m9345w = m8463j.m9345w(m9345w);
            }
        } else {
            m8463j.m9335c(m32530d);
            m9345w = m8463j.m9342s(m32530d) ? (!m8463j.m9340q(m32530d) || m8463j.m9338o(m32530d)) ? m8463j.m9345w(m32530d) : m32530d : m8463j.m9338o(m32530d) ? m8463j.m9345w(m32530d) : -1;
        }
        if (m9345w == -1) {
            m9345w = m32530d;
        }
        if (m8463j.m9339p(m8463j.m9344v(m32530d))) {
            m8463j.m9335c(m32530d);
            i2 = m32530d;
            while (i2 != -1 && (m8463j.m9343t(i2) || !m8463j.m9339p(i2))) {
                i2 = m8463j.m9344v(i2);
            }
        } else {
            m8463j.m9335c(m32530d);
            if (m8463j.m9338o(m32530d)) {
                if (!m8463j.m9340q(m32530d) || m8463j.m9342s(m32530d)) {
                    m9344v = m8463j.m9344v(m32530d);
                    i2 = m9344v;
                } else {
                    i2 = m32530d;
                }
            } else if (m8463j.m9342s(m32530d)) {
                m9344v = m8463j.m9344v(m32530d);
                i2 = m9344v;
            } else {
                i2 = -1;
            }
        }
        if (i2 != -1) {
            m32530d = i2;
        }
        return c12132ml1.m32528b(AbstractC10369bv2.m10785g(m9345w, m32530d), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f43865a + ", multiParagraph=" + this.f43866b + ", size=" + ((Object) C9024Gx0.m2833b(this.f43867c)) + ", firstBaseline=" + this.f43868d + ", lastBaseline=" + this.f43869e + ", placeholderRects=" + this.f43870f + ')';
    }
}
