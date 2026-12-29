package p000;

import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: km1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC11809km1 {
    /* renamed from: a */
    static void m32042a(InterfaceC11809km1 interfaceC11809km1, C11403iE1 c11403iE1) {
        EnumC11646jm1 enumC11646jm1 = EnumC11646jm1.f50359a;
        C6768ia c6768ia = (C6768ia) interfaceC11809km1;
        float f = c11403iE1.f47005a;
        float f2 = c11403iE1.f47008d;
        float f3 = c11403iE1.f47007c;
        float f4 = c11403iE1.f47006b;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            AbstractC7544ka.m32013c("Invalid rectangle, make sure no value is NaN");
        }
        if (c6768ia.f47187b == null) {
            c6768ia.f47187b = new RectF();
        }
        RectF rectF = c6768ia.f47187b;
        AbstractC10379bz0.m10862n(rectF);
        rectF.set(c11403iE1.f47005a, f4, f3, f2);
        Path path = c6768ia.f47186a;
        RectF rectF2 = c6768ia.f47187b;
        AbstractC10379bz0.m10862n(rectF2);
        path.addRect(rectF2, AbstractC7544ka.m32012b(enumC11646jm1));
    }

    /* renamed from: b */
    static void m32043b(C6768ia c6768ia, InterfaceC11809km1 interfaceC11809km1) {
        Path path = c6768ia.f47186a;
        if (!(interfaceC11809km1 instanceof C6768ia)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(((C6768ia) interfaceC11809km1).f47186a, Float.intBitsToFloat((int) 0), Float.intBitsToFloat((int) 0));
    }

    /* renamed from: c */
    static void m32044c(InterfaceC11809km1 interfaceC11809km1, MJ1 mj1) {
        EnumC11646jm1 enumC11646jm1 = EnumC11646jm1.f50359a;
        C6768ia c6768ia = (C6768ia) interfaceC11809km1;
        if (c6768ia.f47187b == null) {
            c6768ia.f47187b = new RectF();
        }
        RectF rectF = c6768ia.f47187b;
        AbstractC10379bz0.m10862n(rectF);
        float f = mj1.f9277a;
        long j = mj1.f9284h;
        long j2 = mj1.f9283g;
        long j3 = mj1.f9282f;
        long j4 = mj1.f9281e;
        rectF.set(f, mj1.f9278b, mj1.f9279c, mj1.f9280d);
        if (c6768ia.f47188c == null) {
            c6768ia.f47188c = new float[8];
        }
        float[] fArr = c6768ia.f47188c;
        AbstractC10379bz0.m10862n(fArr);
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = c6768ia.f47186a;
        RectF rectF2 = c6768ia.f47187b;
        AbstractC10379bz0.m10862n(rectF2);
        float[] fArr2 = c6768ia.f47188c;
        AbstractC10379bz0.m10862n(fArr2);
        path.addRoundRect(rectF2, fArr2, AbstractC7544ka.m32012b(enumC11646jm1));
    }
}
