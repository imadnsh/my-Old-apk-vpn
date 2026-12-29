package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: mK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12067mK1 implements InterfaceC11741kK1 {

    /* renamed from: a */
    public static final C12067mK1 f52348a = new C12067mK1();

    @Override // p000.InterfaceC11741kK1
    /* renamed from: a */
    public final InterfaceC11202h11 mo690a(InterfaceC11202h11 interfaceC11202h11, float f) {
        if (f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
        }
        if (f > Float.MAX_VALUE) {
            f = Float.MAX_VALUE;
        }
        return interfaceC11202h11.then(new C10762eK0(f, true));
    }

    @Override // p000.InterfaceC11741kK1
    /* renamed from: b */
    public final InterfaceC11202h11 mo691b(InterfaceC7718n7 interfaceC7718n7) {
        return new Gm2(interfaceC7718n7);
    }
}
