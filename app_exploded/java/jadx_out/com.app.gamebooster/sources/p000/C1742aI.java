package p000;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: aI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1742aI {

    /* renamed from: a */
    public final AndroidComposeView f19926a;

    /* renamed from: b */
    public final C7473jU f19927b;

    /* renamed from: d */
    public boolean f19929d;

    /* renamed from: e */
    public boolean f19930e;

    /* renamed from: f */
    public boolean f19931f;

    /* renamed from: g */
    public boolean f19932g;

    /* renamed from: h */
    public boolean f19933h;

    /* renamed from: i */
    public boolean f19934i;

    /* renamed from: j */
    public B82 f19935j;

    /* renamed from: k */
    public C10738e92 f19936k;

    /* renamed from: l */
    public InterfaceC13578vd1 f19937l;

    /* renamed from: n */
    public C11403iE1 f19939n;

    /* renamed from: o */
    public C11403iE1 f19940o;

    /* renamed from: c */
    public final Object f19928c = new Object();

    /* renamed from: m */
    public Function1 f19938m = C6734i3.f46797K;

    /* renamed from: p */
    public final CursorAnchorInfo.Builder f19941p = new CursorAnchorInfo.Builder();

    /* renamed from: q */
    public final float[] f19942q = VW0.m7635a();

    /* renamed from: r */
    public final Matrix f19943r = new Matrix();

    public C1742aI(AndroidComposeView androidComposeView, C7473jU c7473jU) {
        this.f19926a = androidComposeView;
        this.f19927b = c7473jU;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    /* renamed from: a */
    public final void m9237a() {
        View view;
        CursorAnchorInfo.Builder builder;
        EditorBoundsInfo.Builder editorBounds;
        EditorBoundsInfo.Builder handwritingBounds;
        EditorBoundsInfo build;
        C7473jU c7473jU = this.f19927b;
        ?? r2 = c7473jU.f50021c;
        InputMethodManager inputMethodManager = (InputMethodManager) r2.getValue();
        View view2 = (View) c7473jU.f50020b;
        if (inputMethodManager.isActive(view2)) {
            Function1 function1 = this.f19938m;
            float[] fArr = this.f19942q;
            function1.invoke(new VW0(fArr));
            this.f19926a.m9538p(fArr);
            Matrix matrix = this.f19943r;
            FB1.m2129D0(matrix, fArr);
            B82 b82 = this.f19935j;
            AbstractC10379bz0.m10862n(b82);
            long j = b82.f883b;
            InterfaceC13578vd1 interfaceC13578vd1 = this.f19937l;
            AbstractC10379bz0.m10862n(interfaceC13578vd1);
            C10738e92 c10738e92 = this.f19936k;
            AbstractC10379bz0.m10862n(c10738e92);
            S21 s21 = c10738e92.f43866b;
            C11403iE1 c11403iE1 = this.f19939n;
            AbstractC10379bz0.m10862n(c11403iE1);
            float f = c11403iE1.f47008d;
            float f2 = c11403iE1.f47006b;
            C11403iE1 c11403iE12 = this.f19940o;
            AbstractC10379bz0.m10862n(c11403iE12);
            boolean z = this.f19931f;
            boolean z2 = this.f19932g;
            boolean z3 = this.f19933h;
            boolean z4 = this.f19934i;
            CursorAnchorInfo.Builder builder2 = this.f19941p;
            builder2.reset();
            builder2.setMatrix(matrix);
            C13512v92 c13512v92 = b82.f884c;
            int m35091f = C13512v92.m35091f(j);
            builder2.setSelectionRange(m35091f, C13512v92.m35090e(j));
            if (!z || m35091f < 0) {
                view = view2;
                builder = builder2;
            } else {
                int mo238N = interfaceC13578vd1.mo238N(m35091f);
                C11403iE1 m29012c = c10738e92.m29012c(mo238N);
                view = view2;
                float m29585q = C10987fk0.m29585q(m29012c.f47005a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (c10738e92.f43867c >> 32));
                boolean m33922p = AbstractC12937rh0.m33922p(c11403iE1, m29585q, m29012c.f47006b);
                boolean m33922p2 = AbstractC12937rh0.m33922p(c11403iE1, m29585q, m29012c.f47008d);
                boolean z5 = c10738e92.m29010a(mo238N) == IH1.f6271b;
                int i = (m33922p || m33922p2) ? 1 : 0;
                if (!m33922p || !m33922p2) {
                    i |= 2;
                }
                if (z5) {
                    i |= 4;
                }
                float f3 = m29012c.f47006b;
                float f4 = m29012c.f47008d;
                builder2.setInsertionMarkerLocation(m29585q, f3, f4, f4, i);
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
                        float f5 = fArr2[i2];
                        float f6 = fArr2[i2 + 1];
                        CursorAnchorInfo.Builder builder3 = builder;
                        float f7 = fArr2[i2 + 2];
                        float f8 = fArr2[i2 + 3];
                        int i3 = m35090e;
                        int i4 = (c11403iE1.f47005a < f7 ? 1 : 0) & (f5 < c11403iE1.f47007c ? 1 : 0) & (f2 < f8 ? 1 : 0) & (f6 < f ? 1 : 0);
                        if (!AbstractC12937rh0.m33922p(c11403iE1, f5, f6) || !AbstractC12937rh0.m33922p(c11403iE1, f7, f8)) {
                            i4 |= 2;
                        }
                        if (c10738e92.m29010a(mo238N4) == IH1.f6271b) {
                            i4 |= 4;
                        }
                        int i5 = m35091f2;
                        builder3.addCharacterBounds(i5, f5, f6, f7, f8, i4);
                        builder = builder3;
                        m35091f2 = i5 + 1;
                        m35090e = i3;
                    }
                }
            }
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 33 && z3) {
                editorBounds = AbstractC1139R2.m6180k().setEditorBounds(AbstractC10369bv2.m10774M(c11403iE12));
                handwritingBounds = editorBounds.setHandwritingBounds(AbstractC10369bv2.m10774M(c11403iE12));
                build = handwritingBounds.build();
                builder.setEditorBoundsInfo(build);
            }
            if (i6 >= 34 && z4 && !c11403iE1.m30271f()) {
                int i7 = s21.f13602f - 1;
                if (i7 < 0) {
                    i7 = 0;
                }
                int m29587r = C10987fk0.m29587r(s21.m6610e(f2), 0, i7);
                int m29587r2 = C10987fk0.m29587r(s21.m6610e(f), 0, i7);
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
            ((InputMethodManager) r2.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.f19930e = false;
        }
    }
}
