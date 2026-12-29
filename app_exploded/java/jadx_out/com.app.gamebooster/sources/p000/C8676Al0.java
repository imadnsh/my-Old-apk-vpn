package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayDeque;

/* renamed from: Al0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8676Al0 implements V01 {

    /* renamed from: b */
    public static final C14075yg1 f491b = C14075yg1.m36169a(Integer.valueOf(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL), "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* renamed from: a */
    public final T41 f492a;

    public C8676Al0(T41 t41) {
        this.f492a = t41;
    }

    @Override // p000.V01
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo296a(Object obj) {
        return true;
    }

    @Override // p000.V01
    /* renamed from: b */
    public final U01 mo297b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        C8776Ch0 c8776Ch0 = (C8776Ch0) obj;
        T41 t41 = this.f492a;
        if (t41 != null) {
            R01 r01 = (R01) t41.f14375b;
            S01 m6565a = S01.m6565a(c8776Ch0);
            Object m8214c = r01.m8214c(m6565a);
            ArrayDeque arrayDeque = S01.f13585b;
            synchronized (arrayDeque) {
                arrayDeque.offer(m6565a);
            }
            C8776Ch0 c8776Ch02 = (C8776Ch0) m8214c;
            if (c8776Ch02 == null) {
                r01.m8216f(S01.m6565a(c8776Ch0), c8776Ch0);
            } else {
                c8776Ch0 = c8776Ch02;
            }
        }
        return new U01(c8776Ch0, new C8946Fl0(c8776Ch0, ((Integer) c8721Bg1.m711a(f491b)).intValue()));
    }
}
