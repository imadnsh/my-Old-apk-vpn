package p000;

import android.os.SystemClock;
import android.os.Trace;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Mh2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f9557a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f9558b;

    /* renamed from: c */
    public final /* synthetic */ ArrayDeque f9559c;

    /* renamed from: d */
    public final /* synthetic */ ArrayList f9560d;

    /* renamed from: e */
    public final /* synthetic */ long f9561e;

    /* renamed from: f */
    public final /* synthetic */ long f9562f;

    /* renamed from: g */
    public final /* synthetic */ long f9563g;

    /* renamed from: h */
    public final /* synthetic */ long f9564h;

    /* renamed from: i */
    public final /* synthetic */ C10820ei2 f9565i;

    public Mh2(C10820ei2 c10820ei2, int i, ArrayList arrayList, ArrayDeque arrayDeque, ArrayList arrayList2, long j, long j2, long j3, long j4) {
        this.f9565i = c10820ei2;
        this.f9557a = i;
        this.f9558b = arrayList;
        this.f9559c = arrayDeque;
        this.f9560d = arrayList2;
        this.f9561e = j;
        this.f9562f = j2;
        this.f9563g = j3;
        this.f9564h = j4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10820ei2 c10820ei2 = this.f9565i;
        new ArrayList().add("BatchId: " + String.valueOf(this.f9557a));
        AbstractC11621je0.m31682i("DispatchUI".concat(""));
        try {
            try {
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = this.f9558b;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Rh2 rh2 = (Rh2) it.next();
                        try {
                            rh2.mo6089c();
                        } catch (RetryableMountingLayerException e) {
                            if (rh2.mo6087a() == 0) {
                                rh2.mo6088b();
                                c10820ei2.f44318g.add(rh2);
                            } else {
                                ReactSoftExceptionLogger.logSoftException(C10820ei2.f44311A, new ReactNoCrashSoftException(e));
                            }
                        } catch (Throwable th) {
                            ReactSoftExceptionLogger.logSoftException(C10820ei2.f44311A, th);
                        }
                    }
                }
                ArrayDeque arrayDeque = this.f9559c;
                if (arrayDeque != null) {
                    Iterator it2 = arrayDeque.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC10167ai2) it2.next()).execute();
                    }
                }
                ArrayList arrayList2 = this.f9560d;
                if (arrayList2 != null) {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC10167ai2) it3.next()).execute();
                    }
                }
                if (c10820ei2.f44325n && c10820ei2.f44327p == 0) {
                    c10820ei2.f44327p = this.f9561e;
                    long uptimeMillis2 = SystemClock.uptimeMillis();
                    c10820ei2.f44328q = uptimeMillis2;
                    c10820ei2.f44329r = this.f9562f;
                    c10820ei2.f44330s = this.f9563g;
                    c10820ei2.f44331t = uptimeMillis;
                    c10820ei2.f44332u = uptimeMillis2;
                    c10820ei2.f44335x = this.f9564h;
                    AbstractC13263th0.m34716g("delayBeforeDispatchViewUpdates", 0);
                    AbstractC13263th0.m34725r("delayBeforeDispatchViewUpdates", 0);
                    AbstractC13263th0.m34716g("delayBeforeBatchRunStart", 0);
                    AbstractC13263th0.m34725r("delayBeforeBatchRunStart", 0);
                }
                c10820ei2.f44313b.clearLayoutAnimation();
                E91 e91 = c10820ei2.f44322k;
                if (e91 != null) {
                    ((C0359FT) e91).m2287a();
                }
                Trace.endSection();
            } catch (Exception e2) {
                c10820ei2.f44324m = true;
                throw e2;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }
}
