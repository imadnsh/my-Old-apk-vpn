package p000;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class XR0 {

    /* renamed from: a */
    public static final Set f17670a = AbstractC7626li.m32280R0(new Integer[]{Integer.valueOf(CommonGatewayClient.CODE_TOO_MANY_REQUESTS), 502, 503, 504});

    /* renamed from: a */
    public static final I40 m8213a(int i, boolean z) {
        if (z) {
            return I40.SUCCESS;
        }
        if (i != -1 && !f17670a.contains(Integer.valueOf(i))) {
            return I40.PERMANENT;
        }
        return I40.RETRYABLE;
    }
}
