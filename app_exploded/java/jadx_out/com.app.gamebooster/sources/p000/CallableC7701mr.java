package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: mr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class CallableC7701mr implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f52787a;

    /* renamed from: b */
    public final /* synthetic */ Object f52788b;

    /* renamed from: c */
    public final /* synthetic */ Object f52789c;

    /* renamed from: d */
    public final /* synthetic */ Object f52790d;

    public /* synthetic */ CallableC7701mr(Object obj, Object obj2, Object obj3, int i) {
        this.f52787a = i;
        this.f52788b = obj;
        this.f52789c = obj2;
        this.f52790d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C11607jZ0 m33089c;
        XmlResourceParser xmlResourceParser;
        switch (this.f52787a) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f52788b;
                C7841or c7841or = (C7841or) this.f52789c;
                C13231tU1 c13231tU1 = (C13231tU1) this.f52790d;
                String str = c13231tU1.f57777a;
                X81 x81 = c7841or.f54316f;
                if (atomicBoolean.get()) {
                    throw new CancellationException();
                }
                F00 m35800Q = c7841or.f54317g.m35800Q(c13231tU1);
                if (m35800Q != null) {
                    AbstractC13498v50.m35066l(C7841or.class, "Found image for %s in staging area", str);
                    x81.getClass();
                } else {
                    AbstractC13498v50.m35066l(C7841or.class, "Did not find image for %s in staging area", str);
                    x81.getClass();
                    try {
                        m33089c = c7841or.m33089c(c13231tU1);
                    } catch (Exception unused) {
                    }
                    if (m33089c == null) {
                        return null;
                    }
                    C0025AN m161D = C0025AN.m161D(m33089c);
                    AbstractC10379bz0.m10864p(m161D, "of(...)");
                    try {
                        m35800Q = new F00(m161D);
                    } finally {
                        m161D.close();
                    }
                }
                if (!Thread.interrupted()) {
                    return m35800Q;
                }
                if (AbstractC13498v50.f58836a.m7861m(2)) {
                    W81.m7858n(2, C7841or.class.getSimpleName(), "Host thread was interrupted, decreasing reference count");
                }
                m35800Q.close();
                throw new InterruptedException();
            case 1:
                C12971rs1 c12971rs1 = (C12971rs1) this.f52788b;
                ArrayList arrayList = (ArrayList) this.f52789c;
                String str2 = (String) this.f52790d;
                WorkDatabase workDatabase = c12971rs1.f56503e;
                arrayList.addAll(((C11250hJ1) workDatabase.workTagDao()).m30030j(str2));
                return ((C13144sv2) workDatabase.workSpecDao()).m34478l(str2);
            case 2:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.f52788b;
                String str3 = (String) this.f52789c;
                Exception exc = (Exception) this.f52790d;
                C12851r62 c12851r62 = reactHostImpl.f26827y;
                if (c12851r62 == null) {
                    return reactHostImpl.m16221d(str3, exc);
                }
                reactHostImpl.m16225h("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
                return c12851r62.m33762b(new C9407Nz1(reactHostImpl, str3, exc, 1), reactHostImpl.f26806d);
            case 3:
                FirebaseAnalytics.getInstance((Context) ((C10496cj2) this.f52788b).f6811b).logEvent((String) this.f52789c, (Bundle) this.f52790d);
                return null;
            case 4:
                FirebaseAnalytics.getInstance((Context) ((C10496cj2) this.f52788b).f6811b).setUserProperty((String) this.f52789c, (String) this.f52790d);
                return null;
            default:
                C10660dj2 c10660dj2 = (C10660dj2) this.f52788b;
                String str4 = (String) this.f52789c;
                FirebaseApp firebaseApp = (FirebaseApp) this.f52790d;
                Context context = (Context) c10660dj2.f6811b;
                int identifier = context.getApplicationContext().getResources().getIdentifier(str4, "xml", context.getApplicationContext().getPackageName());
                try {
                    xmlResourceParser = context.getApplicationContext().getResources().getXml(identifier);
                } catch (Resources.NotFoundException unused2) {
                    xmlResourceParser = null;
                }
                if (xmlResourceParser == null) {
                    throw new Exception("resource_not_found");
                }
                Tasks.await(FirebaseRemoteConfig.getInstance(firebaseApp).setDefaultsAsync(identifier));
                return null;
        }
    }
}
