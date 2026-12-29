package p000;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: GB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0404GB extends View.DragShadowBuilder {

    /* renamed from: a */
    public final C6432dR f4818a;

    /* renamed from: b */
    public final long f4819b;

    /* renamed from: c */
    public final Function1 f4820c;

    public C0404GB(C6432dR c6432dR, long j, Function1 function1) {
        this.f4818a = c6432dR;
        this.f4819b = j;
        this.f4820c = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        C8333vu c8333vu = new C8333vu();
        EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
        Canvas canvas2 = AbstractC6476e8.f43842a;
        C6413d8 c6413d8 = new C6413d8();
        c6413d8.f43164a = canvas;
        C8266uu c8266uu = c8333vu.f59385a;
        InterfaceC2015cR interfaceC2015cR = c8266uu.f58705a;
        EnumC10270bJ0 enumC10270bJ02 = c8266uu.f58706b;
        InterfaceC8202tu interfaceC8202tu = c8266uu.f58707c;
        long j = c8266uu.f58708d;
        c8266uu.f58705a = this.f4818a;
        c8266uu.f58706b = enumC10270bJ0;
        c8266uu.f58707c = c6413d8;
        c8266uu.f58708d = this.f4819b;
        c6413d8.mo28761n();
        this.f4820c.invoke(c8333vu);
        c6413d8.mo28755h();
        c8266uu.f58705a = interfaceC2015cR;
        c8266uu.f58706b = enumC10270bJ02;
        c8266uu.f58707c = interfaceC8202tu;
        c8266uu.f58708d = j;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j = this.f4819b;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        C6432dR c6432dR = this.f4818a;
        point.set(c6432dR.mo1649G(intBitsToFloat / c6432dR.getDensity()), c6432dR.mo1649G(Float.intBitsToFloat((int) (j & 4294967295L)) / c6432dR.getDensity()));
        point2.set(point.x / 2, point.y / 2);
    }
}
