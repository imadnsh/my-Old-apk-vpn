package io.sentry.android.replay;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.unity3d.services.core.fid.Constants;
import io.sentry.android.core.RunnableC7022t;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p000.C10428cG1;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: io.sentry.android.replay.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7047a extends EI0 implements InterfaceC13254te0 {

    /* renamed from: j */
    public static final C7047a f48343j;

    /* renamed from: k */
    public static final C7047a f48344k;

    /* renamed from: l */
    public static final C7047a f48345l;

    /* renamed from: m */
    public static final C7047a f48346m;

    /* renamed from: n */
    public static final C7047a f48347n;

    /* renamed from: o */
    public static final C7047a f48348o;

    /* renamed from: p */
    public static final C7047a f48349p;

    /* renamed from: i */
    public final /* synthetic */ int f48350i;

    static {
        int i = 0;
        f48343j = new C7047a(i, 0);
        f48344k = new C7047a(i, 1);
        f48345l = new C7047a(i, 2);
        f48346m = new C7047a(i, 3);
        f48347n = new C7047a(i, 4);
        f48348o = new C7047a(i, 5);
        f48349p = new C7047a(i, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7047a(int i, int i2) {
        super(i);
        this.f48350i = i2;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Method method;
        switch (this.f48350i) {
            case 0:
                return new C10428cG1("_[a-z]");
            case 1:
                C7102v c7102v = new C7102v();
                new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new RunnableC7022t(c7102v, 12));
                return c7102v;
            case 2:
                Class cls = (Class) C7042B.f48303a.getValue();
                if (cls == null) {
                    return null;
                }
                Field declaredField = cls.getDeclaredField("mViews");
                declaredField.setAccessible(true);
                return declaredField;
            case 3:
                try {
                    return Class.forName("android.view.WindowManagerGlobal");
                } catch (Throwable th) {
                    Log.w("WindowManagerSpy", th);
                    return null;
                }
            case 4:
                Class cls2 = (Class) C7042B.f48303a.getValue();
                if (cls2 == null || (method = cls2.getMethod(Constants.GET_INSTANCE, null)) == null) {
                    return null;
                }
                return method.invoke(null, null);
            case 5:
                try {
                    return Class.forName("com.android.internal.policy.DecorView");
                } catch (Throwable th2) {
                    Log.d("WindowSpy", "Unexpected exception loading DecorView on API " + Build.VERSION.SDK_INT, th2);
                    return null;
                }
            default:
                Class cls3 = (Class) AbstractC7046F.f48325a.getValue();
                if (cls3 == null) {
                    return null;
                }
                try {
                    Field declaredField2 = cls3.getDeclaredField("mWindow");
                    declaredField2.setAccessible(true);
                    return declaredField2;
                } catch (NoSuchFieldException e) {
                    Log.d("WindowSpy", "Unexpected exception retrieving " + cls3 + "#mWindow on API " + Build.VERSION.SDK_INT, e);
                    return null;
                }
        }
    }
}
