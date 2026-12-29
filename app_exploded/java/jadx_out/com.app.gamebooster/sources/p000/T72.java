package p000;

import android.webkit.WebView;
import androidx.datastore.core.CorruptionException;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;
import com.ironsource.C3659Ud;
import com.ironsource.C4908b1;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class T72 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f14447a;

    public /* synthetic */ T72(int i) {
        this.f14447a = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PX1 px1;
        C4908b1 m19856a;
        UniversalRequestStoreOuterClass.UniversalRequestStore createDataStore$lambda$2;
        int i = this.f14447a;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                W72 w72 = (W72) obj;
                Integer m7838d = w72.m7838d();
                if (m7838d == null) {
                    return null;
                }
                int intValue = m7838d.intValue();
                long j = w72.f16742f;
                int i2 = C13512v92.f58876c;
                return new C1355UQ(0, intValue - ((int) (j & 4294967295L)));
            case 1:
                W72 w722 = (W72) obj;
                Integer m7837c = w722.m7837c();
                if (m7837c == null) {
                    return null;
                }
                int intValue2 = m7837c.intValue();
                long j2 = w722.f16742f;
                int i3 = C13512v92.f58876c;
                return new C1355UQ(((int) (j2 & 4294967295L)) - intValue2, 0);
            case 2:
                W72 w723 = (W72) obj;
                Integer m7836b = w723.m7836b();
                if (m7836b == null) {
                    return null;
                }
                int intValue3 = m7836b.intValue();
                long j3 = w723.f16742f;
                int i4 = C13512v92.f58876c;
                return new C1355UQ(0, intValue3 - ((int) (j3 & 4294967295L)));
            case 3:
                List list = (List) obj;
                Object obj2 = list.get(1);
                AbstractC10379bz0.m10863o(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                EnumC8937Fg1 enumC8937Fg1 = ((Boolean) obj2).booleanValue() ? EnumC8937Fg1.f4454a : EnumC8937Fg1.f4455b;
                Object obj3 = list.get(0);
                AbstractC10379bz0.m10863o(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new C10735e82(enumC8937Fg1, ((Float) obj3).floatValue());
            case 4:
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list2 = (List) obj;
                Object obj4 = list2.get(0);
                PH1 ph1 = PL1.f11493a;
                Boolean bool = Boolean.FALSE;
                C8380wd c8380wd = (AbstractC10379bz0.m10859k(obj4, bool) || obj4 == null) ? null : (C8380wd) ((Function1) ph1.f11465b).invoke(obj4);
                AbstractC10379bz0.m10862n(c8380wd);
                Object obj5 = list2.get(1);
                int i5 = C13512v92.f58876c;
                C13512v92 c13512v92 = (AbstractC10379bz0.m10859k(obj5, bool) || obj5 == null) ? null : (C13512v92) ((Function1) PL1.f11508p.f11465b).invoke(obj5);
                AbstractC10379bz0.m10862n(c13512v92);
                return new B82(c8380wd, c13512v92.f58877a, (C13512v92) null);
            case 5:
                C8315vd c8315vd = (C8315vd) obj;
                Object obj6 = c8315vd.f59219a;
                if (obj6 instanceof LO0) {
                    AbstractC10379bz0.m10863o(obj6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                    C11879l92 mo3795b = ((LO0) obj6).mo3795b();
                    if (mo3795b != null && (mo3795b.f51384a != null || mo3795b.f51385b != null || mo3795b.f51386c != null || mo3795b.f51387d != null)) {
                        Object obj7 = c8315vd.f59219a;
                        AbstractC10379bz0.m10863o(obj7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation");
                        C11879l92 mo3795b2 = ((LO0) obj7).mo3795b();
                        if (mo3795b2 == null || (px1 = mo3795b2.f51384a) == null) {
                            px1 = new PX1(0L, 0L, (C12432oc0) null, (C11289hc0) null, (C11452ic0) null, (AbstractC9087Ib0) null, (String) null, 0L, (C1377Um) null, (E82) null, (JQ0) null, 0L, (C13506v72) null, (C13064sS1) null, 65535);
                        }
                        return Uv2.m7510j(c8315vd, new C8315vd(px1, c8315vd.f59220b, c8315vd.f59221c));
                    }
                }
                return Uv2.m7510j(c8315vd);
            case 6:
                ((YP1) obj).mo100a(UP1.f15393A, ti2);
                return ti2;
            case 7:
                ((InterfaceC13254te0) obj).invoke();
                return ti2;
            case 8:
                JavaScriptTypedArray javaScriptTypedArray = (JavaScriptTypedArray) obj;
                AbstractC10379bz0.m10865q(javaScriptTypedArray, "it");
                return javaScriptTypedArray;
            case 9:
                m19856a = C3659Ud.m19856a((C4908b1) obj);
                return m19856a;
            case 10:
                createDataStore$lambda$2 = UniversalRequestDataStoreProvider.createDataStore$lambda$2((CorruptionException) obj);
                return createDataStore$lambda$2;
            case 11:
                return new C7621ld(((Float) obj).floatValue());
            case 12:
                return new C7621ld(((Integer) obj).intValue());
            case 13:
                return Integer.valueOf((int) ((C7621ld) obj).f51675a);
            case 14:
                return new C7621ld(((C0432GV) obj).f5027a);
            case 15:
                return new C0432GV(((C7621ld) obj).f51675a);
            case 16:
                C0561IV c0561iv = (C0561IV) obj;
                return new C7687md(Float.intBitsToFloat((int) (c0561iv.f6426a >> 32)), Float.intBitsToFloat((int) (c0561iv.f6426a & 4294967295L)));
            case 17:
                C7687md c7687md = (C7687md) obj;
                return new C0561IV((Float.floatToRawIntBits(c7687md.f52609a) << 32) | (Float.floatToRawIntBits(c7687md.f52610b) & 4294967295L));
            case 18:
                C12417oV1 c12417oV1 = (C12417oV1) obj;
                return new C7687md(Float.intBitsToFloat((int) (c12417oV1.f54032a >> 32)), Float.intBitsToFloat((int) (c12417oV1.f54032a & 4294967295L)));
            case 19:
                C7687md c7687md2 = (C7687md) obj;
                return new C12417oV1((Float.floatToRawIntBits(c7687md2.f52609a) << 32) | (Float.floatToRawIntBits(c7687md2.f52610b) & 4294967295L));
            case 20:
                C13089sd1 c13089sd1 = (C13089sd1) obj;
                return new C7687md(Float.intBitsToFloat((int) (c13089sd1.f57104a >> 32)), Float.intBitsToFloat((int) (c13089sd1.f57104a & 4294967295L)));
            case 21:
                C7687md c7687md3 = (C7687md) obj;
                return new C13089sd1((Float.floatToRawIntBits(c7687md3.f52609a) << 32) | (Float.floatToRawIntBits(c7687md3.f52610b) & 4294967295L));
            case 22:
                long j4 = ((C14125yx0) obj).f61522a;
                return new C7687md((int) (j4 >> 32), (int) (j4 & 4294967295L));
            case 23:
                C7687md c7687md4 = (C7687md) obj;
                return new C14125yx0((Math.round(c7687md4.f52609a) << 32) | (Math.round(c7687md4.f52610b) & 4294967295L));
            case 24:
                long j5 = ((C9024Gx0) obj).f5379a;
                return new C7687md((int) (j5 >> 32), (int) (j5 & 4294967295L));
            case 25:
                C7687md c7687md5 = (C7687md) obj;
                int round = Math.round(c7687md5.f52609a);
                if (round < 0) {
                    round = 0;
                }
                return new C9024Gx0((round << 32) | ((Math.round(c7687md5.f52610b) >= 0 ? r1 : 0) & 4294967295L));
            case 26:
                C11403iE1 c11403iE1 = (C11403iE1) obj;
                return new C7821od(c11403iE1.f47005a, c11403iE1.f47006b, c11403iE1.f47007c, c11403iE1.f47008d);
            case 27:
                C7821od c7821od = (C7821od) obj;
                return new C11403iE1(c7821od.f54104a, c7821od.f54105b, c7821od.f54106c, c7821od.f54107d);
            case 28:
                return Float.valueOf(((C7621ld) obj).f51675a);
            default:
                WebViewActivity webViewActivity = (WebViewActivity) obj;
                AbstractC10379bz0.m10865q(webViewActivity, "it");
                WebView webView = webViewActivity.f26650f;
                if (webView == null) {
                    AbstractC10379bz0.m10851d0("webView");
                    throw null;
                }
                String url = webView.getUrl();
                if (url == null) {
                    url = "";
                }
                webViewActivity.m16087g(IronSourceConstants.EVENTS_PROGRAMMATIC, url, "");
                return ti2;
        }
    }
}
