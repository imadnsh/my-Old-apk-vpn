package p000;

import java.text.BreakIterator;

/* renamed from: K2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0670K2 extends AbstractC0595J2 {

    /* renamed from: e */
    public static C0670K2 f7561e;

    /* renamed from: f */
    public static C0670K2 f7562f;

    /* renamed from: c */
    public final /* synthetic */ int f7563c;

    /* renamed from: d */
    public BreakIterator f7564d;

    public /* synthetic */ C0670K2(int i) {
        this.f7563c = i;
    }

    @Override // p000.AbstractC0595J2
    /* renamed from: e */
    public final int[] mo3727e(int i) {
        switch (this.f7563c) {
            case 0:
                int length = m3731i().length();
                if (length <= 0 || i >= length) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                do {
                    BreakIterator breakIterator = this.f7564d;
                    if (breakIterator == null) {
                        AbstractC10379bz0.m10851d0("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i)) {
                        BreakIterator breakIterator2 = this.f7564d;
                        if (breakIterator2 == null) {
                            AbstractC10379bz0.m10851d0("impl");
                            throw null;
                        }
                        int following = breakIterator2.following(i);
                        if (following == -1) {
                            return null;
                        }
                        return m3730h(i, following);
                    }
                    BreakIterator breakIterator3 = this.f7564d;
                    if (breakIterator3 == null) {
                        AbstractC10379bz0.m10851d0("impl");
                        throw null;
                    }
                    i = breakIterator3.following(i);
                } while (i != -1);
                return null;
            default:
                if (m3731i().length() <= 0 || i >= m3731i().length()) {
                    return null;
                }
                if (i < 0) {
                    i = 0;
                }
                while (!m3950o(i) && (!m3950o(i) || (i != 0 && m3950o(i - 1)))) {
                    BreakIterator breakIterator4 = this.f7564d;
                    if (breakIterator4 == null) {
                        AbstractC10379bz0.m10851d0("impl");
                        throw null;
                    }
                    i = breakIterator4.following(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f7564d;
                if (breakIterator5 == null) {
                    AbstractC10379bz0.m10851d0("impl");
                    throw null;
                }
                int following2 = breakIterator5.following(i);
                if (following2 == -1 || !m3949n(following2)) {
                    return null;
                }
                return m3730h(i, following2);
        }
    }

    @Override // p000.AbstractC0595J2
    /* renamed from: k */
    public final int[] mo3733k(int i) {
        switch (this.f7563c) {
            case 0:
                int length = m3731i().length();
                if (length <= 0 || i <= 0) {
                    return null;
                }
                if (i > length) {
                    i = length;
                }
                do {
                    BreakIterator breakIterator = this.f7564d;
                    if (breakIterator == null) {
                        AbstractC10379bz0.m10851d0("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i)) {
                        BreakIterator breakIterator2 = this.f7564d;
                        if (breakIterator2 == null) {
                            AbstractC10379bz0.m10851d0("impl");
                            throw null;
                        }
                        int preceding = breakIterator2.preceding(i);
                        if (preceding == -1) {
                            return null;
                        }
                        return m3730h(preceding, i);
                    }
                    BreakIterator breakIterator3 = this.f7564d;
                    if (breakIterator3 == null) {
                        AbstractC10379bz0.m10851d0("impl");
                        throw null;
                    }
                    i = breakIterator3.preceding(i);
                } while (i != -1);
                return null;
            default:
                int length2 = m3731i().length();
                if (length2 <= 0 || i <= 0) {
                    return null;
                }
                if (i > length2) {
                    i = length2;
                }
                while (i > 0 && !m3950o(i - 1) && !m3949n(i)) {
                    BreakIterator breakIterator4 = this.f7564d;
                    if (breakIterator4 == null) {
                        AbstractC10379bz0.m10851d0("impl");
                        throw null;
                    }
                    i = breakIterator4.preceding(i);
                    if (i == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = this.f7564d;
                if (breakIterator5 == null) {
                    AbstractC10379bz0.m10851d0("impl");
                    throw null;
                }
                int preceding2 = breakIterator5.preceding(i);
                if (preceding2 == -1 || !m3950o(preceding2)) {
                    return null;
                }
                if (preceding2 == 0 || !m3950o(preceding2 - 1)) {
                    return m3730h(preceding2, i);
                }
                return null;
        }
    }

    /* renamed from: m */
    public final void m3948m(String str) {
        switch (this.f7563c) {
            case 0:
                this.f6810a = str;
                BreakIterator breakIterator = this.f7564d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    AbstractC10379bz0.m10851d0("impl");
                    throw null;
                }
            default:
                this.f6810a = str;
                BreakIterator breakIterator2 = this.f7564d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    AbstractC10379bz0.m10851d0("impl");
                    throw null;
                }
        }
    }

    /* renamed from: n */
    public boolean m3949n(int i) {
        if (i <= 0 || !m3950o(i - 1)) {
            return false;
        }
        return i == m3731i().length() || !m3950o(i);
    }

    /* renamed from: o */
    public boolean m3950o(int i) {
        if (i < 0 || i >= m3731i().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m3731i().codePointAt(i));
    }
}
