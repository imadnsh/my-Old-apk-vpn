package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.ironsource.C3391Fe;
import com.ironsource.C3465Jg;
import com.ironsource.C3679Vf;
import com.ironsource.HandlerThreadC5110la;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.environment.thread.ScheduledExecutorServiceC4984b;
import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import java.lang.reflect.Method;

/* renamed from: mj0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C12125mj0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f52654a;

    public /* synthetic */ C12125mj0(int i) {
        this.f52654a = i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        ExposedFunction readStorage;
        ExposedFunction deleteStorage;
        ExposedFunction clearStorage;
        ExposedFunction keysStorage;
        ExposedFunction storage;
        ScheduledExecutorServiceC4984b m21682i;
        C3679Vf m21685l;
        Handler m21681h;
        HandlerThreadC5110la m21686m;
        HandlerThreadC5110la m21683j;
        HandlerThreadC5110la m21670a;
        HandlerThreadC5110la m21684k;
        C3391Fe m21674b;
        String m18729b;
        Ti2 ti2;
        Method method = null;
        switch (this.f52654a) {
            case 0:
                readStorage = CommonAdViewerExposedFunctionsKt.readStorage();
                return readStorage;
            case 1:
                deleteStorage = CommonAdViewerExposedFunctionsKt.deleteStorage();
                return deleteStorage;
            case 2:
                clearStorage = CommonAdViewerExposedFunctionsKt.clearStorage();
                return clearStorage;
            case 3:
                keysStorage = CommonAdViewerExposedFunctionsKt.getKeysStorage();
                return keysStorage;
            case 4:
                storage = CommonAdViewerExposedFunctionsKt.getStorage();
                return storage;
            case 5:
                return new C11008fr0();
            case 6:
                C1602YC c1602yc = AbstractC9180Ju0.f7500a;
                return C0894NN.f10093a;
            case 7:
                D02 d02 = AbstractC10373bx0.f22174a;
                return null;
            case 8:
                m21682i = IronSourceThreadManager.m21682i();
                return m21682i;
            case 9:
                m21685l = IronSourceThreadManager.m21685l();
                return m21685l;
            case 10:
                m21681h = IronSourceThreadManager.m21681h();
                return m21681h;
            case 11:
                m21686m = IronSourceThreadManager.m21686m();
                return m21686m;
            case 12:
                m21683j = IronSourceThreadManager.m21683j();
                return m21683j;
            case 13:
                m21670a = IronSourceThreadManager.m21670a();
                return m21670a;
            case 14:
                m21684k = IronSourceThreadManager.m21684k();
                return m21684k;
            case 15:
                m21674b = IronSourceThreadManager.m21674b();
                return m21674b;
            case 16:
                try {
                    try {
                        return C9676Sz0.class.getMethod("handleMotionEvent", MotionEvent.class, EventDispatcher.class, Boolean.TYPE);
                    } catch (NoSuchMethodException unused) {
                        method = C9676Sz0.class.getMethod("handleMotionEvent", MotionEvent.class, EventDispatcher.class);
                        return method;
                    }
                } catch (NoSuchMethodException unused2) {
                    return method;
                }
            case 17:
                m18729b = C3465Jg.m18729b();
                return m18729b;
            case 18:
                return C12375oC0.f53833b;
            case 19:
                return C10582dC0.f43238b;
            case 20:
                return ZB0.f19074b;
            case 21:
                return C11397iC0.f46983b;
            case 22:
                return BB0.f900b;
            case 23:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 24:
                D02 d022 = CQ0.f1859a;
                return TA1.f14522d;
            case 25:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 26:
                C1602YC c1602yc2 = HQ0.f5769a;
                return null;
            case 27:
                return Ti2.f14964a;
            case 28:
                return Boolean.valueOf(Looper.getMainLooper().isCurrentThread());
            default:
                ti2 = Ti2.f14964a;
                return ti2;
        }
    }
}
