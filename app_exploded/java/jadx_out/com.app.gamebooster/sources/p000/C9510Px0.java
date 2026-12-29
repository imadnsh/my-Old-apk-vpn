package p000;

import com.app.gamebooster.turbomodule.webview.NativeWebViewModule;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.intent.IntentModule;
import java.util.Iterator;
import java.util.List;

/* renamed from: Px0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9510Px0 implements LifecycleEventListener {

    /* renamed from: a */
    public final /* synthetic */ int f12062a;

    /* renamed from: b */
    public final /* synthetic */ Object f12063b;

    public /* synthetic */ C9510Px0(Object obj, int i) {
        this.f12062a = i;
        this.f12063b = obj;
    }

    /* renamed from: a */
    private final void m5780a() {
    }

    /* renamed from: b */
    private final void m5781b() {
    }

    /* renamed from: c */
    private final void m5782c() {
    }

    /* renamed from: d */
    private final void m5783d() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        switch (this.f12062a) {
            case 0:
                break;
            case 1:
                ((NativeWebViewModule) this.f12063b).settleHostDestroyed();
                break;
            default:
                break;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
        switch (this.f12062a) {
            case 0:
            case 1:
                break;
            default:
                break;
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        ReactApplicationContext reactApplicationContext;
        List list;
        List list2;
        switch (this.f12062a) {
            case 0:
                reactApplicationContext = ((IntentModule) this.f12063b).getReactApplicationContext();
                reactApplicationContext.removeLifecycleEventListener(this);
                IntentModule intentModule = (IntentModule) this.f12063b;
                synchronized (intentModule) {
                    try {
                        list = intentModule.pendingOpenURLPromises;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            intentModule.getInitialURL((Promise) it.next());
                        }
                        intentModule.initialURLListener = null;
                        list2 = intentModule.pendingOpenURLPromises;
                        list2.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                return;
        }
    }
}
