package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.react.bridge.WritableNativeMap;
import com.swmansion.reanimated.keyboard.WindowsInsetsManager;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.p022ui.AbstractActivityC6310l;
import java.util.ArrayList;

/* renamed from: Fb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0367Fb implements InterfaceC9255Ld1 {

    /* renamed from: a */
    public final /* synthetic */ int f4384a;

    /* renamed from: b */
    public final /* synthetic */ Object f4385b;

    public /* synthetic */ C0367Fb(Object obj, int i) {
        this.f4384a = i;
        this.f4385b = obj;
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        Qt2 applySafeAreaInsets$lambda$9;
        Qt2 onApplyWindowInsetsListener;
        switch (this.f4384a) {
            case 0:
                applySafeAreaInsets$lambda$9 = AndroidWebViewContainer.applySafeAreaInsets$lambda$9((AndroidWebViewContainer) this.f4385b, view, qt2);
                return applySafeAreaInsets$lambda$9;
            case 1:
                C2024cZ c2024cZ = (C2024cZ) this.f4385b;
                AbstractC10379bz0.m10865q(view, "v");
                Mt2 mt2 = qt2.f12764a;
                S92 s92 = c2024cZ.f22593a;
                ViewGroup m33286n = AbstractC12586pY0.m33286n(s92);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                boolean z = (c2024cZ.f22597e || AbstractC12586pY0.m33292t(s92) != 16 || c2024cZ.f22596d) ? false : true;
                C9670Sw0 mo2445g = mt2.mo2445g(2);
                AbstractC10379bz0.m10864p(mo2445g, "getInsets(...)");
                C9670Sw0 mo2445g2 = mt2.mo2445g(519);
                AbstractC10379bz0.m10864p(mo2445g2, "getInsets(...)");
                int i = !z ? 0 : mt2.mo2445g(8).f14255d;
                int i2 = mo2445g.f14252a;
                int i3 = c2024cZ.f22594b ? 0 : mo2445g2.f14253b;
                int i4 = mo2445g.f14254c;
                if (!c2024cZ.f22595c) {
                    i = Math.max(mo2445g.f14255d, i);
                }
                layoutParams.setMargins(i2, i3, i4, i);
                if (m33286n != null) {
                    m33286n.setLayoutParams(layoutParams);
                }
                return AbstractC13935xn2.m35851k(view, qt2);
            case 2:
                C0546IG c0546ig = (C0546IG) this.f4385b;
                AbstractC10379bz0.m10865q(view, "p0");
                return (Qt2) c0546ig.invoke(view, qt2);
            case 3:
                HB1 hb1 = (HB1) this.f4385b;
                AbstractC10379bz0.m10865q(view, "<unused var>");
                C9670Sw0 mo2445g3 = qt2.f12764a.mo2445g(647);
                AbstractC10379bz0.m10864p(mo2445g3, "getInsets(...)");
                InterfaceC13159t02 interfaceC13159t02 = hb1.f5549b;
                if (interfaceC13159t02 != null) {
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putDouble("left", AbstractC13263th0.m34702W(mo2445g3.f14252a));
                    writableNativeMap.putDouble("top", AbstractC13263th0.m34702W(mo2445g3.f14253b));
                    writableNativeMap.putDouble("bottom", AbstractC13263th0.m34702W(mo2445g3.f14255d));
                    writableNativeMap.putDouble("right", AbstractC13263th0.m34702W(mo2445g3.f14254c));
                    interfaceC13159t02.updateState(writableNativeMap);
                } else {
                    S92 s922 = hb1.f5548a;
                    s922.runOnNativeModulesQueueThread(new GB1(hb1, mo2445g3, s922));
                }
                return Qt2.f12763b;
            case 4:
                KT1 kt1 = (KT1) this.f4385b;
                AbstractC10379bz0.m10865q(view, "<unused var>");
                kt1.f7970f = qt2.f12764a.mo2445g(8).f14255d;
                if (!kt1.f7968d) {
                    kt1.m4132f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                return qt2;
            case 5:
                C10116aN1 c10116aN1 = (C10116aN1) this.f4385b;
                AbstractC10379bz0.m10865q(view, "<unused var>");
                c10116aN1.m9245q(qt2);
                return qt2;
            case 6:
                D42 d42 = (D42) this.f4385b;
                ArrayList arrayList = d42.f2417b;
                Mt2 mt22 = qt2.f12764a;
                C9670Sw0 m6812b = C9670Sw0.m6812b(mt22.mo2445g(519), mt22.mo2445g(64));
                C9670Sw0 m6812b2 = C9670Sw0.m6812b(mt22.mo2446h(519), mt22.mo2446h(64));
                if (!m6812b.equals(d42.f2418c) || !m6812b2.equals(d42.f2419d)) {
                    d42.f2418c = m6812b;
                    d42.f2419d = m6812b2;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = ((C9233Kt1) arrayList.get(size)).f8254a;
                        int size2 = arrayList2.size() - 1;
                        if (size2 >= 0) {
                            throw AbstractC13186t92.m34590h(size2, arrayList2);
                        }
                    }
                }
                return qt2;
            case 7:
                onApplyWindowInsetsListener = ((WindowsInsetsManager) this.f4385b).onApplyWindowInsetsListener(view, qt2);
                return onApplyWindowInsetsListener;
            default:
                return AbstractActivityC6310l.m28415a((AbstractActivityC6310l) this.f4385b, view, qt2);
        }
    }
}
