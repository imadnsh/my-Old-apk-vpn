package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: p61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12524p61 implements InterfaceC11555jA1 {

    /* renamed from: a */
    public final /* synthetic */ ReactContext f54592a;

    /* renamed from: b */
    public final /* synthetic */ AtomicBoolean f54593b;

    public C12524p61(ReactContext reactContext, AtomicBoolean atomicBoolean) {
        this.f54592a = reactContext;
        this.f54593b = atomicBoolean;
    }

    @Override // p000.InterfaceC11555jA1
    /* renamed from: a */
    public final void mo2044a(ReactApplicationContext reactApplicationContext) {
        if (reactApplicationContext != this.f54592a) {
            this.f54593b.set(true);
        }
    }
}
