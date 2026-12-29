package expo.modules.kotlin.sharedobjects;

import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JSIContext;
import expo.modules.kotlin.jni.JavaScriptWeakObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC1217SF;
import p000.AbstractC9327Mm1;
import p000.C0473H9;
import p000.C12722qK1;
import p000.C12903rT1;
import p000.Y81;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lexpo/modules/kotlin/sharedobjects/SharedObject;", "", "", "getSharedObjectId", "()I", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class SharedObject {

    /* renamed from: a */
    public int f44526a;

    /* renamed from: b */
    public WeakReference f44527b;

    public SharedObject() {
        this(null);
    }

    /* renamed from: getSharedObjectId, reason: from getter */
    private final int getF44526a() {
        return this.f44526a;
    }

    /* renamed from: a */
    public void mo29227a() {
    }

    /* renamed from: b */
    public final void m29253b(String str, Object... objArr) {
        C12722qK1 c12722qK1;
        SharedObject m33828a;
        int i = this.f44526a;
        C12722qK1 c12722qK12 = (C12722qK1) this.f44527b.get();
        if (c12722qK12 != null && (m33828a = C12903rT1.m33828a(i, c12722qK12)) != null) {
            C0473H9 c0473h9 = c12722qK12.f55448g;
            c0473h9.getClass();
            synchronized (c0473h9) {
                Pair pair = (Pair) ((LinkedHashMap) c0473h9.f5505d).get(new C12903rT1(m33828a.f44526a));
                r2 = pair != null ? (JavaScriptWeakObject) pair.f51158b : null;
            }
        }
        if (r2 == null || (c12722qK1 = (C12722qK1) this.f44527b.get()) == null) {
            return;
        }
        JSIContext m33519a = c12722qK1.m33519a();
        try {
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                arrayList.add(Y81.m8445p(6, obj));
            }
            JNIUtils.emitEvent(r2, m33519a, str, arrayList.toArray(new Object[0]));
        } catch (Throwable th) {
            AbstractC1217SF.f13761a.m6923p(AbstractC9327Mm1.m4812s("Unable to send event '", str, "' by shared object of type ", getClass().getSimpleName()), th);
        }
    }

    public SharedObject(C12722qK1 c12722qK1) {
        this.f44526a = 0;
        this.f44527b = new WeakReference(c12722qK1);
    }
}
