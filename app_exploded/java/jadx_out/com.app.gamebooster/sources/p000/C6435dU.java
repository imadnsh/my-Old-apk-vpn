package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: dU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6435dU implements W11 {

    /* renamed from: b */
    public static final C6435dU f43390b = new C6435dU(0);

    /* renamed from: a */
    public final /* synthetic */ int f43391a;

    public /* synthetic */ C6435dU(int i) {
        this.f43391a = i;
    }

    @Override // p000.InterfaceC0481HG
    public final Object fold(Object obj, Function2 function2) {
        switch (this.f43391a) {
        }
        return function2.invoke(obj, this);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0344FG get(InterfaceC0409GG interfaceC0409GG) {
        switch (this.f43391a) {
        }
        return AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.W11
    /* renamed from: h */
    public final float mo7812h() {
        switch (this.f43391a) {
            case 0:
                return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            default:
                return 1.0f;
        }
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        switch (this.f43391a) {
        }
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public final InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        switch (this.f43391a) {
        }
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }
}
