package p000;

import com.google.android.gms.common.ConnectionResult;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class YL0 {

    /* renamed from: a */
    public static final float f18503a = UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL;

    /* renamed from: b */
    public static final float f18504b = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;

    /* renamed from: c */
    public static final float f18505c = 50;

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00da A[Catch: xz0 -> 0x01a0, TRY_ENTER, TRY_LEAVE, TryCatch #6 {xz0 -> 0x01a0, blocks: (B:26:0x00bc, B:33:0x00da, B:40:0x0100, B:42:0x0114, B:45:0x0129, B:48:0x0131), top: B:25:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x017a -> B:21:0x0184). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8591a(p000.C12888rM0 r27, int r28, int r29, p000.InterfaceC2015cR r30, p000.AbstractC0017AF r31) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.YL0.m8591a(rM0, int, int, cR, AF):java.lang.Object");
    }

    /* renamed from: b */
    public static final boolean m8592b(boolean z, C12888rM0 c12888rM0, int i) {
        if (z) {
            if (c12888rM0.m33800c() > i) {
                return true;
            }
            return c12888rM0.m33800c() == i && c12888rM0.m33801d() > 0;
        }
        if (c12888rM0.m33800c() < i) {
            return true;
        }
        return c12888rM0.m33800c() == i && c12888rM0.m33801d() < 0;
    }

    /* renamed from: c */
    public static final boolean m8593c(C12888rM0 c12888rM0, int i) {
        return i <= c12888rM0.m33802e() && c12888rM0.m33800c() <= i;
    }
}
