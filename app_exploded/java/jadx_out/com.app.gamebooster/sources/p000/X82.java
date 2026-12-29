package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class X82 extends AbstractC8526ym {

    /* renamed from: D */
    public final StringBuilder f17448D;

    /* renamed from: E */
    public final StringBuilder f17449E;

    /* renamed from: F */
    public final StringBuilder f17450F;

    /* renamed from: G */
    public final StringBuilder f17451G;

    /* renamed from: H */
    public final RectF f17452H;

    /* renamed from: I */
    public final Matrix f17453I;

    /* renamed from: J */
    public final CI0 f17454J;

    /* renamed from: K */
    public final CI0 f17455K;

    /* renamed from: L */
    public final HashMap f17456L;

    /* renamed from: M */
    public final ST0 f17457M;

    /* renamed from: N */
    public final ArrayList f17458N;

    /* renamed from: O */
    public final ArrayList f17459O;

    /* renamed from: P */
    public final C0326Ez f17460P;

    /* renamed from: Q */
    public final IU0 f17461Q;

    /* renamed from: R */
    public final C13393uU0 f17462R;

    /* renamed from: S */
    public final int f17463S;

    /* renamed from: T */
    public final C0326Ez f17464T;

    /* renamed from: U */
    public C13929xl2 f17465U;

    /* renamed from: V */
    public final C0326Ez f17466V;

    /* renamed from: W */
    public C13929xl2 f17467W;

    /* renamed from: X */
    public final C13021s90 f17468X;

    /* renamed from: Y */
    public C13929xl2 f17469Y;

    /* renamed from: Z */
    public final C13021s90 f17470Z;

    /* renamed from: a0 */
    public C13929xl2 f17471a0;

    /* renamed from: b0 */
    public final C0326Ez f17472b0;

    /* renamed from: c0 */
    public C13929xl2 f17473c0;

    /* renamed from: d0 */
    public C13929xl2 f17474d0;

    /* renamed from: e0 */
    public final C0326Ez f17475e0;

    /* renamed from: f0 */
    public final C0326Ez f17476f0;

    /* renamed from: g0 */
    public final C0326Ez f17477g0;

    public X82(IU0 iu0, KI0 ki0) {
        super(iu0, ki0);
        C1760aa c1760aa;
        C1760aa c1760aa2;
        C0909Nb c0909Nb;
        C1760aa c1760aa3;
        C0909Nb c0909Nb2;
        C1760aa c1760aa4;
        C0909Nb c0909Nb3;
        C8097sN c8097sN;
        C0909Nb c0909Nb4;
        C8097sN c8097sN2;
        C0974Ob c0974Ob;
        C8097sN c8097sN3;
        C0974Ob c0974Ob2;
        C8097sN c8097sN4;
        C0909Nb c0909Nb5;
        C8097sN c8097sN5;
        C0909Nb c0909Nb6;
        this.f17448D = new StringBuilder(2);
        this.f17449E = new StringBuilder(0);
        this.f17450F = new StringBuilder(0);
        this.f17451G = new StringBuilder(0);
        this.f17452H = new RectF();
        this.f17453I = new Matrix();
        CI0 ci0 = new CI0(1, 1);
        ci0.setStyle(Paint.Style.FILL);
        this.f17454J = ci0;
        CI0 ci02 = new CI0(1, 2);
        ci02.setStyle(Paint.Style.STROKE);
        this.f17455K = ci02;
        this.f17456L = new HashMap();
        this.f17457M = new ST0((Object) null);
        this.f17458N = new ArrayList();
        this.f17459O = new ArrayList();
        this.f17463S = 2;
        this.f17461Q = iu0;
        this.f17462R = ki0.f7820b;
        C0326Ez c0326Ez = new C0326Ez((List) ki0.f7835q.f1b, 2);
        this.f17460P = c0326Ez;
        c0326Ez.m35837a(this);
        m36208f(c0326Ez);
        C10251bA2 c10251bA2 = ki0.f7836r;
        if (c10251bA2 != null && (c8097sN5 = (C8097sN) c10251bA2.f21691a) != null && (c0909Nb6 = (C0909Nb) c8097sN5.f56938b) != null) {
            AbstractC8458xm mo5012l0 = c0909Nb6.mo5012l0();
            this.f17464T = (C0326Ez) mo5012l0;
            mo5012l0.m35837a(this);
            m36208f(mo5012l0);
        }
        if (c10251bA2 != null && (c8097sN4 = (C8097sN) c10251bA2.f21691a) != null && (c0909Nb5 = (C0909Nb) c8097sN4.f56939c) != null) {
            AbstractC8458xm mo5012l02 = c0909Nb5.mo5012l0();
            this.f17466V = (C0326Ez) mo5012l02;
            mo5012l02.m35837a(this);
            m36208f(mo5012l02);
        }
        if (c10251bA2 != null && (c8097sN3 = (C8097sN) c10251bA2.f21691a) != null && (c0974Ob2 = (C0974Ob) c8097sN3.f56940d) != null) {
            C13021s90 mo5012l03 = c0974Ob2.mo5012l0();
            this.f17468X = mo5012l03;
            mo5012l03.m35837a(this);
            m36208f(mo5012l03);
        }
        if (c10251bA2 != null && (c8097sN2 = (C8097sN) c10251bA2.f21691a) != null && (c0974Ob = (C0974Ob) c8097sN2.f56941e) != null) {
            C13021s90 mo5012l04 = c0974Ob.mo5012l0();
            this.f17470Z = mo5012l04;
            mo5012l04.m35837a(this);
            m36208f(mo5012l04);
        }
        if (c10251bA2 != null && (c8097sN = (C8097sN) c10251bA2.f21691a) != null && (c0909Nb4 = (C0909Nb) c8097sN.f56942f) != null) {
            AbstractC8458xm mo5012l05 = c0909Nb4.mo5012l0();
            this.f17472b0 = (C0326Ez) mo5012l05;
            mo5012l05.m35837a(this);
            m36208f(mo5012l05);
        }
        if (c10251bA2 != null && (c1760aa4 = (C1760aa) c10251bA2.f21692b) != null && (c0909Nb3 = (C0909Nb) c1760aa4.f20129b) != null) {
            AbstractC8458xm mo5012l06 = c0909Nb3.mo5012l0();
            this.f17475e0 = (C0326Ez) mo5012l06;
            mo5012l06.m35837a(this);
            m36208f(mo5012l06);
        }
        if (c10251bA2 != null && (c1760aa3 = (C1760aa) c10251bA2.f21692b) != null && (c0909Nb2 = (C0909Nb) c1760aa3.f20130c) != null) {
            AbstractC8458xm mo5012l07 = c0909Nb2.mo5012l0();
            this.f17476f0 = (C0326Ez) mo5012l07;
            mo5012l07.m35837a(this);
            m36208f(mo5012l07);
        }
        if (c10251bA2 != null && (c1760aa2 = (C1760aa) c10251bA2.f21692b) != null && (c0909Nb = (C0909Nb) c1760aa2.f20131d) != null) {
            AbstractC8458xm mo5012l08 = c0909Nb.mo5012l0();
            this.f17477g0 = (C0326Ez) mo5012l08;
            mo5012l08.m35837a(this);
            m36208f(mo5012l08);
        }
        if (c10251bA2 == null || (c1760aa = (C1760aa) c10251bA2.f21692b) == null) {
            return;
        }
        this.f17463S = c1760aa.f20128a;
    }

    /* renamed from: u */
    public static void m8144u(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        canvas.drawText(str, 0, str.length(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
    }

    /* renamed from: v */
    public static void m8145v(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // p000.AbstractC8526ym, p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        super.mo664e(rectF, matrix, z);
        C13393uU0 c13393uU0 = this.f17462R;
        rectF.set(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c13393uU0.f58476k.width(), c13393uU0.f58476k.height());
    }

    @Override // p000.AbstractC8526ym, p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        super.mo665g(c9076Hw0, obj);
        PointF pointF = NU0.f10166a;
        if (obj == 1) {
            C13929xl2 c13929xl2 = this.f17465U;
            if (c13929xl2 != null) {
                m36213o(c13929xl2);
            }
            C13929xl2 c13929xl22 = new C13929xl2(c9076Hw0, null);
            this.f17465U = c13929xl22;
            c13929xl22.m35837a(this);
            m36208f(this.f17465U);
            return;
        }
        if (obj == 2) {
            C13929xl2 c13929xl23 = this.f17467W;
            if (c13929xl23 != null) {
                m36213o(c13929xl23);
            }
            C13929xl2 c13929xl24 = new C13929xl2(c9076Hw0, null);
            this.f17467W = c13929xl24;
            c13929xl24.m35837a(this);
            m36208f(this.f17467W);
            return;
        }
        if (obj == NU0.f10182q) {
            C13929xl2 c13929xl25 = this.f17469Y;
            if (c13929xl25 != null) {
                m36213o(c13929xl25);
            }
            C13929xl2 c13929xl26 = new C13929xl2(c9076Hw0, null);
            this.f17469Y = c13929xl26;
            c13929xl26.m35837a(this);
            m36208f(this.f17469Y);
            return;
        }
        if (obj == NU0.f10183r) {
            C13929xl2 c13929xl27 = this.f17471a0;
            if (c13929xl27 != null) {
                m36213o(c13929xl27);
            }
            C13929xl2 c13929xl28 = new C13929xl2(c9076Hw0, null);
            this.f17471a0 = c13929xl28;
            c13929xl28.m35837a(this);
            m36208f(this.f17471a0);
            return;
        }
        if (obj == NU0.f10155D) {
            C13929xl2 c13929xl29 = this.f17473c0;
            if (c13929xl29 != null) {
                m36213o(c13929xl29);
            }
            C13929xl2 c13929xl210 = new C13929xl2(c9076Hw0, null);
            this.f17473c0 = c13929xl210;
            c13929xl210.m35837a(this);
            m36208f(this.f17473c0);
            return;
        }
        if (obj != NU0.f10162K) {
            if (obj == NU0.f10164M) {
                C0326Ez c0326Ez = this.f17460P;
                c0326Ez.getClass();
                c0326Ez.m35840j(new S82(new KU0(), c9076Hw0, new C7742nV()));
                return;
            }
            return;
        }
        C13929xl2 c13929xl211 = this.f17474d0;
        if (c13929xl211 != null) {
            m36213o(c13929xl211);
        }
        C13929xl2 c13929xl212 = new C13929xl2(c9076Hw0, null);
        this.f17474d0 = c13929xl212;
        c13929xl212.m35837a(this);
        m36208f(this.f17474d0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0612, code lost:
    
        r3.insert(0, r6);
        r5 = r5 + 1;
        r1 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x036e, code lost:
    
        if (r11.equals("Regular") == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x037a, code lost:
    
        r15 = 400;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0377, code lost:
    
        if (r11.equals(com.facebook.react.views.progressbar.ReactProgressBarViewManager.DEFAULT_STYLE) == false) goto L117;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04d9  */
    @Override // p000.AbstractC8526ym
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo666k(android.graphics.Canvas r31, android.graphics.Matrix r32, int r33, p000.C0500HX r34) {
        /*
            Method dump skipped, instructions count: 1730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.X82.mo666k(android.graphics.Canvas, android.graphics.Matrix, int, HX):void");
    }

    /* renamed from: s */
    public final String m8146s(int i, String str) {
        int codePointAt = str.codePointAt(i);
        int charCount = Character.charCount(codePointAt) + i;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (Character.getType(codePointAt2) != 16 && Character.getType(codePointAt2) != 27 && Character.getType(codePointAt2) != 6 && Character.getType(codePointAt2) != 28 && Character.getType(codePointAt2) != 8 && Character.getType(codePointAt2) != 19) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j = codePointAt;
        ST0 st0 = this.f17457M;
        if (st0.m6721c(j) >= 0) {
            return (String) st0.m6720b(j);
        }
        StringBuilder sb = this.f17448D;
        sb.setLength(0);
        while (i < charCount) {
            int codePointAt3 = str.codePointAt(i);
            sb.appendCodePoint(codePointAt3);
            i += Character.charCount(codePointAt3);
        }
        String sb2 = sb.toString();
        st0.m6723e(j, sb2);
        return sb2;
    }

    /* renamed from: t */
    public final void m8147t(C7742nV c7742nV, int i, int i2) {
        C13929xl2 c13929xl2 = this.f17465U;
        CI0 ci0 = this.f17454J;
        if (c13929xl2 != null) {
            ci0.setColor(((Integer) c13929xl2.mo1903e()).intValue());
        } else {
            C0326Ez c0326Ez = this.f17464T;
            if (c0326Ez == null || !m8149x(i2)) {
                ci0.setColor(c7742nV.f53242h);
            } else {
                ci0.setColor(((Integer) c0326Ez.mo1903e()).intValue());
            }
        }
        C13929xl2 c13929xl22 = this.f17467W;
        CI0 ci02 = this.f17455K;
        if (c13929xl22 != null) {
            ci02.setColor(((Integer) c13929xl22.mo1903e()).intValue());
        } else {
            C0326Ez c0326Ez2 = this.f17466V;
            if (c0326Ez2 == null || !m8149x(i2)) {
                ci02.setColor(c7742nV.f53243i);
            } else {
                ci02.setColor(((Integer) c0326Ez2.mo1903e()).intValue());
            }
        }
        AbstractC8458xm abstractC8458xm = this.f61408w.f4423p;
        int i3 = 100;
        int intValue = abstractC8458xm == null ? 100 : ((Integer) abstractC8458xm.mo1903e()).intValue();
        C0326Ez c0326Ez3 = this.f17472b0;
        if (c0326Ez3 != null && m8149x(i2)) {
            i3 = ((Integer) c0326Ez3.mo1903e()).intValue();
        }
        int round = Math.round((((i3 / 100.0f) * ((intValue * 255.0f) / 100.0f)) * i) / 255.0f);
        ci0.setAlpha(round);
        ci02.setAlpha(round);
        C13929xl2 c13929xl23 = this.f17469Y;
        if (c13929xl23 != null) {
            ci02.setStrokeWidth(((Float) c13929xl23.mo1903e()).floatValue());
            return;
        }
        C13021s90 c13021s90 = this.f17468X;
        if (c13021s90 == null || !m8149x(i2)) {
            ci02.setStrokeWidth(AbstractC11644jl2.m31761c() * c7742nV.f53244j);
        } else {
            ci02.setStrokeWidth(((Float) c13021s90.mo1903e()).floatValue());
        }
    }

    /* renamed from: w */
    public final W82 m8148w(int i) {
        ArrayList arrayList = this.f17459O;
        for (int size = arrayList.size(); size < i; size++) {
            W82 w82 = new W82();
            w82.f16762a = "";
            w82.f16763b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            arrayList.add(w82);
        }
        return (W82) arrayList.get(i - 1);
    }

    /* renamed from: x */
    public final boolean m8149x(int i) {
        C0326Ez c0326Ez;
        int length = ((C7742nV) this.f17460P.mo1903e()).f53235a.length();
        C0326Ez c0326Ez2 = this.f17475e0;
        if (c0326Ez2 == null || (c0326Ez = this.f17476f0) == null) {
            return true;
        }
        int min = Math.min(((Integer) c0326Ez2.mo1903e()).intValue(), ((Integer) c0326Ez.mo1903e()).intValue());
        int max = Math.max(((Integer) c0326Ez2.mo1903e()).intValue(), ((Integer) c0326Ez.mo1903e()).intValue());
        C0326Ez c0326Ez3 = this.f17477g0;
        if (c0326Ez3 != null) {
            int intValue = ((Integer) c0326Ez3.mo1903e()).intValue();
            min += intValue;
            max += intValue;
        }
        if (this.f17463S == 2) {
            return i >= min && i < max;
        }
        float f = (i / length) * 100.0f;
        return f >= ((float) min) && f < ((float) max);
    }

    /* renamed from: y */
    public final boolean m8150y(Canvas canvas, C7742nV c7742nV, int i, float f) {
        PointF pointF = c7742nV.f53246l;
        PointF pointF2 = c7742nV.f53247m;
        float m31761c = AbstractC11644jl2.m31761c();
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f3 = (i * c7742nV.f53240f * m31761c) + (pointF == null ? 0.0f : (c7742nV.f53240f * m31761c) + pointF.y);
        if (this.f17461Q.f6421w && pointF2 != null && pointF != null && f3 >= pointF.y + pointF2.y + c7742nV.f53237c) {
            return false;
        }
        float f4 = pointF == null ? 0.0f : pointF.x;
        if (pointF2 != null) {
            f2 = pointF2.x;
        }
        int m4582A = AbstractC0804Lz.m4582A(c7742nV.f53238d);
        if (m4582A == 0) {
            canvas.translate(f4, f3);
            return true;
        }
        if (m4582A == 1) {
            canvas.translate((f4 + f2) - f, f3);
            return true;
        }
        if (m4582A != 2) {
            return true;
        }
        canvas.translate(((f2 / 2.0f) + f4) - (f / 2.0f), f3);
        return true;
    }

    /* renamed from: z */
    public final List m8151z(String str, float f, C8709Bb0 c8709Bb0, float f2, float f3, boolean z) {
        float measureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            if (z) {
                C8817Db0 c8817Db0 = (C8817Db0) this.f17462R.f58473h.m7962c(C8817Db0.m1547a(charAt, c8709Bb0.f1165a, c8709Bb0.f1167c));
                if (c8817Db0 != null) {
                    measureText = (AbstractC11644jl2.m31761c() * ((float) c8817Db0.f2775c) * f2) + f3;
                }
            } else {
                measureText = this.f17454J.measureText(str.substring(i4, i4 + 1)) + f3;
            }
            if (charAt == ' ') {
                z2 = true;
                f6 = measureText;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = measureText;
            } else {
                f5 += measureText;
            }
            f4 += measureText;
            if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f4 >= f && charAt != ' ') {
                i++;
                W82 m8148w = m8148w(i);
                if (i3 == i2) {
                    m8148w.f16762a = str.substring(i2, i4).trim();
                    m8148w.f16763b = (f4 - measureText) - ((r10.length() - r8.length()) * f6);
                    i2 = i4;
                    i3 = i2;
                    f4 = measureText;
                    f5 = f4;
                } else {
                    m8148w.f16762a = str.substring(i2, i3 - 1).trim();
                    m8148w.f16763b = ((f4 - f5) - ((r8.length() - r14.length()) * f6)) - f6;
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            i++;
            W82 m8148w2 = m8148w(i);
            m8148w2.f16762a = str.substring(i2);
            m8148w2.f16763b = f4;
        }
        return this.f17459O.subList(0, i);
    }
}
