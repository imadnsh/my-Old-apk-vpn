package p000;

import android.graphics.Point;
import android.util.Pair;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.reactnative.AppLovinMAXModuleImpl;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import java.io.IOException;

/* renamed from: wg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class RunnableC8383wg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59858a;

    /* renamed from: b */
    public final /* synthetic */ boolean f59859b;

    /* renamed from: c */
    public final /* synthetic */ Object f59860c;

    /* renamed from: d */
    public final /* synthetic */ Object f59861d;

    /* renamed from: e */
    public final /* synthetic */ Object f59862e;

    /* renamed from: f */
    public final /* synthetic */ Object f59863f;

    /* renamed from: g */
    public final /* synthetic */ Object f59864g;

    public /* synthetic */ RunnableC8383wg(C11197gz2 c11197gz2, boolean z, Promise promise, String str, String str2, Object obj) {
        this.f59858a = 3;
        this.f59860c = c11197gz2;
        this.f59859b = z;
        this.f59861d = promise;
        this.f59862e = str;
        this.f59863f = str2;
        this.f59864g = obj;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, xY0] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f59858a) {
            case 0:
                ((AppLovinMAXModuleImpl) this.f59860c).lambda$createAdView$4((MaxAdFormat) this.f59861d, (String) this.f59862e, (String) this.f59863f, (Point) this.f59864g, this.f59859b);
                return;
            case 1:
                C13727wY0 c13727wY0 = (C13727wY0) this.f59860c;
                YP0 yp0 = (YP0) this.f59862e;
                C11279hY0 c11279hY0 = (C11279hY0) this.f59863f;
                IOException iOException = (IOException) this.f59864g;
                this.f59861d.mo7138i(c13727wY0.f59768a, c13727wY0.f59769b, yp0, c11279hY0, iOException, this.f59859b);
                return;
            case 2:
                C10251bA2 c10251bA2 = (C10251bA2) this.f59860c;
                Pair pair = (Pair) this.f59861d;
                YP0 yp02 = (YP0) this.f59862e;
                C11279hY0 c11279hY02 = (C11279hY0) this.f59863f;
                IOException iOException2 = (IOException) this.f59864g;
                ((C1483WM) ((GY0) c10251bA2.f21692b).f5061h).mo7138i(((Integer) pair.first).intValue(), (C12912rY0) pair.second, yp02, c11279hY02, iOException2, this.f59859b);
                return;
            default:
                final C11197gz2 c11197gz2 = (C11197gz2) this.f59860c;
                final Promise promise = (Promise) this.f59861d;
                final String str = (String) this.f59862e;
                final String str2 = (String) this.f59863f;
                final YE1 ye1 = new YE1();
                final Object obj = this.f59864g;
                final boolean z = this.f59859b;
                InterfaceC11945ld1 interfaceC11945ld1 = new InterfaceC11945ld1() { // from class: cv2
                    @Override // p000.InterfaceC11945ld1
                    /* renamed from: a */
                    public final void mo8266a(Object obj2) {
                        AbstractC9313Mf1 abstractC9313Mf1 = (AbstractC9313Mf1) obj2;
                        AbstractC10379bz0.m10865q(abstractC9313Mf1, "state");
                        boolean z2 = abstractC9313Mf1 instanceof C9259Lf1;
                        C11197gz2 c11197gz22 = C11197gz2.this;
                        YE1 ye12 = ye1;
                        Promise promise2 = promise;
                        if (z2) {
                            C13330u31 c13330u31 = (C13330u31) c11197gz22.f45979b;
                            Object obj3 = ye12.f18428a;
                            if (obj3 == null) {
                                AbstractC10379bz0.m10851d0("stateObserver");
                                throw null;
                            }
                            c13330u31.mo6707h((InterfaceC11945ld1) obj3);
                            promise2.resolve(obj);
                            return;
                        }
                        if (abstractC9313Mf1 instanceof C9151Jf1) {
                            C13330u31 c13330u312 = (C13330u31) c11197gz22.f45979b;
                            Object obj4 = ye12.f18428a;
                            if (obj4 == null) {
                                AbstractC10379bz0.m10851d0("stateObserver");
                                throw null;
                            }
                            c13330u312.mo6707h((InterfaceC11945ld1) obj4);
                            Throwable th = ((C9151Jf1) abstractC9313Mf1).f7326a;
                            boolean z3 = z;
                            String str3 = str;
                            String str4 = str2;
                            if (!z3) {
                                String message = th.getMessage();
                                if (message != null) {
                                    str4 = message;
                                }
                                promise2.reject(str3, str4, th);
                                return;
                            }
                            String message2 = th.getMessage();
                            if (message2 != null) {
                                str4 = message2;
                            }
                            WritableMap createMap = Arguments.createMap();
                            WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, str3);
                            m34589g.putString("message", str4);
                            createMap.putMap("error", m34589g);
                            promise2.resolve(createMap);
                        }
                    }
                };
                ye1.f18428a = interfaceC11945ld1;
                try {
                    ((C13330u31) c11197gz2.f45979b).m6704e(interfaceC11945ld1);
                    return;
                } catch (Exception e) {
                    try {
                        C13330u31 c13330u31 = (C13330u31) c11197gz2.f45979b;
                        Object obj2 = ye1.f18428a;
                        if (obj2 == null) {
                            AbstractC10379bz0.m10851d0("stateObserver");
                            throw null;
                        }
                        c13330u31.mo6707h((InterfaceC11945ld1) obj2);
                        if (!z) {
                            String message = e.getMessage();
                            if (message != null) {
                                str2 = message;
                            }
                            promise.reject(str, str2, e);
                            return;
                        }
                        String message2 = e.getMessage();
                        if (message2 != null) {
                            str2 = message2;
                        }
                        WritableMap createMap = Arguments.createMap();
                        WritableMap m34589g = AbstractC13186t92.m34589g(createMap, "createMap(...)", BackendInternalErrorDeserializer.CODE, str);
                        m34589g.putString("message", str2);
                        createMap.putMap("error", m34589g);
                        promise.resolve(createMap);
                        return;
                    } catch (Throwable th) {
                        if (z) {
                            String message3 = e.getMessage();
                            if (message3 != null) {
                                str2 = message3;
                            }
                            WritableMap createMap2 = Arguments.createMap();
                            WritableMap m34589g2 = AbstractC13186t92.m34589g(createMap2, "createMap(...)", BackendInternalErrorDeserializer.CODE, str);
                            m34589g2.putString("message", str2);
                            createMap2.putMap("error", m34589g2);
                            promise.resolve(createMap2);
                        } else {
                            String message4 = e.getMessage();
                            if (message4 != null) {
                                str2 = message4;
                            }
                            promise.reject(str, str2, e);
                        }
                        throw th;
                    }
                }
        }
    }

    public /* synthetic */ RunnableC8383wg(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z, int i) {
        this.f59858a = i;
        this.f59860c = obj;
        this.f59861d = obj2;
        this.f59862e = obj3;
        this.f59863f = obj4;
        this.f59864g = obj5;
        this.f59859b = z;
    }
}
