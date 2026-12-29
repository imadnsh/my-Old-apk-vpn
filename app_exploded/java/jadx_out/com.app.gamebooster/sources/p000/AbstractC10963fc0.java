package p000;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: fc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10963fc0 {

    /* renamed from: a */
    public static final float[] f45071a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* renamed from: b */
    public static volatile WX1 f45072b = new WX1(0);

    /* renamed from: c */
    public static final Object[] f45073c;

    static {
        Object[] objArr = new Object[0];
        f45073c = objArr;
        synchronized (objArr) {
            f45072b.m7963d((int) 115.0f, new C11126gc0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f45072b.m7963d((int) 130.0f, new C11126gc0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f45072b.m7963d((int) 150.0f, new C11126gc0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f45072b.m7963d((int) 180.0f, new C11126gc0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f45072b.m7963d((int) 200.0f, new C11126gc0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f45072b.f17004a[0] / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        AbstractC13471uw0.m35011b("You should only apply non-linear scaling to font scales > 1");
    }

    /* renamed from: a */
    public static InterfaceC10800ec0 m29491a(float f) {
        float f2;
        InterfaceC10800ec0 interfaceC10800ec0;
        float[] fArr = f45071a;
        if (f < 1.03f) {
            return null;
        }
        int i = (int) (f * 100.0f);
        InterfaceC10800ec0 interfaceC10800ec02 = (InterfaceC10800ec0) f45072b.m7962c(i);
        if (interfaceC10800ec02 != null) {
            return interfaceC10800ec02;
        }
        WX1 wx1 = f45072b;
        int m8521c = AbstractC1609YI.m8521c(wx1.f17006c, i, wx1.f17004a);
        if (m8521c >= 0) {
            return (InterfaceC10800ec0) f45072b.m7964e(m8521c);
        }
        int i2 = -(m8521c + 1);
        int i3 = i2 - 1;
        if (i2 >= f45072b.f17006c) {
            C11126gc0 c11126gc0 = new C11126gc0(new float[]{1.0f}, new float[]{f});
            m29492b(f, c11126gc0);
            return c11126gc0;
        }
        if (i3 < 0) {
            interfaceC10800ec0 = new C11126gc0(fArr, fArr);
            f2 = 1.0f;
        } else {
            f2 = f45072b.f17004a[i3] / 100.0f;
            interfaceC10800ec0 = (InterfaceC10800ec0) f45072b.m7964e(i3);
        }
        float f3 = f45072b.f17004a[i2] / 100.0f;
        float max = (Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, f2 == f3 ? 0.0f : (f - f2) / (f3 - f2))) * 1.0f) + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        InterfaceC10800ec0 interfaceC10800ec03 = (InterfaceC10800ec0) f45072b.m7964e(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f4 = fArr[i4];
            float mo29163b = interfaceC10800ec0.mo29163b(f4);
            fArr2[i4] = ((interfaceC10800ec03.mo29163b(f4) - mo29163b) * max) + mo29163b;
        }
        C11126gc0 c11126gc02 = new C11126gc0(fArr, fArr2);
        m29492b(f, c11126gc02);
        return c11126gc02;
    }

    /* renamed from: b */
    public static void m29492b(float f, C11126gc0 c11126gc0) {
        synchronized (f45073c) {
            WX1 clone = f45072b.clone();
            clone.m7963d((int) (f * 100.0f), c11126gc0);
            f45072b = clone;
        }
    }
}
