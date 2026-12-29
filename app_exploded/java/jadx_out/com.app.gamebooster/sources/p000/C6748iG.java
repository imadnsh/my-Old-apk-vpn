package p000;

import com.app.gamebooster.turbomodule.apkupdater.NativeApkUpdaterModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableMap;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: iG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C6748iG implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f47013a;

    /* renamed from: b */
    public final /* synthetic */ Object f47014b;

    /* renamed from: c */
    public final /* synthetic */ Object f47015c;

    /* renamed from: d */
    public final /* synthetic */ Object f47016d;

    /* renamed from: e */
    public final /* synthetic */ Object f47017e;

    public /* synthetic */ C6748iG(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.f47013a = i;
        this.f47014b = obj;
        this.f47015c = obj2;
        this.f47016d = obj3;
        this.f47017e = obj4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long mo2549a;
        Ti2 schedulePoll$lambda$17;
        switch (this.f47013a) {
            case 0:
                C10768eN0 c10768eN0 = (C10768eN0) this.f47014b;
                O82 o82 = (O82) this.f47015c;
                B82 b82 = (B82) this.f47016d;
                C10038Zr0 c10038Zr0 = (C10038Zr0) this.f47017e;
                if (c10768eN0.m29104b()) {
                    C11197gz2 c11197gz2 = c10768eN0.f44050d;
                    C7459jG c7459jG = c10768eN0.f44068v;
                    C7459jG c7459jG2 = c10768eN0.f44069w;
                    YE1 ye1 = new YE1();
                    C0567Ib c0567Ib = new C0567Ib(c11197gz2, c7459jG, ye1, 12);
                    InterfaceC9763Uo1 interfaceC9763Uo1 = o82.f10685a;
                    interfaceC9763Uo1.mo5915a(b82, c10038Zr0, c0567Ib, c7459jG2);
                    R82 r82 = new R82(o82, interfaceC9763Uo1);
                    o82.f10686b.set(r82);
                    ye1.f18428a = r82;
                    c10768eN0.f44051e = r82;
                }
                return new C8110sa(1);
            case 1:
                V31 v31 = (V31) this.f47014b;
                C11183gv0 c11183gv0 = (C11183gv0) this.f47015c;
                VE1 ve1 = (VE1) this.f47016d;
                InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f47017e;
                long longValue = ((Long) obj).longValue();
                InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) v31.getValue();
                long longValue2 = interfaceC10548d02 != null ? ((Number) interfaceC10548d02.getValue()).longValue() : longValue;
                long j = c11183gv0.f45920c;
                X31 x31 = c11183gv0.f45918a;
                if (j == Long.MIN_VALUE || ve1.f16160a != AbstractC6490eM.m29043L(interfaceC1218SG.getCoroutineContext())) {
                    c11183gv0.f45920c = longValue;
                    Object[] objArr = x31.f17378a;
                    int i = x31.f17380c;
                    for (int i2 = 0; i2 < i; i2++) {
                        ((C10694dv0) objArr[i2]).f43711g = true;
                    }
                    ve1.f16160a = AbstractC6490eM.m29043L(interfaceC1218SG.getCoroutineContext());
                }
                float f = ve1.f16160a;
                if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    Object[] objArr2 = x31.f17378a;
                    int i3 = x31.f17380c;
                    for (int i4 = 0; i4 < i3; i4++) {
                        C10694dv0 c10694dv0 = (C10694dv0) objArr2[i4];
                        c10694dv0.f43708d.setValue(c10694dv0.f43709e.f49802c);
                        c10694dv0.f43711g = true;
                    }
                } else {
                    long j2 = (long) ((longValue2 - c11183gv0.f45920c) / f);
                    Object[] objArr3 = x31.f17378a;
                    int i5 = x31.f17380c;
                    boolean z = true;
                    for (int i6 = 0; i6 < i5; i6++) {
                        C10694dv0 c10694dv02 = (C10694dv0) objArr3[i6];
                        if (!c10694dv02.f43710f) {
                            c10694dv02.f43713i.f45919b.setValue(Boolean.FALSE);
                            if (c10694dv02.f43711g) {
                                c10694dv02.f43711g = false;
                                c10694dv02.f43712h = j2;
                            }
                            long j3 = j2 - c10694dv02.f43712h;
                            c10694dv02.f43708d.setValue(c10694dv02.f43709e.mo6755f(j3));
                            c10694dv02.f43710f = c10694dv02.f43709e.m6752c(j3);
                        }
                        if (!c10694dv02.f43710f) {
                            z = false;
                        }
                    }
                    c11183gv0.f45921d.setValue(Boolean.valueOf(!z));
                }
                return Ti2.f14964a;
            case 2:
                List list = (List) this.f47014b;
                WE1 we1 = (WE1) this.f47015c;
                List list2 = (List) this.f47016d;
                C13699wK0 c13699wK0 = (C13699wK0) this.f47017e;
                C12805qr1 c12805qr1 = (C12805qr1) obj;
                W12 w12 = c12805qr1.f55809e;
                int mo2552d = w12 != null ? w12.mo2552d() : 0;
                int i7 = 0;
                for (int i8 = 0; i8 < mo2552d; i8++) {
                    if (c13699wK0.f59662q == EnumC8937Fg1.f4454a) {
                        W12 w122 = c12805qr1.f55809e;
                        mo2549a = 4294967295L & (w122 != null ? w122.mo2549a(i8) : 0L);
                    } else {
                        W12 w123 = c12805qr1.f55809e;
                        mo2549a = (w123 != null ? w123.mo2549a(i8) : 0L) >> 32;
                    }
                    i7 += (int) mo2549a;
                }
                if (list != null) {
                    list.add(Integer.valueOf(i7));
                }
                if (we1.f16818a != list2.size()) {
                    we1.f16818a++;
                }
                return Ti2.f14964a;
            case 3:
                SL0 sl0 = (SL0) this.f47014b;
                DL0 dl0 = (DL0) this.f47015c;
                Y12 y12 = (Y12) this.f47016d;
                InterfaceC12968rr1 interfaceC12968rr1 = (InterfaceC12968rr1) this.f47017e;
                C12273ne0 c12273ne0 = new C12273ne0();
                c12273ne0.f53351b = dl0;
                c12273ne0.f53352c = y12;
                c12273ne0.f53353d = interfaceC12968rr1;
                c12273ne0.f53350a = true;
                sl0.f13823c = c12273ne0;
                return new C0747L8(sl0, 7);
            case 4:
                VE1 ve12 = (VE1) this.f47014b;
                C2018cT c2018cT = (C2018cT) this.f47015c;
                C11423iO1 c11423iO1 = (C11423iO1) this.f47016d;
                C0678K9 c0678k9 = (C0678K9) this.f47017e;
                C6706hd c6706hd = (C6706hd) obj;
                float floatValue = ((Number) c6706hd.f46409e.getValue()).floatValue() - ve12.f16160a;
                if (!AbstractC11205h21.m29978a(floatValue)) {
                    if (!AbstractC11205h21.m29978a(floatValue - c2018cT.m11043c(c11423iO1, floatValue))) {
                        c6706hd.m30078a();
                        return Ti2.f14964a;
                    }
                    ve12.f16160a += floatValue;
                }
                if (((Boolean) c0678k9.invoke(Float.valueOf(ve12.f16160a))).booleanValue()) {
                    c6706hd.m30078a();
                }
                return Ti2.f14964a;
            default:
                schedulePoll$lambda$17 = NativeApkUpdaterModule.schedulePoll$lambda$17((AtomicBoolean) this.f47014b, (NativeApkUpdaterModule) this.f47015c, (AtomicReference) this.f47016d, (Promise) this.f47017e, (WritableMap) obj);
                return schedulePoll$lambda$17;
        }
    }

    public /* synthetic */ C6748iG(ArrayList arrayList, WE1 we1, List list, int i, C13699wK0 c13699wK0) {
        this.f47013a = 2;
        this.f47014b = arrayList;
        this.f47015c = we1;
        this.f47016d = list;
        this.f47017e = c13699wK0;
    }
}
