package io.sentry.android.core;

import android.app.Activity;
import com.applovin.impl.AbstractActivityC2620j7;
import com.applovin.impl.AbstractViewOnClickListenerC2841w2;
import com.applovin.impl.C2692n2;
import com.applovin.impl.C2830v0;
import com.applovin.impl.C2832v2;
import com.applovin.impl.sdk.C2782l;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import io.sentry.AbstractC6855S1;
import io.sentry.C6864U2;
import io.sentry.C7125c;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6796D1;
import io.sentry.InterfaceC6804F1;
import io.sentry.InterfaceC6816I1;
import io.sentry.InterfaceC7168f0;
import io.sentry.InterfaceC7317r0;
import io.sentry.android.core.internal.gestures.GestureDetectorOnGestureListenerC6966g;
import io.sentry.instrumentation.file.C7206d;
import io.sentry.instrumentation.file.C7207e;
import io.sentry.instrumentation.file.InterfaceC7203a;
import io.sentry.protocol.C7274D;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7307w;
import io.sentry.react.AbstractC7323c;
import io.sentry.react.C7322b;
import io.sentry.react.C7328g;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7393i;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p000.C1531X5;
import p000.C8500yQ;

/* renamed from: io.sentry.android.core.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C6954g implements InterfaceC6816I1, InterfaceC6899E0, InterfaceC6804F1, InterfaceC7203a, InterfaceC6796D1, AbstractViewOnClickListenerC2841w2.a, C2830v0.c {

    /* renamed from: a */
    public final /* synthetic */ int f47939a;

    /* renamed from: b */
    public final /* synthetic */ Object f47940b;

    /* renamed from: c */
    public final /* synthetic */ Object f47941c;

    public /* synthetic */ C6954g(int i, Object obj, Object obj2) {
        this.f47939a = i;
        this.f47940b = obj;
        this.f47941c = obj2;
    }

    @Override // com.applovin.impl.AbstractViewOnClickListenerC2841w2.a
    /* renamed from: a */
    public void mo1846a(C2692n2 c2692n2, C2832v2 c2832v2) {
        ((AbstractActivityC2620j7) this.f47940b).m12742a((C2782l) this.f47941c, c2692n2, c2832v2);
    }

    @Override // io.sentry.InterfaceC6796D1
    /* renamed from: b */
    public void mo30444b(C8500yQ c8500yQ) {
        InterfaceC7168f0 interfaceC7168f0 = (InterfaceC7168f0) this.f47940b;
        C6864U2 c6864u2 = (C6864U2) this.f47941c;
        C7125c c7125c = (C7125c) c8500yQ.f61107f;
        if (c7125c.f48591f) {
            C8500yQ mo30465L = interfaceC7168f0.mo30465L();
            C7307w mo30489p = interfaceC7168f0.mo30489p();
            c7125c.m30961d("sentry-trace_id", ((C7307w) mo30465L.f61103b).m31222a());
            c7125c.m30961d("sentry-public_key", c6864u2.retrieveParsedDsn().f47354b);
            c7125c.m30961d("sentry-release", c6864u2.getRelease());
            c7125c.m30961d("sentry-environment", c6864u2.getEnvironment());
            if (!C7307w.f49159b.equals(mo30489p)) {
                c7125c.m30961d("sentry-replay_id", mo30489p.m31222a());
            }
            c7125c.m30961d("sentry-org_id", c6864u2.getEffectiveOrgId());
            c7125c.m30961d("sentry-transaction", null);
            if (c7125c.f48591f) {
                c7125c.f48588c = null;
            }
            c7125c.m30961d("sentry-sampled", null);
            c7125c.f48591f = false;
        }
    }

    @Override // io.sentry.instrumentation.file.InterfaceC7203a
    public Object call() {
        switch (this.f47939a) {
            case 5:
                return Integer.valueOf(((C7206d) this.f47940b).f48795a.read((byte[]) this.f47941c));
            case 6:
                C7206d c7206d = (C7206d) this.f47940b;
                AtomicInteger atomicInteger = (AtomicInteger) this.f47941c;
                int read = c7206d.f48795a.read();
                atomicInteger.set(read);
                return Integer.valueOf(read != -1 ? 1 : 0);
            default:
                C7207e c7207e = (C7207e) this.f47940b;
                byte[] bArr = (byte[]) this.f47941c;
                c7207e.f48797a.write(bArr);
                return Integer.valueOf(bArr.length);
        }
    }

    @Override // io.sentry.InterfaceC6804F1
    /* renamed from: f */
    public void mo8131f(InterfaceC7317r0 interfaceC7317r0) {
        GestureDetectorOnGestureListenerC6966g gestureDetectorOnGestureListenerC6966g = (GestureDetectorOnGestureListenerC6966g) this.f47940b;
        InterfaceC7168f0 interfaceC7168f0 = (InterfaceC7168f0) this.f47941c;
        if (interfaceC7317r0 == gestureDetectorOnGestureListenerC6966g.f47999e) {
            interfaceC7168f0.mo30458E();
        }
    }

    @Override // io.sentry.InterfaceC6816I1
    /* renamed from: h */
    public void mo10650h(InterfaceC7168f0 interfaceC7168f0) {
        int i = this.f47939a;
        Object obj = this.f47941c;
        Object obj2 = this.f47940b;
        switch (i) {
            case 0:
                int i2 = ActivityLifecycleIntegration.f47641v;
                interfaceC7168f0.mo30474U(new C6948d((ActivityLifecycleIntegration) obj2, interfaceC7168f0, (InterfaceC7317r0) obj));
                break;
            case 3:
                interfaceC7168f0.mo30474U(new C1531X5((GestureDetectorOnGestureListenerC6966g) obj2, interfaceC7168f0, (InterfaceC7317r0) obj, 22));
                break;
            case 8:
                ReadableMap readableMap = (ReadableMap) obj2;
                ReadableMap readableMap2 = (ReadableMap) obj;
                C7322b c7322b = C7328g.f49221r;
                if (readableMap == null && readableMap2 == null) {
                    interfaceC7168f0.mo30484k(null);
                    break;
                } else {
                    try {
                        C7279I m31210b = C7274D.m31210b(new C7393i(readableMap != null ? AbstractC7323c.m31236c(readableMap) : new HashMap()), c7322b);
                        if (readableMap2 != null) {
                            HashMap hashMap = new HashMap();
                            ReadableMapKeySetIterator keySetIterator = readableMap2.keySetIterator();
                            while (keySetIterator.hasNextKey()) {
                                String nextKey = keySetIterator.nextKey();
                                String string = readableMap2.getString(nextKey);
                                if (string != null) {
                                    hashMap.put(nextKey, string);
                                }
                            }
                            m31210b.f48974g = AbstractC7386b.m31276q(hashMap);
                        }
                        interfaceC7168f0.mo30484k(m31210b);
                        break;
                    } catch (Exception e) {
                        c7322b.mo30504f(EnumC7361t2.ERROR, "Failed to deserialize user from map.", e);
                        interfaceC7168f0.mo30484k(null);
                        return;
                    }
                }
            default:
                ReadableMap readableMap3 = (ReadableMap) obj2;
                String str = (String) obj;
                if (readableMap3 != null) {
                    interfaceC7168f0.mo30469P(readableMap3.toHashMap(), str);
                    break;
                } else {
                    interfaceC7168f0.mo30461H(str);
                    break;
                }
        }
    }

    @Override // com.applovin.impl.C2830v0.c
    /* renamed from: a */
    public void mo14722a(C2830v0.b bVar) {
        ((C2830v0) this.f47940b).m15399a((C2830v0.c) this.f47941c, bVar);
    }

    @Override // io.sentry.android.core.InterfaceC6899E0
    /* renamed from: a */
    public void mo11148a() {
        Activity activity;
        AlertDialogC6913L0 alertDialogC6913L0 = (AlertDialogC6913L0) this.f47940b;
        WeakReference weakReference = (WeakReference) this.f47941c;
        if (AbstractC6855S1.m30601d().mo30560j().getFeedbackOptions().f48905i.mo30596e() || (activity = (Activity) weakReference.get()) == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        activity.runOnUiThread(new RunnableC6909J0(0, alertDialogC6913L0, activity));
    }
}
