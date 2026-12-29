package p000;

import androidx.media3.common.TrackGroup;

/* renamed from: kQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7533kQ extends AbstractC7674mQ implements Comparable {

    /* renamed from: e */
    public final int f50826e;

    /* renamed from: f */
    public final boolean f50827f;

    /* renamed from: g */
    public final boolean f50828g;

    /* renamed from: h */
    public final boolean f50829h;

    /* renamed from: i */
    public final int f50830i;

    /* renamed from: j */
    public final int f50831j;

    /* renamed from: k */
    public final int f50832k;

    /* renamed from: l */
    public final int f50833l;

    /* renamed from: m */
    public final boolean f50834m;

    public C7533kQ(int i, TrackGroup trackGroup, int i2, C6693hQ c6693hQ, int i3, String str) {
        super(i, trackGroup, i2);
        int i4;
        int i5 = 0;
        this.f50827f = UG1.m7297a(i3, false);
        int i6 = this.f52464d.selectionFlags & (~c6693hQ.ignoredTextSelectionFlags);
        this.f50828g = (i6 & 1) != 0;
        this.f50829h = (i6 & 2) != 0;
        AbstractC12315ns0 m32846u = c6693hQ.preferredTextLanguages.isEmpty() ? AbstractC12315ns0.m32846u("") : c6693hQ.preferredTextLanguages;
        int i7 = 0;
        while (true) {
            if (i7 >= m32846u.size()) {
                i4 = 0;
                i7 = Integer.MAX_VALUE;
                break;
            } else {
                i4 = C7804oQ.m32985c(this.f52464d, (String) m32846u.get(i7), c6693hQ.selectUndeterminedTextLanguage);
                if (i4 > 0) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.f50830i = i7;
        this.f50831j = i4;
        int i8 = this.f52464d.roleFlags;
        int i9 = c6693hQ.preferredTextRoleFlags;
        AbstractC8883Eg1 abstractC8883Eg1 = C7804oQ.f53974j;
        int bitCount = (i8 == 0 || i8 != i9) ? Integer.bitCount(i8 & i9) : Integer.MAX_VALUE;
        this.f50832k = bitCount;
        this.f50834m = (this.f52464d.roleFlags & 1088) != 0;
        int m32985c = C7804oQ.m32985c(this.f52464d, str, C7804oQ.m32986f(str) == null);
        this.f50833l = m32985c;
        boolean z = i4 > 0 || (c6693hQ.preferredTextLanguages.isEmpty() && bitCount > 0) || this.f50828g || (this.f50829h && m32985c > 0);
        if (UG1.m7297a(i3, c6693hQ.f46289f) && z) {
            i5 = 1;
        }
        this.f50826e = i5;
    }

    @Override // p000.AbstractC7674mQ
    /* renamed from: a */
    public final int mo28815a() {
        return this.f50826e;
    }

    @Override // p000.AbstractC7674mQ
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ boolean mo28816b(AbstractC7674mQ abstractC7674mQ) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C7533kQ c7533kQ) {
        AbstractC0817MA mo4081c = AbstractC0817MA.f9205a.mo4081c(this.f50827f, c7533kQ.f50827f);
        Integer valueOf = Integer.valueOf(this.f50830i);
        Integer valueOf2 = Integer.valueOf(c7533kQ.f50830i);
        X61 x61 = X61.f17411b;
        X61 x612 = X61.f17412c;
        AbstractC0817MA mo4080b = mo4081c.mo4080b(valueOf, valueOf2, x612);
        int i = c7533kQ.f50831j;
        int i2 = this.f50831j;
        AbstractC0817MA mo4079a = mo4080b.mo4079a(i2, i);
        int i3 = c7533kQ.f50832k;
        int i4 = this.f50832k;
        AbstractC0817MA mo4081c2 = mo4079a.mo4079a(i4, i3).mo4081c(this.f50828g, c7533kQ.f50828g);
        Boolean valueOf3 = Boolean.valueOf(this.f50829h);
        Boolean valueOf4 = Boolean.valueOf(c7533kQ.f50829h);
        if (i2 != 0) {
            x61 = x612;
        }
        AbstractC0817MA mo4079a2 = mo4081c2.mo4080b(valueOf3, valueOf4, x61).mo4079a(this.f50833l, c7533kQ.f50833l);
        if (i4 == 0) {
            mo4079a2 = mo4079a2.mo4082d(this.f50834m, c7533kQ.f50834m);
        }
        return mo4079a2.mo4083e();
    }
}
