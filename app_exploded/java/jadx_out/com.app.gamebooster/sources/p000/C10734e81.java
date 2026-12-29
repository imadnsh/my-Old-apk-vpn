package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: e81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10734e81 {

    /* renamed from: a */
    public static final T41 f43843a = new T41(21);

    /* renamed from: b */
    public static final AtomicReference f43844b = new AtomicReference(null);

    /* renamed from: c */
    public static final AtomicReference f43845c = new AtomicReference(null);

    /* renamed from: a */
    public static final C9653Sn1 m29001a(C11060g81 c11060g81, String str) {
        if (c11060g81 == null) {
            return new C9653Sn1(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 100.0d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0, str, "NONE");
        }
        double d = c11060g81.f45395a;
        return new C9653Sn1(d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, d, d, 1, str, c11060g81.f45397c);
    }
}
