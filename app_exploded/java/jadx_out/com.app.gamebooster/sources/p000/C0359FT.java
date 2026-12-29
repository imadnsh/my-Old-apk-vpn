package p000;

import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;
import java.util.ArrayList;

/* renamed from: FT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0359FT implements NotThreadSafeBridgeIdleDebugListener, E91 {

    /* renamed from: a */
    public final ArrayList f4266a = new ArrayList(20);

    /* renamed from: b */
    public final ArrayList f4267b = new ArrayList(20);

    /* renamed from: c */
    public final ArrayList f4268c = new ArrayList(20);

    /* renamed from: d */
    public final ArrayList f4269d = new ArrayList(20);

    /* renamed from: e */
    public volatile boolean f4270e = true;

    /* renamed from: a */
    public final synchronized void m2287a() {
        this.f4269d.add(Long.valueOf(System.nanoTime()));
    }

    @Override // com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener
    public final synchronized void onBridgeDestroyed() {
    }

    @Override // com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener
    public final synchronized void onTransitionToBridgeBusy() {
        this.f4267b.add(Long.valueOf(System.nanoTime()));
    }

    @Override // com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener
    public final synchronized void onTransitionToBridgeIdle() {
        this.f4266a.add(Long.valueOf(System.nanoTime()));
    }
}
