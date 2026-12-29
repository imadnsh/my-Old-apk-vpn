package p000;

import androidx.compose.foundation.gestures.FlingCancellationException;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: gO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11097gO1 implements FN1 {

    /* renamed from: a */
    public final /* synthetic */ C11912lO1 f45572a;

    /* renamed from: b */
    public final /* synthetic */ C11423iO1 f45573b;

    public C11097gO1(C11912lO1 c11912lO1, C11423iO1 c11423iO1) {
        this.f45572a = c11912lO1;
        this.f45573b = c11423iO1;
    }

    @Override // p000.FN1
    /* renamed from: a */
    public final float mo1881a(float f) {
        float abs = Math.abs(f);
        C11912lO1 c11912lO1 = this.f45572a;
        if (abs != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !((Boolean) c11912lO1.f51544h.invoke()).booleanValue()) {
            throw new FlingCancellationException();
        }
        return c11912lO1.m32205d(c11912lO1.m32208g(this.f45573b.m30289a(2, c11912lO1.m32206e(c11912lO1.m32209h(f)))));
    }
}
