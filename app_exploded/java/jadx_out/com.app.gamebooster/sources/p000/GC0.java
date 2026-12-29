package p000;

import android.graphics.Color;
import android.graphics.PointF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class GC0 {

    /* renamed from: a */
    public static final C9568Qz0 f4836a = C9568Qz0.m6130w("x", "y");

    /* renamed from: a */
    public static int m2508a(AbstractC12704qC0 abstractC12704qC0) {
        abstractC12704qC0.beginArray();
        int nextDouble = (int) (abstractC12704qC0.nextDouble() * 255.0d);
        int nextDouble2 = (int) (abstractC12704qC0.nextDouble() * 255.0d);
        int nextDouble3 = (int) (abstractC12704qC0.nextDouble() * 255.0d);
        while (abstractC12704qC0.hasNext()) {
            abstractC12704qC0.skipValue();
        }
        abstractC12704qC0.endArray();
        return Color.argb(255, nextDouble, nextDouble2, nextDouble3);
    }

    /* renamed from: b */
    public static PointF m2509b(AbstractC12704qC0 abstractC12704qC0, float f) {
        int m4582A = AbstractC0804Lz.m4582A(abstractC12704qC0.mo2240g());
        if (m4582A == 0) {
            abstractC12704qC0.beginArray();
            float nextDouble = (float) abstractC12704qC0.nextDouble();
            float nextDouble2 = (float) abstractC12704qC0.nextDouble();
            while (abstractC12704qC0.mo2240g() != 2) {
                abstractC12704qC0.skipValue();
            }
            abstractC12704qC0.endArray();
            return new PointF(nextDouble * f, nextDouble2 * f);
        }
        if (m4582A != 2) {
            if (m4582A != 6) {
                throw new IllegalArgumentException("Unknown point starts with ".concat(AbstractC8432xM.m35739y(abstractC12704qC0.mo2240g())));
            }
            float nextDouble3 = (float) abstractC12704qC0.nextDouble();
            float nextDouble4 = (float) abstractC12704qC0.nextDouble();
            while (abstractC12704qC0.hasNext()) {
                abstractC12704qC0.skipValue();
            }
            return new PointF(nextDouble3 * f, nextDouble4 * f);
        }
        abstractC12704qC0.beginObject();
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f3 = 0.0f;
        while (abstractC12704qC0.hasNext()) {
            int mo2243i = abstractC12704qC0.mo2243i(f4836a);
            if (mo2243i == 0) {
                f2 = m2511d(abstractC12704qC0);
            } else if (mo2243i != 1) {
                abstractC12704qC0.mo2244p();
                abstractC12704qC0.skipValue();
            } else {
                f3 = m2511d(abstractC12704qC0);
            }
        }
        abstractC12704qC0.endObject();
        return new PointF(f2 * f, f3 * f);
    }

    /* renamed from: c */
    public static ArrayList m2510c(AbstractC12704qC0 abstractC12704qC0, float f) {
        ArrayList arrayList = new ArrayList();
        abstractC12704qC0.beginArray();
        while (abstractC12704qC0.mo2240g() == 1) {
            abstractC12704qC0.beginArray();
            arrayList.add(m2509b(abstractC12704qC0, f));
            abstractC12704qC0.endArray();
        }
        abstractC12704qC0.endArray();
        return arrayList;
    }

    /* renamed from: d */
    public static float m2511d(AbstractC12704qC0 abstractC12704qC0) {
        int mo2240g = abstractC12704qC0.mo2240g();
        int m4582A = AbstractC0804Lz.m4582A(mo2240g);
        if (m4582A != 0) {
            if (m4582A == 6) {
                return (float) abstractC12704qC0.nextDouble();
            }
            throw new IllegalArgumentException("Unknown value for token of type ".concat(AbstractC8432xM.m35739y(mo2240g)));
        }
        abstractC12704qC0.beginArray();
        float nextDouble = (float) abstractC12704qC0.nextDouble();
        while (abstractC12704qC0.hasNext()) {
            abstractC12704qC0.skipValue();
        }
        abstractC12704qC0.endArray();
        return nextDouble;
    }
}
