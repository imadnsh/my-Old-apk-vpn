package p000;

import androidx.media3.common.util.Util;
import java.util.UUID;

/* renamed from: Vd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9794Vd0 implements InterfaceC0410GH {

    /* renamed from: c */
    public static final boolean f16381c;

    /* renamed from: a */
    public final UUID f16382a;

    /* renamed from: b */
    public final byte[] f16383b;

    static {
        boolean z;
        if ("Amazon".equals(Util.MANUFACTURER)) {
            String str = Util.MODEL;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z = true;
                f16381c = z;
            }
        }
        z = false;
        f16381c = z;
    }

    public C9794Vd0(UUID uuid, byte[] bArr) {
        this.f16382a = uuid;
        this.f16383b = bArr;
    }
}
