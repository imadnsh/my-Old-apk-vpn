package p000;

import android.graphics.Paint;
import android.text.TextPaint;
import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: eb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6507eb extends TextPaint {

    /* renamed from: a */
    public C1760aa f44241a;

    /* renamed from: b */
    public C13506v72 f44242b;

    /* renamed from: c */
    public int f44243c;

    /* renamed from: d */
    public C13064sS1 f44244d;

    /* renamed from: e */
    public C8604zz f44245e;

    /* renamed from: f */
    public AbstractC1191Rq f44246f;

    /* renamed from: g */
    public C8024rR f44247g;

    /* renamed from: h */
    public C12417oV1 f44248h;

    /* renamed from: i */
    public AbstractC0626JW f44249i;

    /* renamed from: a */
    public final InterfaceC10991fl1 m29154a() {
        C1760aa c1760aa = this.f44241a;
        if (c1760aa != null) {
            return c1760aa;
        }
        C1760aa c1760aa2 = new C1760aa(this);
        this.f44241a = c1760aa2;
        return c1760aa2;
    }

    /* renamed from: b */
    public final void m29155b(int i) {
        if (i == this.f44243c) {
            return;
        }
        ((C1760aa) m29154a()).m9292f(i);
        this.f44243c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if ((r1 == null ? false : p000.C12417oV1.m33002a(r1.f54032a, r7)) == false) goto L19;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29156c(final p000.AbstractC1191Rq r6, final long r7, float r9) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto Ld
            r5.f44247g = r0
            r5.f44246f = r0
            r5.f44248h = r0
            r5.setShader(r0)
            return
        Ld:
            boolean r1 = r6 instanceof p000.AX1
            if (r1 == 0) goto L1d
            AX1 r6 = (p000.AX1) r6
            long r6 = r6.f271a
            long r6 = p000.QF0.m5959M(r9, r6)
            r5.m29157d(r6)
            return
        L1d:
            boolean r1 = r6 instanceof p000.AbstractC12738qS1
            if (r1 == 0) goto L73
            Rq r1 = r5.f44246f
            boolean r1 = p000.AbstractC10379bz0.m10859k(r1, r6)
            r2 = 0
            if (r1 == 0) goto L38
            oV1 r1 = r5.f44248h
            if (r1 != 0) goto L30
            r1 = r2
            goto L36
        L30:
            long r3 = r1.f54032a
            boolean r1 = p000.C12417oV1.m33002a(r3, r7)
        L36:
            if (r1 != 0) goto L58
        L38:
            r3 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 == 0) goto L42
            r2 = 1
        L42:
            if (r2 == 0) goto L58
            r5.f44246f = r6
            oV1 r1 = new oV1
            r1.<init>(r7)
            r5.f44248h = r1
            db r1 = new db
            r1.<init>()
            rR r6 = p000.AbstractC11621je0.m31691t(r1)
            r5.f44247g = r6
        L58:
            fl1 r6 = r5.m29154a()
            rR r7 = r5.f44247g
            if (r7 == 0) goto L67
            java.lang.Object r7 = r7.getValue()
            android.graphics.Shader r7 = (android.graphics.Shader) r7
            goto L68
        L67:
            r7 = r0
        L68:
            aa r6 = (p000.C1760aa) r6
            r6.m9296j(r7)
            r5.f44245e = r0
            p000.Uv2.m7513k0(r5, r9)
            return
        L73:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C6507eb.m29156c(Rq, long, float):void");
    }

    /* renamed from: d */
    public final void m29157d(long j) {
        C8604zz c8604zz = this.f44245e;
        if (c8604zz == null ? false : C8604zz.m36409c(c8604zz.f62156a, j)) {
            return;
        }
        if (j != 16) {
            this.f44245e = new C8604zz(j);
            setColor(AbstractC14007yB2.m36023a0(j));
            this.f44247g = null;
            this.f44246f = null;
            this.f44248h = null;
            setShader(null);
        }
    }

    /* renamed from: e */
    public final void m29158e(AbstractC0626JW abstractC0626JW) {
        if (abstractC0626JW == null || AbstractC10379bz0.m10859k(this.f44249i, abstractC0626JW)) {
            return;
        }
        this.f44249i = abstractC0626JW;
        if (abstractC0626JW.equals(G70.f4784a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(abstractC0626JW instanceof F12)) {
            throw new NoWhenBranchMatchedException();
        }
        ((C1760aa) m29154a()).m9300n(1);
        F12 f12 = (F12) abstractC0626JW;
        ((C1760aa) m29154a()).m9299m(f12.f3919a);
        InterfaceC10991fl1 m29154a = m29154a();
        ((Paint) ((C1760aa) m29154a).f20129b).setStrokeMiter(f12.f3920b);
        ((C1760aa) m29154a()).m9298l(f12.f3922d);
        ((C1760aa) m29154a()).m9297k(f12.f3921c);
        ((Paint) ((C1760aa) m29154a()).f20129b).setPathEffect(null);
    }

    /* renamed from: f */
    public final void m29159f(C13064sS1 c13064sS1) {
        if (c13064sS1 == null || AbstractC10379bz0.m10859k(this.f44244d, c13064sS1)) {
            return;
        }
        this.f44244d = c13064sS1;
        if (c13064sS1.equals(C13064sS1.f57001d)) {
            clearShadowLayer();
            return;
        }
        C13064sS1 c13064sS12 = this.f44244d;
        float f = c13064sS12.f57004c;
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (c13064sS12.f57003b >> 32)), Float.intBitsToFloat((int) (this.f44244d.f57003b & 4294967295L)), AbstractC14007yB2.m36023a0(this.f44244d.f57002a));
    }

    /* renamed from: g */
    public final void m29160g(C13506v72 c13506v72) {
        if (c13506v72 == null || AbstractC10379bz0.m10859k(this.f44242b, c13506v72)) {
            return;
        }
        this.f44242b = c13506v72;
        int i = c13506v72.f58858a;
        setUnderlineText((i | 1) == i);
        int i2 = this.f44242b.f58858a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
