package p000;

import com.facebook.yoga.YogaNative;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Yv2 {

    /* renamed from: a */
    public long f18914a;

    public final void finalize() {
        try {
            long j = this.f18914a;
            if (j != 0) {
                this.f18914a = 0L;
                YogaNative.jni_YGConfigFreeJNI(j);
            }
        } finally {
            super.finalize();
        }
    }
}
