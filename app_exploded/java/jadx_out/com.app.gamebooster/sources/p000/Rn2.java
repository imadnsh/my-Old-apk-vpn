package p000;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Rn2 extends View {

    /* renamed from: k */
    public static final C0867My f13355k = new C0867My(3);

    /* renamed from: a */
    public final AbstractC0433GW f13356a;

    /* renamed from: b */
    public final C8397wu f13357b;

    /* renamed from: c */
    public final C8333vu f13358c;

    /* renamed from: d */
    public boolean f13359d;

    /* renamed from: e */
    public Outline f13360e;

    /* renamed from: f */
    public boolean f13361f;

    /* renamed from: g */
    public InterfaceC2015cR f13362g;

    /* renamed from: h */
    public EnumC10270bJ0 f13363h;

    /* renamed from: i */
    public Function1 f13364i;

    /* renamed from: j */
    public C12940ri0 f13365j;

    public Rn2(AbstractC0433GW abstractC0433GW, C8397wu c8397wu, C8333vu c8333vu) {
        super(abstractC0433GW.getContext());
        this.f13356a = abstractC0433GW;
        this.f13357b = c8397wu;
        this.f13358c = c8333vu;
        setOutlineProvider(f13355k);
        this.f13361f = true;
        this.f13362g = AbstractC13263th0.f57916b;
        this.f13363h = EnumC10270bJ0.f21742a;
        InterfaceC13266ti0.f57948a.getClass();
        this.f13364i = C7952qL.f55479z;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C8397wu c8397wu = this.f13357b;
        C6413d8 c6413d8 = c8397wu.f60008a;
        Canvas canvas2 = c6413d8.f43164a;
        c6413d8.f43164a = canvas;
        InterfaceC2015cR interfaceC2015cR = this.f13362g;
        EnumC10270bJ0 enumC10270bJ0 = this.f13363h;
        float width = getWidth();
        float height = getHeight();
        long floatToRawIntBits = (Float.floatToRawIntBits(height) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        C12940ri0 c12940ri0 = this.f13365j;
        Function1 function1 = this.f13364i;
        C8333vu c8333vu = this.f13358c;
        C0495HS c0495hs = c8333vu.f59386b;
        C8266uu c8266uu = ((C8333vu) c0495hs.f5795c).f59385a;
        InterfaceC2015cR interfaceC2015cR2 = c8266uu.f58705a;
        EnumC10270bJ0 enumC10270bJ02 = c8266uu.f58706b;
        InterfaceC8202tu m3155B = c0495hs.m3155B();
        C0495HS c0495hs2 = c8333vu.f59386b;
        long m3158G = c0495hs2.m3158G();
        C12940ri0 c12940ri02 = (C12940ri0) c0495hs2.f5794b;
        c0495hs2.m3170T(interfaceC2015cR);
        c0495hs2.m3171U(enumC10270bJ0);
        c0495hs2.m3169S(c6413d8);
        c0495hs2.m3172V(floatToRawIntBits);
        c0495hs2.f5794b = c12940ri0;
        c6413d8.mo28761n();
        try {
            function1.invoke(c8333vu);
            c6413d8.mo28755h();
            c0495hs2.m3170T(interfaceC2015cR2);
            c0495hs2.m3171U(enumC10270bJ02);
            c0495hs2.m3169S(m3155B);
            c0495hs2.m3172V(m3158G);
            c0495hs2.f5794b = c12940ri02;
            c8397wu.f60008a.f43164a = canvas2;
            this.f13359d = false;
        } catch (Throwable th) {
            c6413d8.mo28755h();
            c0495hs2.m3170T(interfaceC2015cR2);
            c0495hs2.m3171U(enumC10270bJ02);
            c0495hs2.m3169S(m3155B);
            c0495hs2.m3172V(m3158G);
            c0495hs2.f5794b = c12940ri02;
            throw th;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics() {
        return this.f13361f;
    }

    public final C8397wu getCanvasHolder() {
        return this.f13357b;
    }

    public final View getOwnerView() {
        return this.f13356a;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f13361f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f13359d) {
            return;
        }
        this.f13359d = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z) {
        if (this.f13361f != z) {
            this.f13361f = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.f13359d = z;
    }
}
