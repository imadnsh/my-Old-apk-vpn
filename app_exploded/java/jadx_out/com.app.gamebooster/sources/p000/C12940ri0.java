package p000;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import com.unity3d.services.UnityAdsConstants;
import java.util.Locale;

/* renamed from: ri0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12940ri0 {

    /* renamed from: a */
    public final InterfaceC13266ti0 f56356a;

    /* renamed from: f */
    public Outline f56361f;

    /* renamed from: j */
    public float f56365j;

    /* renamed from: k */
    public AbstractC13590vh1 f56366k;

    /* renamed from: l */
    public InterfaceC11809km1 f56367l;

    /* renamed from: m */
    public C6768ia f56368m;

    /* renamed from: n */
    public boolean f56369n;

    /* renamed from: o */
    public C8333vu f56370o;

    /* renamed from: p */
    public C1760aa f56371p;

    /* renamed from: q */
    public int f56372q;

    /* renamed from: s */
    public boolean f56374s;

    /* renamed from: t */
    public long f56375t;

    /* renamed from: u */
    public long f56376u;

    /* renamed from: v */
    public long f56377v;

    /* renamed from: w */
    public boolean f56378w;

    /* renamed from: x */
    public RectF f56379x;

    /* renamed from: b */
    public InterfaceC2015cR f56357b = AbstractC13263th0.f57916b;

    /* renamed from: c */
    public EnumC10270bJ0 f56358c = EnumC10270bJ0.f21742a;

    /* renamed from: d */
    public EI0 f56359d = C7952qL.f55478y;

    /* renamed from: e */
    public final C8150t7 f56360e = new C8150t7(this, 23);

    /* renamed from: g */
    public boolean f56362g = true;

    /* renamed from: h */
    public long f56363h = 0;

    /* renamed from: i */
    public long f56364i = 9205357640488583168L;

    /* renamed from: r */
    public final C8112sc f56373r = new C8112sc();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        AbstractC10379bz0.m10864p(lowerCase, "toLowerCase(...)");
        lowerCase.equals("robolectric");
    }

    public C12940ri0(InterfaceC13266ti0 interfaceC13266ti0) {
        this.f56356a = interfaceC13266ti0;
        interfaceC13266ti0.mo749r(false);
        this.f56375t = 0L;
        this.f56376u = 0L;
        this.f56377v = 9205357640488583168L;
    }

    /* renamed from: a */
    public final void m33936a() {
        Outline outline;
        if (this.f56362g) {
            boolean z = this.f56378w;
            Outline outline2 = null;
            InterfaceC13266ti0 interfaceC13266ti0 = this.f56356a;
            if (z || interfaceC13266ti0.mo729L() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                InterfaceC11809km1 interfaceC11809km1 = this.f56367l;
                if (interfaceC11809km1 != null) {
                    RectF rectF = this.f56379x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f56379x = rectF;
                    }
                    boolean z2 = interfaceC11809km1 instanceof C6768ia;
                    if (!z2) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    Path path = ((C6768ia) interfaceC11809km1).f47186a;
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || ((C6768ia) interfaceC11809km1).f47186a.isConvex()) {
                        outline = this.f56361f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f56361f = outline;
                        }
                        if (i >= 30) {
                            if (!z2) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setPath(path);
                        } else {
                            if (!z2) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setConvexPath(path);
                        }
                        this.f56369n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f56361f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.f56369n = true;
                        outline = null;
                    }
                    this.f56367l = interfaceC11809km1;
                    if (outline != null) {
                        outline.setAlpha(interfaceC13266ti0.mo733a());
                        outline2 = outline;
                    }
                    interfaceC13266ti0.mo719B(outline2, (4294967295L & Math.round(rectF.height())) | (Math.round(rectF.width()) << 32));
                    if (this.f56369n && this.f56378w) {
                        interfaceC13266ti0.mo749r(false);
                        interfaceC13266ti0.mo736d();
                    } else {
                        interfaceC13266ti0.mo749r(this.f56378w);
                    }
                } else {
                    interfaceC13266ti0.mo749r(this.f56378w);
                    Outline outline4 = this.f56361f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f56361f = outline4;
                    }
                    Outline outline5 = outline4;
                    long m2931c0 = H02.m2931c0(this.f56376u);
                    long j = this.f56363h;
                    long j2 = this.f56364i;
                    if (j2 != 9205357640488583168L) {
                        m2931c0 = j2;
                    }
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    int i4 = (int) (m2931c0 >> 32);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat((int) (m2931c0 & 4294967295L)) + Float.intBitsToFloat(i3)), this.f56365j);
                    outline5.setAlpha(interfaceC13266ti0.mo733a());
                    interfaceC13266ti0.mo719B(outline5, (4294967295L & Math.round(Float.intBitsToFloat(r15))) | (Math.round(Float.intBitsToFloat(i4)) << 32));
                }
            } else {
                interfaceC13266ti0.mo749r(false);
                interfaceC13266ti0.mo719B(null, 0L);
            }
        }
        this.f56362g = false;
    }

    /* renamed from: b */
    public final void m33937b() {
        if (this.f56374s && this.f56372q == 0) {
            C8112sc c8112sc = this.f56373r;
            C12940ri0 c12940ri0 = (C12940ri0) c8112sc.f57088b;
            if (c12940ri0 != null) {
                c12940ri0.m33940e();
                c8112sc.f57088b = null;
            }
            P31 p31 = (P31) c8112sc.f57090d;
            if (p31 != null) {
                Object[] objArr = p31.f11324b;
                long[] jArr = p31.f11323a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ((C12940ri0) objArr[(i << 3) + i3]).m33940e();
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            }
                        }
                        if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                p31.m5520b();
            }
            this.f56356a.mo736d();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [EI0, kotlin.jvm.functions.Function1] */
    /* renamed from: c */
    public final void m33938c(InterfaceC0562IW interfaceC0562IW) {
        C8112sc c8112sc = this.f56373r;
        c8112sc.f57089c = (C12940ri0) c8112sc.f57088b;
        P31 p31 = (P31) c8112sc.f57090d;
        if (p31 != null && p31.m5526h()) {
            P31 p312 = (P31) c8112sc.f57091e;
            if (p312 == null) {
                P31 p313 = YL1.f18506a;
                p312 = new P31();
                c8112sc.f57091e = p312;
            }
            p312.m5528j(p31);
            p31.m5520b();
        }
        c8112sc.f57087a = true;
        this.f56359d.invoke(interfaceC0562IW);
        c8112sc.f57087a = false;
        C12940ri0 c12940ri0 = (C12940ri0) c8112sc.f57089c;
        if (c12940ri0 != null) {
            c12940ri0.m33940e();
        }
        P31 p314 = (P31) c8112sc.f57091e;
        if (p314 == null || !p314.m5526h()) {
            return;
        }
        Object[] objArr = p314.f11324b;
        long[] jArr = p314.f11323a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            ((C12940ri0) objArr[(i << 3) + i3]).m33940e();
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        p314.m5520b();
    }

    /* renamed from: d */
    public final AbstractC13590vh1 m33939d() {
        AbstractC13590vh1 c13264th1;
        AbstractC13590vh1 abstractC13590vh1 = this.f56366k;
        InterfaceC11809km1 interfaceC11809km1 = this.f56367l;
        if (abstractC13590vh1 != null) {
            return abstractC13590vh1;
        }
        if (interfaceC11809km1 != null) {
            C13101sh1 c13101sh1 = new C13101sh1(interfaceC11809km1);
            this.f56366k = c13101sh1;
            return c13101sh1;
        }
        long m2931c0 = H02.m2931c0(this.f56376u);
        long j = this.f56363h;
        long j2 = this.f56364i;
        if (j2 != 9205357640488583168L) {
            m2931c0 = j2;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (m2931c0 >> 32)) + intBitsToFloat;
        float intBitsToFloat4 = Float.intBitsToFloat((int) (m2931c0 & 4294967295L)) + intBitsToFloat2;
        if (this.f56365j > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            c13264th1 = new C13427uh1(U51.m7246e(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4, (Float.floatToRawIntBits(r0) << 32) | (4294967295L & Float.floatToRawIntBits(r0))));
        } else {
            c13264th1 = new C13264th1(new C11403iE1(intBitsToFloat, intBitsToFloat2, intBitsToFloat3, intBitsToFloat4));
        }
        this.f56366k = c13264th1;
        return c13264th1;
    }

    /* renamed from: e */
    public final void m33940e() {
        this.f56372q--;
        m33937b();
    }

    /* renamed from: f */
    public final void m33941f(long j, long j2, float f) {
        if (C13089sd1.m34277b(this.f56363h, j) && C12417oV1.m33002a(this.f56364i, j2) && this.f56365j == f && this.f56367l == null) {
            return;
        }
        this.f56366k = null;
        this.f56367l = null;
        this.f56362g = true;
        this.f56369n = false;
        this.f56363h = j;
        this.f56364i = j2;
        this.f56365j = f;
        m33936a();
    }
}
