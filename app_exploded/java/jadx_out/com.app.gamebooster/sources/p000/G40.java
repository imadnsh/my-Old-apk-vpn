package p000;

import android.content.Context;
import com.facebook.react.bridge.JSBundleLoader;
import java.lang.ref.WeakReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G40 {

    /* renamed from: a */
    public final WeakReference f4763a;

    /* renamed from: b */
    public final VA1 f4764b;

    /* renamed from: c */
    public final AbstractC12702qB1 f4765c;

    public G40(WeakReference weakReference, VA1 va1) {
        C7957qQ c7957qQ = new C7957qQ();
        AbstractC10379bz0.m10865q(va1, "reactNativeHostWrapper");
        this.f4763a = weakReference;
        this.f4764b = va1;
        this.f4765c = c7957qQ;
    }

    /* renamed from: a */
    public final JSBundleLoader m2484a() {
        Context context = (Context) this.f4763a.get();
        if (context == null) {
            throw new IllegalStateException("Unable to get concrete Context");
        }
        VA1 va1 = this.f4764b;
        String jSBundleFile = va1.getJSBundleFile();
        if (jSBundleFile != null) {
            return E12.m1735v0(jSBundleFile, "assets://", false) ? JSBundleLoader.INSTANCE.createAssetLoader(context, jSBundleFile, true) : JSBundleLoader.INSTANCE.createFileLoader(jSBundleFile);
        }
        String bundleAssetName = va1.getBundleAssetName();
        return JSBundleLoader.INSTANCE.createAssetLoader(context, "assets://" + bundleAssetName, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        throw r7;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2485b(java.lang.Exception r7) {
        /*
            r6 = this;
            VA1 r0 = r6.f4764b
            java.util.ArrayList r1 = r0.f16112d
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L5e
            boolean r0 = r0.mo7290d()
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L5d
            java.lang.Object r2 = r1.next()
            io.sentry.react.expo.a r2 = (io.sentry.react.expo.C7326a) r2
            r2.getClass()
            if (r0 == 0) goto L24
            goto L12
        L24:
            boolean r2 = io.sentry.AbstractC6855S1.m30606i()
            r3 = 0
            if (r2 == 0) goto L50
            io.sentry.protocol.o r2 = new io.sentry.protocol.o     // Catch: java.lang.Throwable -> L50
            r2.<init>()     // Catch: java.lang.Throwable -> L50
            java.lang.String r4 = "expoReactHost"
            r2.f49090a = r4     // Catch: java.lang.Throwable -> L50
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L50
            r2.f49093d = r4     // Catch: java.lang.Throwable -> L50
            io.sentry.exception.ExceptionMechanismException r4 = new io.sentry.exception.ExceptionMechanismException     // Catch: java.lang.Throwable -> L50
            java.lang.Thread r5 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L50
            r4.<init>(r2, r7, r5, r3)     // Catch: java.lang.Throwable -> L50
            io.sentry.h0 r2 = io.sentry.AbstractC6855S1.m30601d()     // Catch: java.lang.Throwable -> L50
            r2.getClass()     // Catch: java.lang.Throwable -> L50
            io.sentry.L r5 = new io.sentry.L     // Catch: java.lang.Throwable -> L50
            r5.<init>()     // Catch: java.lang.Throwable -> L50
            r2.mo30546B(r4, r5)     // Catch: java.lang.Throwable -> L50
        L50:
            java.lang.String r2 = "expo.modules.updates.UpdatesPackage"
            java.lang.Class<io.sentry.react.expo.a> r4 = io.sentry.react.expo.C7326a.class
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L5c
            java.lang.Class.forName(r2, r3, r4)     // Catch: java.lang.ClassNotFoundException -> L5c
            goto L12
        L5c:
            throw r7
        L5d:
            return
        L5e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.G40.m2485b(java.lang.Exception):void");
    }
}
