package p000;

import android.content.Context;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.unity3d.services.UnityAdsConstants;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: I */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C0529I implements Function2 {

    /* renamed from: b */
    public static final C0529I f6128b = new C0529I(0);

    /* renamed from: c */
    public static final C0529I f6129c = new C0529I(1);

    /* renamed from: d */
    public static final C0529I f6130d = new C0529I(2);

    /* renamed from: e */
    public static final C0529I f6131e = new C0529I(3);

    /* renamed from: f */
    public static final C0529I f6132f = new C0529I(4);

    /* renamed from: g */
    public static final C0529I f6133g = new C0529I(5);

    /* renamed from: h */
    public static final C0529I f6134h = new C0529I(6);

    /* renamed from: i */
    public static final C0529I f6135i = new C0529I(7);

    /* renamed from: j */
    public static final C0529I f6136j = new C0529I(8);

    /* renamed from: k */
    public static final C0529I f6137k = new C0529I(9);

    /* renamed from: l */
    public static final C0529I f6138l = new C0529I(10);

    /* renamed from: m */
    public static final C0529I f6139m = new C0529I(11);

    /* renamed from: a */
    public final /* synthetic */ int f6140a;

    public /* synthetic */ C0529I(int i) {
        this.f6140a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EnumC0452Gp enumC0452Gp;
        int i = this.f6140a;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        int i2 = 0;
        char c = 1;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                C1431Vd c1431Vd = (C1431Vd) obj;
                C10465cZ0 c10465cZ0 = (C10465cZ0) obj2;
                AbstractC10379bz0.m10865q(c1431Vd, "$this$loadConstantFromProperty");
                AbstractC10379bz0.m10865q(c10465cZ0, "it");
                break;
            case 1:
                C1431Vd c1431Vd2 = (C1431Vd) obj;
                C10465cZ0 c10465cZ02 = (C10465cZ0) obj2;
                AbstractC10379bz0.m10865q(c1431Vd2, "$this$loadConstantFromProperty");
                AbstractC10379bz0.m10865q(c10465cZ02, "it");
                break;
            case 2:
                break;
            case 3:
                VY0 vy0 = (VY0) obj;
                C13140su1 c13140su1 = (C13140su1) obj2;
                HashSet hashSet = C10913fE0.f44835d;
                AbstractC10379bz0.m10865q(vy0, "$this$deserializeToDescriptor");
                AbstractC10379bz0.m10865q(c13140su1, "proto");
                break;
            case 4:
                VY0 vy02 = (VY0) obj;
                C13140su1 c13140su12 = (C13140su1) obj2;
                int i3 = TE0.f14594d;
                AbstractC10379bz0.m10865q(vy02, "$this$deserializeToDescriptor");
                AbstractC10379bz0.m10865q(c13140su12, "proto");
                break;
            case 5:
                C14194zO0 c14194zO0 = (C14194zO0) obj;
                int[] iArr = (int[]) obj2;
                AbstractC10379bz0.m10865q(c14194zO0, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(iArr, "colors");
                c14194zO0.setColors(iArr);
                break;
            case 6:
                C14194zO0 c14194zO02 = (C14194zO0) obj;
                float[] fArr = (float[]) obj2;
                AbstractC10379bz0.m10865q(c14194zO02, AdaptyUiEventListener.VIEW);
                if (fArr != null) {
                    c14194zO02.setLocations(fArr);
                    break;
                }
                break;
            case 7:
                C14194zO0 c14194zO03 = (C14194zO0) obj;
                Pair pair = (Pair) obj2;
                AbstractC10379bz0.m10865q(c14194zO03, AdaptyUiEventListener.VIEW);
                float floatValue = pair != null ? ((Number) pair.f51157a).floatValue() : 0.5f;
                if (pair != null) {
                    f = ((Number) pair.f51158b).floatValue();
                }
                c14194zO03.f61807e = new float[]{floatValue, f};
                c14194zO03.m36308a();
                break;
            case 8:
                C14194zO0 c14194zO04 = (C14194zO0) obj;
                Pair pair2 = (Pair) obj2;
                AbstractC10379bz0.m10865q(c14194zO04, AdaptyUiEventListener.VIEW);
                c14194zO04.f61808f = new float[]{pair2 != null ? ((Number) pair2.f51157a).floatValue() : 0.5f, pair2 != null ? ((Number) pair2.f51158b).floatValue() : 1.0f};
                c14194zO04.m36308a();
                break;
            case 9:
                C14194zO0 c14194zO05 = (C14194zO0) obj;
                float[] fArr2 = (float[]) obj2;
                AbstractC10379bz0.m10865q(c14194zO05, AdaptyUiEventListener.VIEW);
                if (fArr2 == null) {
                    float[] fArr3 = new float[8];
                    while (i2 < 8) {
                        fArr3[i2] = 0.0f;
                        i2++;
                    }
                    fArr2 = fArr3;
                }
                c14194zO05.setBorderRadii(fArr2);
                break;
            case 10:
                C14194zO0 c14194zO06 = (C14194zO0) obj;
                Boolean bool = (Boolean) obj2;
                AbstractC10379bz0.m10865q(c14194zO06, AdaptyUiEventListener.VIEW);
                c14194zO06.setDither(bool != null ? bool.booleanValue() : true);
                break;
            case 11:
                long j = ((C8604zz) obj2).f62156a;
                if (j != 16) {
                    break;
                } else {
                    break;
                }
            case 12:
                View view = (View) obj;
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                AbstractC8978Ga2.m2699h0(view, (Integer) obj2);
                break;
            case 13:
                View view2 = (View) obj;
                String str = (String) obj2;
                AbstractC10379bz0.m10865q(view2, AdaptyUiEventListener.VIEW);
                if (str != null) {
                    EnumC0452Gp.f5279a.getClass();
                    enumC0452Gp = W81.m7857l(str);
                } else {
                    enumC0452Gp = null;
                }
                AbstractC8978Ga2.m2705l0(view2, enumC0452Gp);
                break;
            case 14:
                View view3 = (View) obj;
                ReadableArray readableArray = (ReadableArray) obj2;
                AbstractC10379bz0.m10865q(view3, AdaptyUiEventListener.VIEW);
                if (readableArray != null) {
                    ArrayList arrayList = new ArrayList();
                    int size = readableArray.size();
                    while (i2 < size) {
                        ReadableMap map = readableArray.getMap(i2);
                        Context context = view3.getContext();
                        AbstractC10379bz0.m10864p(context, "getContext(...)");
                        C6654gq m1069U = C90.m1069U(context, map);
                        if (m1069U != null) {
                            arrayList.add(m1069U);
                        }
                        i2++;
                    }
                    AbstractC8978Ga2.m2709n0(view3, arrayList);
                    break;
                } else {
                    AbstractC8978Ga2.m2709n0(view3, C12994s00.f56619a);
                    break;
                }
            case 15:
                InterfaceC11830kt1 interfaceC11830kt1 = (InterfaceC11830kt1) obj2;
                AbstractC10379bz0.m10865q((Object[]) obj, "<unused var>");
                AbstractC10379bz0.m10865q(interfaceC11830kt1, BaseJavaModule.METHOD_TYPE_PROMISE);
                ((NativeResponse) interfaceC11830kt1).m29231g();
                break;
            case 16:
                Object[] objArr = (Object[]) obj;
                InterfaceC11830kt1 interfaceC11830kt12 = (InterfaceC11830kt1) obj2;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                AbstractC10379bz0.m10865q(interfaceC11830kt12, BaseJavaModule.METHOD_TYPE_PROMISE);
                NativeResponse nativeResponse = (NativeResponse) objArr[0];
                nativeResponse.m29232h(Uv2.m7483R(EnumC10922fI1.f44875e), new C13658w40(nativeResponse, interfaceC11830kt12, i2));
                break;
            case 17:
                Object[] objArr2 = (Object[]) obj;
                InterfaceC11830kt1 interfaceC11830kt13 = (InterfaceC11830kt1) obj2;
                AbstractC10379bz0.m10865q(objArr2, "<destruct>");
                AbstractC10379bz0.m10865q(interfaceC11830kt13, BaseJavaModule.METHOD_TYPE_PROMISE);
                NativeResponse nativeResponse2 = (NativeResponse) objArr2[0];
                nativeResponse2.m29232h(Uv2.m7483R(EnumC10922fI1.f44875e), new C13658w40(nativeResponse2, interfaceC11830kt13, c == true ? 1 : 0));
                break;
            default:
                InterfaceC11830kt1 interfaceC11830kt14 = (InterfaceC11830kt1) obj2;
                AbstractC10379bz0.m10865q((Object[]) obj, "<unused var>");
                AbstractC10379bz0.m10865q(interfaceC11830kt14, BaseJavaModule.METHOD_TYPE_PROMISE);
                ((NativeRequest) interfaceC11830kt14).m29225c();
                break;
        }
        return ti2;
    }
}
