package p000;

import android.text.Layout;
import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* renamed from: Ap */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0055Ap implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f523a = 1;

    /* renamed from: b */
    public final /* synthetic */ long f524b;

    /* renamed from: c */
    public final /* synthetic */ Object f525c;

    /* renamed from: d */
    public final /* synthetic */ Serializable f526d;

    /* renamed from: e */
    public final /* synthetic */ Object f527e;

    public /* synthetic */ C0055Ap(long j, float[] fArr, WE1 we1, VE1 ve1) {
        this.f524b = j;
        this.f525c = fArr;
        this.f526d = we1;
        this.f527e = ve1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float[] fArr;
        long j;
        C6441da c6441da;
        int i;
        float m8672a;
        float m8672a2;
        switch (this.f523a) {
            case 0:
                C11403iE1 c11403iE1 = (C11403iE1) this.f525c;
                YE1 ye1 = (YE1) this.f526d;
                long j2 = this.f524b;
                AbstractC0262Dz abstractC0262Dz = (AbstractC0262Dz) this.f527e;
                C13697wJ0 c13697wJ0 = (C13697wJ0) ((InterfaceC0683KE) obj);
                c13697wJ0.m35344a();
                float f = c11403iE1.f47005a;
                float f2 = c11403iE1.f47006b;
                C8333vu c8333vu = c13697wJ0.f59631a;
                ((Q71) c8333vu.f59386b.f5793a).m5887I(f, f2);
                try {
                    InterfaceC0562IW.m3583d(c13697wJ0, (InterfaceC9928Xq0) ye1.f18428a, j2, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, abstractC0262Dz, 0, 890);
                    break;
                } finally {
                    ((Q71) c8333vu.f59386b.f5793a).m5887I(-f, -f2);
                }
            default:
                float[] fArr2 = (float[]) this.f525c;
                WE1 we1 = (WE1) this.f526d;
                VE1 ve1 = (VE1) this.f527e;
                C12132ml1 c12132ml1 = (C12132ml1) obj;
                int i2 = c12132ml1.f52691b;
                C6441da c6441da2 = c12132ml1.f52690a;
                int i3 = c12132ml1.f52692c;
                long j3 = this.f524b;
                int m35091f = i2 > C13512v92.m35091f(j3) ? c12132ml1.f52691b : C13512v92.m35091f(j3);
                if (i3 >= C13512v92.m35090e(j3)) {
                    i3 = C13512v92.m35090e(j3);
                }
                long m10785g = AbstractC10369bv2.m10785g(c12132ml1.m32530d(m35091f), c12132ml1.m32530d(i3));
                int i4 = we1.f16818a;
                Y82 y82 = c6441da2.f43445d;
                int m35091f2 = C13512v92.m35091f(m10785g);
                int m35090e = C13512v92.m35090e(m10785g);
                Layout layout = y82.f18293f;
                int length = layout.getText().length();
                if (m35091f2 < 0) {
                    AbstractC13308tw0.m34767a("startOffset must be > 0");
                }
                if (m35091f2 >= length) {
                    AbstractC13308tw0.m34767a("startOffset must be less than text length");
                }
                if (m35090e <= m35091f2) {
                    AbstractC13308tw0.m34767a("endOffset must be greater than startOffset");
                }
                if (m35090e > length) {
                    AbstractC13308tw0.m34767a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i4 < (m35090e - m35091f2) * 4) {
                    AbstractC13308tw0.m34767a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(m35091f2);
                int lineForOffset2 = layout.getLineForOffset(m35090e - 1);
                C9970Yk0 c9970Yk0 = new C9970Yk0(y82);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        fArr = fArr2;
                        int m8459f = y82.m8459f(lineForOffset);
                        int max = Math.max(m35091f2, lineStart);
                        int min = Math.min(m35090e, m8459f);
                        float m8460g = y82.m8460g(lineForOffset);
                        float m8458e = y82.m8458e(lineForOffset);
                        j = m10785g;
                        c6441da = c6441da2;
                        boolean z = false;
                        boolean z2 = layout.getParagraphDirection(lineForOffset) == 1;
                        while (max < min) {
                            boolean isRtlCharAt = layout.isRtlCharAt(max);
                            if (!z2 || isRtlCharAt) {
                                if (z2 && isRtlCharAt) {
                                    z = false;
                                    float m8672a3 = c9970Yk0.m8672a(max, false, false, false);
                                    i = min;
                                    m8672a = c9970Yk0.m8672a(max + 1, true, true, false);
                                    m8672a2 = m8672a3;
                                } else {
                                    i = min;
                                    z = false;
                                    if (z2 || !isRtlCharAt) {
                                        m8672a = c9970Yk0.m8672a(max, false, false, false);
                                        m8672a2 = c9970Yk0.m8672a(max + 1, true, true, false);
                                    } else {
                                        m8672a2 = c9970Yk0.m8672a(max, false, false, true);
                                        m8672a = c9970Yk0.m8672a(max + 1, true, true, true);
                                    }
                                }
                                fArr[i4] = m8672a;
                                fArr[i4 + 1] = m8460g;
                                fArr[i4 + 2] = m8672a2;
                                fArr[i4 + 3] = m8458e;
                                i4 += 4;
                                max++;
                                min = i;
                            } else {
                                m8672a = c9970Yk0.m8672a(max, z, z, true);
                                i = min;
                                m8672a2 = c9970Yk0.m8672a(max + 1, true, true, true);
                            }
                            z = false;
                            fArr[i4] = m8672a;
                            fArr[i4 + 1] = m8460g;
                            fArr[i4 + 2] = m8672a2;
                            fArr[i4 + 3] = m8458e;
                            i4 += 4;
                            max++;
                            min = i;
                        }
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            c6441da2 = c6441da;
                            fArr2 = fArr;
                            m10785g = j;
                        }
                    }
                } else {
                    fArr = fArr2;
                    j = m10785g;
                    c6441da = c6441da2;
                }
                int m35089d = (C13512v92.m35089d(j) * 4) + we1.f16818a;
                for (int i5 = we1.f16818a; i5 < m35089d; i5 += 4) {
                    int i6 = i5 + 1;
                    float f3 = fArr[i6];
                    float f4 = ve1.f16160a;
                    fArr[i6] = f3 + f4;
                    int i7 = i5 + 3;
                    fArr[i7] = fArr[i7] + f4;
                }
                we1.f16818a = m35089d;
                ve1.f16160a = c6441da.m28828b() + ve1.f16160a;
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C0055Ap(C11403iE1 c11403iE1, YE1 ye1, long j, C1054Po c1054Po) {
        this.f525c = c11403iE1;
        this.f526d = ye1;
        this.f524b = j;
        this.f527e = c1054Po;
    }
}
