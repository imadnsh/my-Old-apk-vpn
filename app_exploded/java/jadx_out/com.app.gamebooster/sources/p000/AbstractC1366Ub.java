package p000;

import android.view.animation.Interpolator;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: Ub */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1366Ub {

    /* renamed from: a */
    public static final C9568Qz0 f15582a = C9568Qz0.m6130w("a", "p", "s", "rz", AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, "o", "so", "eo", "sk", "sa", "rx", "ry");

    /* renamed from: b */
    public static final C9568Qz0 f15583b = C9568Qz0.m6130w("k");

    /* renamed from: a */
    public static void m7357a(C0974Ob c0974Ob, C13393uU0 c13393uU0) {
        Float valueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        List list = (List) c0974Ob.f1b;
        if (list.isEmpty()) {
            list.add(new RG0(c13393uU0, valueOf, valueOf, (Interpolator) null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.valueOf(c13393uU0.f58478m)));
        } else if (((RG0) list.get(0)).f12990b == null) {
            list.set(0, new RG0(c13393uU0, valueOf, valueOf, (Interpolator) null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.valueOf(c13393uU0.f58478m)));
        }
    }

    /* renamed from: b */
    public static boolean m7358b(C0974Ob c0974Ob) {
        if (c0974Ob != null) {
            return c0974Ob.mo12r0() && ((Float) ((RG0) ((List) c0974Ob.f1b).get(0)).f12990b).floatValue() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x011b, code lost:
    
        if (r1.f16215b == 1.0f) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0174  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C1302Tb m7359c(p000.FC0 r27, p000.C13393uU0 r28) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1366Ub.m7359c(FC0, uU0):Tb");
    }
}
