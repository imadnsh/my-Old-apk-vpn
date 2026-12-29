package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.DynamicFromMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: IG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0546IG implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f6250a;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ReadableMap asMap$lambda$6;
        int asInt$lambda$3;
        boolean asBoolean$lambda$1;
        String asString$lambda$4;
        ReadableType _get_type_$lambda$7;
        ReadableArray asArray$lambda$5;
        boolean _get_isNull_$lambda$0;
        double asDouble$lambda$2;
        switch (this.f6250a) {
            case 0:
                return ((InterfaceC0481HG) obj).plus((InterfaceC0344FG) obj2);
            case 1:
                return ((InterfaceC0481HG) obj).plus((InterfaceC0344FG) obj2);
            case 2:
                C7887pP c7887pP = (C7887pP) obj2;
                return Uv2.m7484S(Integer.valueOf(((C9271Ll1) c7887pP.f17952d.f49898c).m4510h()), Float.valueOf(C10987fk0.m29585q(((C9217Kl1) c7887pP.f17952d.f49899d).m4181h(), -0.5f, 0.5f)), Integer.valueOf(c7887pP.mo8258m()));
            case 3:
                asMap$lambda$6 = DynamicFromMap.asMap$lambda$6((ReadableMap) obj, (String) obj2);
                return asMap$lambda$6;
            case 4:
                asInt$lambda$3 = DynamicFromMap.asInt$lambda$3((ReadableMap) obj, (String) obj2);
                return Integer.valueOf(asInt$lambda$3);
            case 5:
                asBoolean$lambda$1 = DynamicFromMap.asBoolean$lambda$1((ReadableMap) obj, (String) obj2);
                return Boolean.valueOf(asBoolean$lambda$1);
            case 6:
                asString$lambda$4 = DynamicFromMap.asString$lambda$4((ReadableMap) obj, (String) obj2);
                return asString$lambda$4;
            case 7:
                _get_type_$lambda$7 = DynamicFromMap._get_type_$lambda$7((ReadableMap) obj, (String) obj2);
                return _get_type_$lambda$7;
            case 8:
                asArray$lambda$5 = DynamicFromMap.asArray$lambda$5((ReadableMap) obj, (String) obj2);
                return asArray$lambda$5;
            case 9:
                _get_isNull_$lambda$0 = DynamicFromMap._get_isNull_$lambda$0((ReadableMap) obj, (String) obj2);
                return Boolean.valueOf(_get_isNull_$lambda$0);
            case 10:
                asDouble$lambda$2 = DynamicFromMap.asDouble$lambda$2((ReadableMap) obj, (String) obj2);
                return Double.valueOf(asDouble$lambda$2);
            case 11:
                ((Integer) obj2).getClass();
                AbstractC12843r40.m33749a((InterfaceC1537XB) obj, Cg2.m1345r0(1));
                return Ti2.f14964a;
            case 12:
                return Integer.valueOf(Long.signum(((HA0) obj).f5541b - ((HA0) obj2).f5541b));
            case 13:
                ((Integer) obj2).getClass();
                return new C8994Gi0(1);
            case 14:
                HK0 hk0 = (HK0) obj2;
                return Uv2.m7484S(Integer.valueOf(hk0.f5634d.f61775b.m4510h()), Integer.valueOf(hk0.f5634d.f61776c.m4510h()));
            case 15:
                C13866xM0 c13866xM0 = (C13866xM0) obj2;
                return Uv2.m7484S(Integer.valueOf(c13866xM0.f60304e.f61775b.m4510h()), Integer.valueOf(c13866xM0.f60304e.f61776c.m4510h()));
            case 16:
                Map mo1167d = ((CM0) obj2).mo1167d();
                if (mo1167d.isEmpty()) {
                    return null;
                }
                return mo1167d;
            case 17:
                View view = (View) obj;
                Qt2 qt2 = (Qt2) obj2;
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(qt2, "windowInsets");
                C9670Sw0 mo2445g = qt2.f12764a.mo2445g(647);
                AbstractC10379bz0.m10864p(mo2445g, "getInsets(...)");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                AbstractC10379bz0.m10863o(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams).setMargins(mo2445g.f14252a, mo2445g.f14253b, mo2445g.f14254c, mo2445g.f14255d);
                return Qt2.f12763b;
            case 18:
                LL1 ll1 = (LL1) obj;
                V31 v31 = (V31) obj2;
                if (!(v31 instanceof ZW1)) {
                    throw new IllegalArgumentException("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                }
                ZW1 zw1 = (ZW1) v31;
                Object invoke = ((Function2) B82.f881d.f11464a).invoke(ll1, zw1.getValue());
                if (invoke == null) {
                    return null;
                }
                InterfaceC10299bX1 mo4178c = zw1.mo4178c();
                AbstractC10379bz0.m10863o(mo4178c, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<kotlin.Any?>");
                return new C9433Ol1(invoke, mo4178c);
            case 19:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 20:
                C12887rL1 c12887rL1 = (C12887rL1) obj2;
                Map map = c12887rL1.f56081a;
                O31 o31 = c12887rL1.f56082b;
                Object[] objArr = o31.f10619b;
                Object[] objArr2 = o31.f10620c;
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
                                    int i4 = (i << 3) + i3;
                                    Object obj3 = objArr[i4];
                                    Map mo1167d2 = ((InterfaceC13213tL1) objArr2[i4]).mo1167d();
                                    if (mo1167d2.isEmpty()) {
                                        map.remove(obj3);
                                    } else {
                                        map.put(obj3, mo1167d2);
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                            }
                        }
                        if (i != length) {
                            i++;
                        }
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                return map;
            case 21:
                return obj2;
            case 22:
                C8380wd c8380wd = (C8380wd) obj2;
                return Uv2.m7510j(c8380wd.f59823b, PL1.m5605a(c8380wd.f59822a, PL1.f11494b, (LL1) obj));
            case 23:
                return Integer.valueOf(((C13506v72) obj2).f58858a);
            case 24:
                E82 e82 = (E82) obj2;
                return Uv2.m7510j(Float.valueOf(e82.f3159a), Float.valueOf(e82.f3160b));
            case 25:
                LL1 ll12 = (LL1) obj;
                F82 f82 = (F82) obj2;
                M92 m92 = new M92(f82.f4047a);
                OL1 ol1 = PL1.f11516x;
                return Uv2.m7510j(PL1.m5605a(m92, ol1, ll12), PL1.m5605a(new M92(f82.f4048b), ol1, ll12));
            case 26:
                return Integer.valueOf(((C12432oc0) obj2).f54099a);
            case 27:
                KO0 ko0 = (KO0) obj2;
                return Uv2.m7510j(ko0.f7889a, PL1.m5605a(ko0.f7890b, PL1.f11502j, (LL1) obj));
            case 28:
                return Float.valueOf(((C1377Um) obj2).f15713a);
            default:
                LL1 ll13 = (LL1) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    arrayList.add(PL1.m5605a((C8315vd) list.get(i5), PL1.f11495c, ll13));
                }
                return arrayList;
        }
    }

    public /* synthetic */ C0546IG(int i, byte b) {
        this.f6250a = i;
    }
}
