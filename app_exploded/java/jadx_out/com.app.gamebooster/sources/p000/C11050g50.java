package p000;

import android.animation.FloatEvaluator;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: g50, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11050g50 extends FloatEvaluator {

    /* renamed from: a */
    public final C11599jV0 f45371a;

    /* renamed from: b */
    public final NL1 f45372b;

    /* renamed from: c */
    public Number f45373c;

    /* renamed from: d */
    public Number f45374d;

    public C11050g50(C11599jV0 c11599jV0, NL1 nl1) {
        this.f45371a = c11599jV0;
        this.f45372b = nl1;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.animation.TypeEvaluator
    public final Float evaluate(float f, Number number, Number number2) {
        if (this.f45373c == null) {
            this.f45373c = (Number) this.f45371a.invoke(number);
        }
        Number number3 = this.f45373c;
        if (this.f45374d == null) {
            this.f45372b.invoke(number2);
            this.f45374d = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        Number number4 = this.f45374d;
        if (number3 == null || number4 == null) {
            return null;
        }
        return super.evaluate(f, number3, number4);
    }
}
