package p000;

import android.view.Menu;
import java.util.ArrayList;

/* renamed from: sV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13069sV0 implements InterfaceC13044sI1 {

    /* renamed from: a */
    public boolean f57031a;

    /* renamed from: b */
    public boolean f57032b;

    /* renamed from: c */
    public boolean f57033c;

    /* renamed from: d */
    public final Object f57034d;

    public C13069sV0() {
        this.f57031a = true;
        this.f57034d = new O31();
    }

    /* renamed from: a */
    public void m34259a() {
        this.f57032b = true;
        this.f57033c = true;
    }

    /* renamed from: b */
    public void m34260b() {
        if (this.f57031a) {
            return;
        }
        this.f57031a = true;
        ((ViewOnLayoutChangeListenerC11541j52) this.f57034d).post(new RunnableC10740eA1(this, 20));
    }

    /* renamed from: c */
    public void m34261c() {
        O31 o31 = (O31) this.f57034d;
        Object[] objArr = o31.f10620c;
        long[] jArr = o31.f10618a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof E31) {
                                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>");
                                E31 e31 = (E31) obj;
                                Object[] objArr2 = e31.f3111a;
                                int i4 = e31.f3112b;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    Object obj2 = objArr2[i5];
                                }
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                } else {
                    i++;
                }
            }
        }
        o31.m5129a();
    }

    /* renamed from: d */
    public void m34262d() {
        ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52 = (ViewOnLayoutChangeListenerC11541j52) this.f57034d;
        int i = 0;
        this.f57031a = false;
        if (this.f57032b) {
            this.f57032b = false;
            ViewOnLayoutChangeListenerC11541j52.m31440d(viewOnLayoutChangeListenerC11541j52);
        }
        if (this.f57033c) {
            this.f57033c = false;
            ViewOnLayoutChangeListenerC11541j52.m31438b(viewOnLayoutChangeListenerC11541j52);
            PH1 ph1 = viewOnLayoutChangeListenerC11541j52.f49780n;
            for (Object obj : (ArrayList) ph1.f11464a) {
                int i2 = i + 1;
                if (i < 0) {
                    Uv2.m7523p0();
                    throw null;
                }
                Menu menu = ((C0858Mp) ph1.f11465b).getMenu();
                AbstractC10379bz0.m10864p(menu, "getMenu(...)");
                ph1.m5585l(menu.getItem(i), ((C13174t52) obj).f57538a);
                i = i2;
            }
        }
    }

    public C13069sV0(ViewOnLayoutChangeListenerC11541j52 viewOnLayoutChangeListenerC11541j52) {
        this.f57034d = viewOnLayoutChangeListenerC11541j52;
    }
}
