package p000;

import com.huawei.hms.location.LocationCallback;
import com.onesignal.common.AndroidUtils;

/* renamed from: nR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12243nR0 {

    /* renamed from: a */
    public static final C12243nR0 f53210a = new C12243nR0();

    private C12243nR0() {
    }

    /* renamed from: a */
    public static boolean m32701a() {
        try {
            return AndroidUtils.f38450a.opaqueHasClass(LocationCallback.class);
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }
}
