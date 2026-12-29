package p000;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Oh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9424Oh0 extends AbstractC0766LQ implements InterfaceC0499HW {

    /* renamed from: c */
    public final /* synthetic */ int f11048c = 1;

    /* renamed from: d */
    public final C8083s9 f11049d;

    /* renamed from: e */
    public final C1299TY f11050e;

    /* renamed from: f */
    public Object f11051f;

    public C9424Oh0(Z32 z32, C8083s9 c8083s9, C1299TY c1299ty) {
        this.f11049d = c8083s9;
        this.f11050e = c1299ty;
        m4337r0(z32);
    }

    /* renamed from: u0 */
    public static boolean m5314u0(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return edgeEffect.draw(canvas);
        }
        int save = canvas.save();
        canvas.rotate(f);
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    /* renamed from: v0 */
    public static boolean m5315v0(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        boolean z;
        char c;
        long j;
        RecordingCanvas beginRecording;
        C13697wJ0 c13697wJ0;
        boolean z2;
        boolean z3;
        char c2;
        float f;
        float f2;
        float f3;
        switch (this.f11048c) {
            case 0:
                InterfaceC12947rk1 interfaceC12947rk1 = (InterfaceC12947rk1) this.f11051f;
                C13697wJ0 c13697wJ02 = (C13697wJ0) interfaceC0683KE;
                C8333vu c8333vu = c13697wJ02.f59631a;
                long mo3592b = c8333vu.mo3592b();
                C8083s9 c8083s9 = this.f11049d;
                c8083s9.m34134i(mo3592b);
                if (C12417oV1.m33006e(c8333vu.mo3592b())) {
                    c13697wJ02.m35344a();
                    return;
                }
                c13697wJ02.m35344a();
                c8083s9.f56731d.getValue();
                Canvas m29000a = AbstractC6476e8.m29000a(c8333vu.f59386b.m3155B());
                C1299TY c1299ty = this.f11050e;
                if (C1299TY.m7016f(c1299ty.f14781f)) {
                    z = m5315v0(270.0f, (Float.floatToRawIntBits(c13697wJ02.mo1656f0(((C13273tk1) interfaceC12947rk1).m34737a(c13697wJ02.getLayoutDirection()))) & 4294967295L) | (Float.floatToRawIntBits(-Float.intBitsToFloat((int) (c8333vu.mo3592b() & 4294967295L))) << 32), c1299ty.m7020c(), m29000a);
                } else {
                    z = false;
                }
                if (C1299TY.m7016f(c1299ty.f14779d)) {
                    c = ' ';
                    j = 4294967295L;
                    z = m5315v0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (((long) Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) << 32) | (((long) Float.floatToRawIntBits(c13697wJ02.mo1656f0(((C13273tk1) interfaceC12947rk1).f57962b))) & 4294967295L), c1299ty.m7022e(), m29000a) || z;
                } else {
                    c = ' ';
                    j = 4294967295L;
                }
                if (C1299TY.m7016f(c1299ty.f14782g)) {
                    z = m5315v0(90.0f, (((long) Float.floatToRawIntBits(c13697wJ02.mo1656f0(((C13273tk1) interfaceC12947rk1).m34738b(c13697wJ02.getLayoutDirection())) + (-((float) C10987fk0.m29576l0(Float.intBitsToFloat((int) (c8333vu.mo3592b() >> c))))))) & j) | (((long) Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) << c), c1299ty.m7021d(), m29000a) || z;
                }
                if (C1299TY.m7016f(c1299ty.f14780e)) {
                    z = m5315v0(180.0f, (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (c8333vu.mo3592b() & j))) + c13697wJ02.mo1656f0(((C13273tk1) interfaceC12947rk1).f57964d))) & j) | (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (c8333vu.mo3592b() >> c)))) << c), c1299ty.m7019b(), m29000a) || z;
                }
                if (z) {
                    c8083s9.m34129d();
                    return;
                }
                return;
            default:
                C13697wJ0 c13697wJ03 = (C13697wJ0) interfaceC0683KE;
                C8333vu c8333vu2 = c13697wJ03.f59631a;
                long mo3592b2 = c8333vu2.mo3592b();
                C8083s9 c8083s92 = this.f11049d;
                c8083s92.m34134i(mo3592b2);
                Canvas m29000a2 = AbstractC6476e8.m29000a(c8333vu2.f59386b.m3155B());
                c8083s92.f56731d.getValue();
                if (C12417oV1.m33006e(c8333vu2.mo3592b())) {
                    c13697wJ03.m35344a();
                    return;
                }
                boolean isHardwareAccelerated = m29000a2.isHardwareAccelerated();
                C1299TY c1299ty2 = this.f11050e;
                if (!isHardwareAccelerated) {
                    EdgeEffect edgeEffect = c1299ty2.f14779d;
                    if (edgeEffect != null) {
                        edgeEffect.finish();
                    }
                    EdgeEffect edgeEffect2 = c1299ty2.f14780e;
                    if (edgeEffect2 != null) {
                        edgeEffect2.finish();
                    }
                    EdgeEffect edgeEffect3 = c1299ty2.f14781f;
                    if (edgeEffect3 != null) {
                        edgeEffect3.finish();
                    }
                    EdgeEffect edgeEffect4 = c1299ty2.f14782g;
                    if (edgeEffect4 != null) {
                        edgeEffect4.finish();
                    }
                    EdgeEffect edgeEffect5 = c1299ty2.f14783h;
                    if (edgeEffect5 != null) {
                        edgeEffect5.finish();
                    }
                    EdgeEffect edgeEffect6 = c1299ty2.f14784i;
                    if (edgeEffect6 != null) {
                        edgeEffect6.finish();
                    }
                    EdgeEffect edgeEffect7 = c1299ty2.f14785j;
                    if (edgeEffect7 != null) {
                        edgeEffect7.finish();
                    }
                    EdgeEffect edgeEffect8 = c1299ty2.f14786k;
                    if (edgeEffect8 != null) {
                        edgeEffect8.finish();
                    }
                    c13697wJ03.m35344a();
                    return;
                }
                float mo1656f0 = c13697wJ03.mo1656f0(AbstractC1719Zx.f19718a);
                boolean z4 = C1299TY.m7016f(c1299ty2.f14779d) || C1299TY.m7017g(c1299ty2.f14783h) || C1299TY.m7016f(c1299ty2.f14780e) || C1299TY.m7017g(c1299ty2.f14784i);
                boolean z5 = C1299TY.m7016f(c1299ty2.f14781f) || C1299TY.m7017g(c1299ty2.f14785j) || C1299TY.m7016f(c1299ty2.f14782g) || C1299TY.m7017g(c1299ty2.f14786k);
                if (z4 && z5) {
                    m5316w0().setPosition(0, 0, m29000a2.getWidth(), m29000a2.getHeight());
                } else if (z4) {
                    m5316w0().setPosition(0, 0, (C10987fk0.m29576l0(mo1656f0) * 2) + m29000a2.getWidth(), m29000a2.getHeight());
                } else {
                    if (!z5) {
                        c13697wJ03.m35344a();
                        return;
                    }
                    m5316w0().setPosition(0, 0, m29000a2.getWidth(), (C10987fk0.m29576l0(mo1656f0) * 2) + m29000a2.getHeight());
                }
                beginRecording = m5316w0().beginRecording();
                if (C1299TY.m7017g(c1299ty2.f14785j)) {
                    EdgeEffect edgeEffect9 = c1299ty2.f14785j;
                    if (edgeEffect9 == null) {
                        edgeEffect9 = c1299ty2.m7018a(EnumC8937Fg1.f4455b);
                        c1299ty2.f14785j = edgeEffect9;
                    }
                    m5314u0(90.0f, edgeEffect9, beginRecording);
                    edgeEffect9.finish();
                }
                if (C1299TY.m7016f(c1299ty2.f14781f)) {
                    EdgeEffect m7020c = c1299ty2.m7020c();
                    z3 = m5314u0(270.0f, m7020c, beginRecording);
                    if (C1299TY.m7017g(c1299ty2.f14781f)) {
                        z2 = z5;
                        float intBitsToFloat = Float.intBitsToFloat((int) (c8083s92.m34128c() & 4294967295L));
                        EdgeEffect edgeEffect10 = c1299ty2.f14785j;
                        if (edgeEffect10 == null) {
                            edgeEffect10 = c1299ty2.m7018a(EnumC8937Fg1.f4455b);
                            c1299ty2.f14785j = edgeEffect10;
                        }
                        int i = Build.VERSION.SDK_INT;
                        float m35487c = i >= 31 ? AbstractC8381we.m35487c(m7020c) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        c13697wJ0 = c13697wJ03;
                        float f4 = 1 - intBitsToFloat;
                        if (i >= 31) {
                            AbstractC8381we.m35488d(edgeEffect10, m35487c, f4);
                        } else {
                            edgeEffect10.onPull(m35487c, f4);
                        }
                    } else {
                        c13697wJ0 = c13697wJ03;
                        z2 = z5;
                    }
                } else {
                    c13697wJ0 = c13697wJ03;
                    z2 = z5;
                    z3 = false;
                }
                if (C1299TY.m7017g(c1299ty2.f14783h)) {
                    EdgeEffect edgeEffect11 = c1299ty2.f14783h;
                    if (edgeEffect11 == null) {
                        edgeEffect11 = c1299ty2.m7018a(EnumC8937Fg1.f4454a);
                        c1299ty2.f14783h = edgeEffect11;
                    }
                    m5314u0(180.0f, edgeEffect11, beginRecording);
                    edgeEffect11.finish();
                }
                if (C1299TY.m7016f(c1299ty2.f14779d)) {
                    EdgeEffect m7022e = c1299ty2.m7022e();
                    boolean z6 = m5314u0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, m7022e, beginRecording) || z3;
                    if (C1299TY.m7017g(c1299ty2.f14779d)) {
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (c8083s92.m34128c() >> 32));
                        EdgeEffect edgeEffect12 = c1299ty2.f14783h;
                        if (edgeEffect12 == null) {
                            edgeEffect12 = c1299ty2.m7018a(EnumC8937Fg1.f4454a);
                            c1299ty2.f14783h = edgeEffect12;
                        }
                        c2 = ' ';
                        int i2 = Build.VERSION.SDK_INT;
                        float m35487c2 = i2 >= 31 ? AbstractC8381we.m35487c(m7022e) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (i2 >= 31) {
                            AbstractC8381we.m35488d(edgeEffect12, m35487c2, intBitsToFloat2);
                        } else {
                            edgeEffect12.onPull(m35487c2, intBitsToFloat2);
                        }
                    } else {
                        c2 = ' ';
                    }
                    z3 = z6;
                } else {
                    c2 = ' ';
                }
                if (C1299TY.m7017g(c1299ty2.f14786k)) {
                    EdgeEffect edgeEffect13 = c1299ty2.f14786k;
                    if (edgeEffect13 == null) {
                        edgeEffect13 = c1299ty2.m7018a(EnumC8937Fg1.f4455b);
                        c1299ty2.f14786k = edgeEffect13;
                    }
                    m5314u0(270.0f, edgeEffect13, beginRecording);
                    edgeEffect13.finish();
                }
                if (C1299TY.m7016f(c1299ty2.f14782g)) {
                    EdgeEffect m7021d = c1299ty2.m7021d();
                    boolean z7 = m5314u0(90.0f, m7021d, beginRecording) || z3;
                    if (C1299TY.m7017g(c1299ty2.f14782g)) {
                        float intBitsToFloat3 = Float.intBitsToFloat((int) (c8083s92.m34128c() & 4294967295L));
                        EdgeEffect edgeEffect14 = c1299ty2.f14786k;
                        if (edgeEffect14 == null) {
                            edgeEffect14 = c1299ty2.m7018a(EnumC8937Fg1.f4455b);
                            c1299ty2.f14786k = edgeEffect14;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        float m35487c3 = i3 >= 31 ? AbstractC8381we.m35487c(m7021d) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        if (i3 >= 31) {
                            AbstractC8381we.m35488d(edgeEffect14, m35487c3, intBitsToFloat3);
                        } else {
                            edgeEffect14.onPull(m35487c3, intBitsToFloat3);
                        }
                    }
                    z3 = z7;
                }
                if (C1299TY.m7017g(c1299ty2.f14784i)) {
                    EdgeEffect edgeEffect15 = c1299ty2.f14784i;
                    if (edgeEffect15 == null) {
                        edgeEffect15 = c1299ty2.m7018a(EnumC8937Fg1.f4454a);
                        c1299ty2.f14784i = edgeEffect15;
                    }
                    f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    m5314u0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, edgeEffect15, beginRecording);
                    edgeEffect15.finish();
                } else {
                    f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                if (C1299TY.m7016f(c1299ty2.f14780e)) {
                    EdgeEffect m7019b = c1299ty2.m7019b();
                    boolean z8 = m5314u0(180.0f, m7019b, beginRecording) || z3;
                    if (C1299TY.m7017g(c1299ty2.f14780e)) {
                        float intBitsToFloat4 = Float.intBitsToFloat((int) (c8083s92.m34128c() >> c2));
                        EdgeEffect edgeEffect16 = c1299ty2.f14784i;
                        if (edgeEffect16 == null) {
                            edgeEffect16 = c1299ty2.m7018a(EnumC8937Fg1.f4454a);
                            c1299ty2.f14784i = edgeEffect16;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float m35487c4 = i4 >= 31 ? AbstractC8381we.m35487c(m7019b) : f;
                        float f5 = 1 - intBitsToFloat4;
                        if (i4 >= 31) {
                            AbstractC8381we.m35488d(edgeEffect16, m35487c4, f5);
                        } else {
                            edgeEffect16.onPull(m35487c4, f5);
                        }
                    }
                    z3 = z8;
                }
                if (z3) {
                    c8083s92.m34129d();
                }
                float f6 = z2 ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : mo1656f0;
                if (z4) {
                    mo1656f0 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                EnumC10270bJ0 layoutDirection = c13697wJ0.getLayoutDirection();
                C6413d8 c6413d8 = new C6413d8();
                c6413d8.f43164a = beginRecording;
                long mo3592b3 = c8333vu2.mo3592b();
                C0495HS c0495hs = c8333vu2.f59386b;
                C8266uu c8266uu = ((C8333vu) c0495hs.f5795c).f59385a;
                InterfaceC2015cR interfaceC2015cR = c8266uu.f58705a;
                EnumC10270bJ0 enumC10270bJ0 = c8266uu.f58706b;
                InterfaceC8202tu m3155B = c0495hs.m3155B();
                long m3158G = c8333vu2.f59386b.m3158G();
                C0495HS c0495hs2 = c8333vu2.f59386b;
                C12940ri0 c12940ri0 = (C12940ri0) c0495hs2.f5794b;
                c0495hs2.m3170T(interfaceC0683KE);
                c0495hs2.m3171U(layoutDirection);
                c0495hs2.m3169S(c6413d8);
                c0495hs2.m3172V(mo3592b3);
                c0495hs2.f5794b = null;
                c6413d8.mo28761n();
                try {
                    ((Q71) ((C13697wJ0) interfaceC0683KE).f59631a.f59386b.f5793a).m5887I(f6, mo1656f0);
                    try {
                        c13697wJ0.m35344a();
                        c6413d8.mo28755h();
                        C0495HS c0495hs3 = c8333vu2.f59386b;
                        c0495hs3.m3170T(interfaceC2015cR);
                        c0495hs3.m3171U(enumC10270bJ0);
                        c0495hs3.m3169S(m3155B);
                        c0495hs3.m3172V(m3158G);
                        c0495hs3.f5794b = c12940ri0;
                        m5316w0().endRecording();
                        int save = m29000a2.save();
                        m29000a2.translate(f2, f3);
                        m29000a2.drawRenderNode(m5316w0());
                        m29000a2.restoreToCount(save);
                        return;
                    } finally {
                        ((Q71) ((C13697wJ0) interfaceC0683KE).f59631a.f59386b.f5793a).m5887I(-f6, -mo1656f0);
                    }
                } catch (Throwable th) {
                    c6413d8.mo28755h();
                    C0495HS c0495hs4 = c8333vu2.f59386b;
                    c0495hs4.m3170T(interfaceC2015cR);
                    c0495hs4.m3171U(enumC10270bJ0);
                    c0495hs4.m3169S(m3155B);
                    c0495hs4.m3172V(m3158G);
                    c0495hs4.f5794b = c12940ri0;
                    throw th;
                }
        }
    }

    /* renamed from: w0 */
    public RenderNode m5316w0() {
        RenderNode renderNode = (RenderNode) this.f11051f;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode m467d = BB1.m467d();
        this.f11051f = m467d;
        return m467d;
    }

    public C9424Oh0(Z32 z32, C8083s9 c8083s9, C1299TY c1299ty, InterfaceC12947rk1 interfaceC12947rk1) {
        this.f11049d = c8083s9;
        this.f11050e = c1299ty;
        this.f11051f = interfaceC12947rk1;
        m4337r0(z32);
    }
}
