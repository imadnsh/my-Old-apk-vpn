package p000;

import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class S61 {

    /* renamed from: a */
    public final String f13647a;

    /* renamed from: b */
    public final Promise f13648b;

    public S61(Promise promise, String str) {
        AbstractC10379bz0.m10865q(str, "instanceId");
        AbstractC10379bz0.m10865q(promise, BaseJavaModule.METHOD_TYPE_PROMISE);
        this.f13647a = str;
        this.f13648b = promise;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S61)) {
            return false;
        }
        S61 s61 = (S61) obj;
        return AbstractC10379bz0.m10859k(this.f13647a, s61.f13647a) && AbstractC10379bz0.m10859k(this.f13648b, s61.f13648b);
    }

    public final int hashCode() {
        return this.f13648b.hashCode() + (this.f13647a.hashCode() * 31);
    }

    public final String toString() {
        return "PendingPresentation(instanceId=" + this.f13647a + ", promise=" + this.f13648b + ")";
    }
}
