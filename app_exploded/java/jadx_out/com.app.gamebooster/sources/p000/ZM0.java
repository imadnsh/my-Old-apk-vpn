package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ZM0 {

    /* renamed from: a */
    public final C0879N9 f19208a;

    /* renamed from: b */
    public final C9076Hw0 f19209b;

    /* renamed from: d */
    public boolean f19211d;

    /* renamed from: e */
    public boolean f19212e;

    /* renamed from: f */
    public boolean f19213f;

    /* renamed from: g */
    public boolean f19214g;

    /* renamed from: h */
    public boolean f19215h;

    /* renamed from: i */
    public boolean f19216i;

    /* renamed from: j */
    public B82 f19217j;

    /* renamed from: k */
    public C10738e92 f19218k;

    /* renamed from: l */
    public InterfaceC13578vd1 f19219l;

    /* renamed from: m */
    public C11403iE1 f19220m;

    /* renamed from: n */
    public C11403iE1 f19221n;

    /* renamed from: c */
    public final Object f19210c = new Object();

    /* renamed from: o */
    public final CursorAnchorInfo.Builder f19222o = new CursorAnchorInfo.Builder();

    /* renamed from: p */
    public final float[] f19223p = VW0.m7635a();

    /* renamed from: q */
    public final Matrix f19224q = new Matrix();

    public ZM0(C0879N9 c0879n9, C9076Hw0 c9076Hw0) {
        this.f19208a = c0879n9;
        this.f19209b = c9076Hw0;
    }

    /* renamed from: a */
    public final void m8950a() {
        CursorAnchorInfo.Builder builder;
        EditorBoundsInfo.Builder editorBounds;
        EditorBoundsInfo.Builder handwritingBounds;
        EditorBoundsInfo build;
        C9076Hw0 c9076Hw0 = this.f19209b;
        InputMethodManager m3338D = c9076Hw0.m3338D();
        View view = (View) c9076Hw0.f6090b;
        if (!m3338D.isActive(view) || this.f19217j == null || this.f19219l == null || this.f19218k == null || this.f19220m == null || this.f19221n == null) {
            return;
        }
        float[] fArr = this.f19223p;
        VW0.m7638d(fArr);
        YI0 yi0 = (YI0) this.f19208a.f9939b.f17628d.getValue();
        if (yi0 != null) {
            if (!yi0.mo8553k()) {
                yi0 = null;
            }
            if (yi0 != null) {
                yi0.mo8548K(fArr);
            }
        }
        C11403iE1 c11403iE1 = this.f19221n;
        AbstractC10379bz0.m10862n(c11403iE1);
        float f = -c11403iE1.f47005a;
        C11403iE1 c11403iE12 = this.f19221n;
        AbstractC10379bz0.m10862n(c11403iE12);
        VW0.m7640f(fArr, f, -c11403iE12.f47006b);
        Matrix matrix = this.f19224q;
        FB1.m2129D0(matrix, fArr);
        B82 b82 = this.f19217j;
        AbstractC10379bz0.m10862n(b82);
        long j = b82.f883b;
        InterfaceC13578vd1 interfaceC13578vd1 = this.f19219l;
        AbstractC10379bz0.m10862n(interfaceC13578vd1);
        C10738e92 c10738e92 = this.f19218k;
        AbstractC10379bz0.m10862n(c10738e92);
        S21 s21 = c10738e92.f43866b;
        C11403iE1 c11403iE13 = this.f19220m;
        AbstractC10379bz0.m10862n(c11403iE13);
        float f2 = c11403iE13.f47008d;
        float f3 = c11403iE13.f47006b;
        C11403iE1 c11403iE14 = this.f19221n;
        AbstractC10379bz0.m10862n(c11403iE14);
        boolean z = this.f19213f;
        boolean z2 = this.f19214g;
        boolean z3 = this.f19215h;
        boolean z4 = this.f19216i;
        CursorAnchorInfo.Builder builder2 = this.f19222o;
        builder2.reset();
        builder2.setMatrix(matrix);
        C13512v92 c13512v92 = b82.f884c;
        int m35091f = C13512v92.m35091f(j);
        builder2.setSelectionRange(m35091f, C13512v92.m35090e(j));
        if (!z || m35091f < 0) {
            builder = builder2;
        } else {
            int mo238N = interfaceC13578vd1.mo238N(m35091f);
            C11403iE1 m29012c = c10738e92.m29012c(mo238N);
            float m29585q = C10987fk0.m29585q(m29012c.f47005a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (c10738e92.f43867c >> 32));
            boolean m4050y = AbstractC0677K8.m4050y(c11403iE13, m29585q, m29012c.f47006b);
            boolean m4050y2 = AbstractC0677K8.m4050y(c11403iE13, m29585q, m29012c.f47008d);
            boolean z5 = c10738e92.m29010a(mo238N) == IH1.f6271b;
            int i = (m4050y || m4050y2) ? 1 : 0;
            if (!m4050y || !m4050y2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f4 = m29012c.f47006b;
            float f5 = m29012c.f47008d;
            builder2.setInsertionMarkerLocation(m29585q, f4, f5, f5, i);
            builder = builder2;
        }
        if (z2) {
            int m35091f2 = c13512v92 != null ? C13512v92.m35091f(c13512v92.f58877a) : -1;
            int m35090e = c13512v92 != null ? C13512v92.m35090e(c13512v92.f58877a) : -1;
            if (m35091f2 >= 0 && m35091f2 < m35090e) {
                builder.setComposingText(m35091f2, b82.f882a.f59823b.subSequence(m35091f2, m35090e));
                int mo238N2 = interfaceC13578vd1.mo238N(m35091f2);
                int mo238N3 = interfaceC13578vd1.mo238N(m35090e);
                float[] fArr2 = new float[(mo238N3 - mo238N2) * 4];
                s21.m6606a(AbstractC10369bv2.m10785g(mo238N2, mo238N3), fArr2);
                while (m35091f2 < m35090e) {
                    int mo238N4 = interfaceC13578vd1.mo238N(m35091f2);
                    int i2 = (mo238N4 - mo238N2) * 4;
                    float f6 = fArr2[i2];
                    CursorAnchorInfo.Builder builder3 = builder;
                    float f7 = fArr2[i2 + 1];
                    int i3 = m35090e;
                    float f8 = fArr2[i2 + 2];
                    float f9 = fArr2[i2 + 3];
                    int i4 = mo238N2;
                    int i5 = (c11403iE13.f47005a < f8 ? 1 : 0) & (f6 < c11403iE13.f47007c ? 1 : 0) & (f3 < f9 ? 1 : 0) & (f7 < f2 ? 1 : 0);
                    if (!AbstractC0677K8.m4050y(c11403iE13, f6, f7) || !AbstractC0677K8.m4050y(c11403iE13, f8, f9)) {
                        i5 |= 2;
                    }
                    if (c10738e92.m29010a(mo238N4) == IH1.f6271b) {
                        i5 |= 4;
                    }
                    int i6 = m35091f2;
                    builder3.addCharacterBounds(i6, f6, f7, f8, f9, i5);
                    builder = builder3;
                    m35091f2 = i6 + 1;
                    m35090e = i3;
                    mo238N2 = i4;
                }
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33 && z3) {
            editorBounds = AbstractC1139R2.m6180k().setEditorBounds(AbstractC10369bv2.m10774M(c11403iE14));
            handwritingBounds = editorBounds.setHandwritingBounds(AbstractC10369bv2.m10774M(c11403iE14));
            build = handwritingBounds.build();
            builder.setEditorBoundsInfo(build);
        }
        if (i7 >= 34 && z4 && !c11403iE13.m30271f()) {
            int i8 = s21.f13602f - 1;
            if (i8 < 0) {
                i8 = 0;
            }
            int m29587r = C10987fk0.m29587r(s21.m6610e(f3), 0, i8);
            int m29587r2 = C10987fk0.m29587r(s21.m6610e(f2), 0, i8);
            if (m29587r <= m29587r2) {
                while (true) {
                    builder.addVisibleLineBounds(c10738e92.m29014e(m29587r), s21.m6611f(m29587r), c10738e92.m29015f(m29587r), s21.m6607b(m29587r));
                    if (m29587r == m29587r2) {
                        break;
                    } else {
                        m29587r++;
                    }
                }
            }
        }
        c9076Hw0.m3338D().updateCursorAnchorInfo(view, builder.build());
        this.f19212e = false;
    }
}
