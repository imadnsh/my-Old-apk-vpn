package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: dA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6415dA implements InterfaceC1934bA {

    /* renamed from: a */
    public static final C6415dA f43183a = new C6415dA();

    /* renamed from: b */
    public final InterfaceC11202h11 m28785b(InterfaceC11202h11 interfaceC11202h11, float f, boolean z) {
        if (f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return interfaceC11202h11.then(new C10762eK0(f, z));
    }
}
