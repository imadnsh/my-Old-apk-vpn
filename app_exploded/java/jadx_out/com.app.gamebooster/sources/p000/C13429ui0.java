package p000;

import android.view.ViewParent;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: ui0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13429ui0 implements InterfaceC8943Fj1 {

    /* renamed from: a */
    public C12940ri0 f58597a;

    /* renamed from: b */
    public final InterfaceC12777qi0 f58598b;

    /* renamed from: c */
    public final AndroidComposeView f58599c;

    /* renamed from: d */
    public Function2 f58600d;

    /* renamed from: e */
    public InterfaceC13254te0 f58601e;

    /* renamed from: f */
    public long f58602f;

    /* renamed from: g */
    public boolean f58603g;

    /* renamed from: i */
    public float[] f58605i;

    /* renamed from: j */
    public boolean f58606j;

    /* renamed from: n */
    public int f58610n;

    /* renamed from: p */
    public AbstractC13590vh1 f58612p;

    /* renamed from: q */
    public boolean f58613q;

    /* renamed from: r */
    public boolean f58614r;

    /* renamed from: t */
    public boolean f58616t;

    /* renamed from: h */
    public final float[] f58604h = VW0.m7635a();

    /* renamed from: k */
    public InterfaceC2015cR f58607k = AbstractC8978Ga2.m2686b();

    /* renamed from: l */
    public EnumC10270bJ0 f58608l = EnumC10270bJ0.f21742a;

    /* renamed from: m */
    public final C8333vu f58609m = new C8333vu();

    /* renamed from: o */
    public long f58611o = Gd2.f5153b;

    /* renamed from: s */
    public boolean f58615s = true;

    /* renamed from: u */
    public final C8150t7 f58617u = new C8150t7(this, 24);

    public C13429ui0(C12940ri0 c12940ri0, InterfaceC12777qi0 interfaceC12777qi0, AndroidComposeView androidComposeView, Function2 function2, InterfaceC13254te0 interfaceC13254te0) {
        this.f58597a = c12940ri0;
        this.f58598b = interfaceC12777qi0;
        this.f58599c = androidComposeView;
        this.f58600d = function2;
        this.f58601e = interfaceC13254te0;
        long j = Integer.MAX_VALUE;
        this.f58602f = (j & 4294967295L) | (j << 32);
    }

    /* renamed from: a */
    public final float[] m34982a() {
        float[] fArr = this.f58605i;
        if (fArr == null) {
            fArr = VW0.m7635a();
            this.f58605i = fArr;
        }
        if (this.f58614r) {
            this.f58614r = false;
            float[] m34983b = m34983b();
            if (this.f58615s) {
                return m34983b;
            }
            if (!AbstractC14007yB2.m36005I(m34983b, fArr)) {
                fArr[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArr[0])) {
            return null;
        }
        return fArr;
    }

    /* renamed from: b */
    public final float[] m34983b() {
        boolean z = this.f58613q;
        float[] fArr = this.f58604h;
        if (z) {
            C12940ri0 c12940ri0 = this.f58597a;
            long j = c12940ri0.f56377v;
            InterfaceC13266ti0 interfaceC13266ti0 = c12940ri0.f56356a;
            if ((9223372034707292159L & j) == 9205357640488583168L) {
                j = AbstractC14007yB2.m36044u(H02.m2931c0(this.f58602f));
            }
            float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            float mo725H = interfaceC13266ti0.mo725H();
            float mo724G = interfaceC13266ti0.mo724G();
            float mo727J = interfaceC13266ti0.mo727J();
            float mo740h = interfaceC13266ti0.mo740h();
            float mo741j = interfaceC13266ti0.mo741j();
            float mo756y = interfaceC13266ti0.mo756y();
            float mo730M = interfaceC13266ti0.mo730M();
            double d = mo727J * 0.017453292519943295d;
            float sin = (float) Math.sin(d);
            float cos = (float) Math.cos(d);
            float f = -sin;
            float f2 = (mo724G * cos) - (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * sin);
            float f3 = (UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT * cos) + (mo724G * sin);
            double d2 = mo740h * 0.017453292519943295d;
            float sin2 = (float) Math.sin(d2);
            float cos2 = (float) Math.cos(d2);
            float f4 = -sin2;
            float f5 = sin * sin2;
            float f6 = sin * cos2;
            float f7 = cos * sin2;
            float f8 = cos * cos2;
            float f9 = (f3 * sin2) + (mo725H * cos2);
            float f10 = (f3 * cos2) + ((-mo725H) * sin2);
            double d3 = mo741j * 0.017453292519943295d;
            float sin3 = (float) Math.sin(d3);
            float cos3 = (float) Math.cos(d3);
            float f11 = -sin3;
            float f12 = (cos3 * f5) + (f11 * cos2);
            float f13 = ((f5 * sin3) + (cos2 * cos3)) * mo756y;
            float f14 = sin3 * cos * mo756y;
            float f15 = ((sin3 * f6) + (cos3 * f4)) * mo756y;
            float f16 = f12 * mo730M;
            float f17 = cos * cos3 * mo730M;
            float f18 = ((cos3 * f6) + (f11 * f4)) * mo730M;
            float f19 = f7 * 1.0f;
            float f20 = f * 1.0f;
            float f21 = f8 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f13;
                fArr[1] = f14;
                fArr[2] = f15;
                fArr[3] = 0.0f;
                fArr[4] = f16;
                fArr[5] = f17;
                fArr[6] = f18;
                fArr[7] = 0.0f;
                fArr[8] = f19;
                fArr[9] = f20;
                fArr[10] = f21;
                fArr[11] = 0.0f;
                float f22 = -intBitsToFloat;
                fArr[12] = ((f13 * f22) - (intBitsToFloat2 * f16)) + f9 + intBitsToFloat;
                fArr[13] = ((f14 * f22) - (intBitsToFloat2 * f17)) + f2 + intBitsToFloat2;
                fArr[14] = ((f22 * f15) - (intBitsToFloat2 * f18)) + f10;
                fArr[15] = 1.0f;
            }
            this.f58613q = false;
            this.f58615s = AbstractC11621je0.m31641B(fArr);
        }
        return fArr;
    }

    /* renamed from: c */
    public final long m34984c(long j, boolean z) {
        float[] m34983b;
        if (z) {
            m34983b = m34982a();
            if (m34983b == null) {
                return 9187343241974906880L;
            }
        } else {
            m34983b = m34983b();
        }
        return this.f58615s ? j : VW0.m7636b(j, m34983b);
    }

    /* renamed from: d */
    public final void m34985d(long j) {
        AndroidComposeView androidComposeView = this.f58599c;
        if (androidComposeView.f20750l) {
            androidComposeView.m9532K(-4.0f);
        }
        C12940ri0 c12940ri0 = this.f58597a;
        if (!C14125yx0.m36232a(c12940ri0.f56375t, j)) {
            c12940ri0.f56375t = j;
            c12940ri0.f56356a.mo739g((int) (j >> 32), (int) (j & 4294967295L), c12940ri0.f56376u);
        }
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }

    /* renamed from: e */
    public final void m34986e(long j) {
        if (C9024Gx0.m2832a(j, this.f58602f)) {
            return;
        }
        AndroidComposeView androidComposeView = this.f58599c;
        if (androidComposeView.f20750l) {
            androidComposeView.m9532K(-4.0f);
        }
        this.f58602f = j;
        if (this.f58606j || this.f58603g) {
            return;
        }
        androidComposeView.invalidate();
        if (true != this.f58606j) {
            this.f58606j = true;
            androidComposeView.m9543u(this, true);
        }
    }

    /* renamed from: f */
    public final void m34987f() {
        if (this.f58606j) {
            if (!Gd2.m2741a(this.f58611o, Gd2.f5153b) && !C9024Gx0.m2832a(this.f58597a.f56376u, this.f58602f)) {
                C12940ri0 c12940ri0 = this.f58597a;
                float m2742b = Gd2.m2742b(this.f58611o) * ((int) (this.f58602f >> 32));
                float m2743c = Gd2.m2743c(this.f58611o) * ((int) (this.f58602f & 4294967295L));
                long floatToRawIntBits = (Float.floatToRawIntBits(m2743c) & 4294967295L) | (Float.floatToRawIntBits(m2742b) << 32);
                if (!C13089sd1.m34277b(c12940ri0.f56377v, floatToRawIntBits)) {
                    c12940ri0.f56377v = floatToRawIntBits;
                    c12940ri0.f56356a.mo722E(floatToRawIntBits);
                }
            }
            C12940ri0 c12940ri02 = this.f58597a;
            InterfaceC2015cR interfaceC2015cR = this.f58607k;
            EnumC10270bJ0 enumC10270bJ0 = this.f58608l;
            long j = this.f58602f;
            long j2 = c12940ri02.f56376u;
            InterfaceC13266ti0 interfaceC13266ti0 = c12940ri02.f56356a;
            if (!C9024Gx0.m2832a(j2, j)) {
                c12940ri02.f56376u = j;
                long j3 = c12940ri02.f56375t;
                interfaceC13266ti0.mo739g((int) (j3 >> 32), (int) (4294967295L & j3), j);
                if (c12940ri02.f56364i == 9205357640488583168L) {
                    c12940ri02.f56362g = true;
                    c12940ri02.m33936a();
                }
            }
            c12940ri02.f56357b = interfaceC2015cR;
            c12940ri02.f56358c = enumC10270bJ0;
            c12940ri02.f56359d = this.f58617u;
            interfaceC13266ti0.mo750s(interfaceC2015cR, enumC10270bJ0, c12940ri02, c12940ri02.f56360e);
            if (this.f58606j) {
                this.f58606j = false;
                this.f58599c.m9543u(this, false);
            }
        }
    }

    @Override // p000.InterfaceC8943Fj1
    public final void invalidate() {
        if (this.f58606j || this.f58603g) {
            return;
        }
        AndroidComposeView androidComposeView = this.f58599c;
        androidComposeView.invalidate();
        if (true != this.f58606j) {
            this.f58606j = true;
            androidComposeView.m9543u(this, true);
        }
    }
}
