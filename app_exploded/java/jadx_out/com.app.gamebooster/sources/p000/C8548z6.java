package p000;

import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* renamed from: z6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8548z6 implements InterfaceC0149CG {

    /* renamed from: a */
    public final InterfaceC0149CG f61627a;

    /* renamed from: b */
    public final float f61628b;

    public C8548z6(float f, InterfaceC0149CG interfaceC0149CG) {
        while (interfaceC0149CG instanceof C8548z6) {
            interfaceC0149CG = ((C8548z6) interfaceC0149CG).f61627a;
            f += ((C8548z6) interfaceC0149CG).f61628b;
        }
        this.f61627a = interfaceC0149CG;
        this.f61628b = f;
    }

    @Override // p000.InterfaceC0149CG
    /* renamed from: a */
    public final float mo1136a(RectF rectF) {
        return Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f61627a.mo1136a(rectF) + this.f61628b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8548z6)) {
            return false;
        }
        C8548z6 c8548z6 = (C8548z6) obj;
        return this.f61627a.equals(c8548z6.f61627a) && this.f61628b == c8548z6.f61628b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f61627a, Float.valueOf(this.f61628b)});
    }
}
