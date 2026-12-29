package expo.modules.kotlin.jni;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C8974Fz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\bJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m32050d2 = {"Lexpo/modules/kotlin/jni/JNIDeallocator;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lexpo/modules/kotlin/jni/Destructible;", "destructible", "LTi2;", "addReference", "(Lexpo/modules/kotlin/jni/Destructible;)V", "Fz0", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JNIDeallocator implements AutoCloseable {

    /* renamed from: a */
    public final ReferenceQueue f44515a;

    /* renamed from: b */
    public final LinkedHashMap f44516b;

    /* renamed from: c */
    public final C8974Fz0 f44517c;

    public JNIDeallocator() {
        this(0);
    }

    public final void addReference(Destructible destructible) {
        AbstractC10379bz0.m10865q(destructible, "destructible");
        synchronized (this) {
            WeakReference weakReference = new WeakReference(destructible);
            this.f44516b.put(new PhantomReference(destructible, this.f44515a), weakReference);
        }
    }

    /* renamed from: c */
    public final void m29235c() {
        synchronized (this) {
            try {
                Iterator it = this.f44516b.values().iterator();
                while (it.hasNext()) {
                    Destructible destructible = (Destructible) ((WeakReference) it.next()).get();
                    if (destructible != null) {
                        destructible.mo29234c();
                    }
                }
                this.f44516b.clear();
                C8974Fz0 c8974Fz0 = this.f44517c;
                if (c8974Fz0 != null) {
                    c8974Fz0.interrupt();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        m29235c();
    }

    public JNIDeallocator(int i) {
        this.f44515a = new ReferenceQueue();
        this.f44516b = new LinkedHashMap();
        C8974Fz0 c8974Fz0 = new C8974Fz0(this);
        c8974Fz0.start();
        this.f44517c = c8974Fz0;
    }
}
