package p000;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class HK1 extends C10319bf0 implements InterfaceC9040He0 {

    /* renamed from: b */
    public static final HK1 f5653b = new HK1(3, IK1.class, "handleOnInsetsChange", "handleOnInsetsChange(Lcom/th3rdwave/safeareacontext/SafeAreaProvider;Lcom/th3rdwave/safeareacontext/EdgeInsets;Lcom/th3rdwave/safeareacontext/Rect;)V", 1);

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EK1 ek1 = (EK1) obj;
        C1363UY c1363uy = (C1363UY) obj2;
        C11240hE1 c11240hE1 = (C11240hE1) obj3;
        AbstractC10379bz0.m10865q(ek1, "p0");
        AbstractC10379bz0.m10865q(c1363uy, "p1");
        AbstractC10379bz0.m10865q(c11240hE1, "p2");
        Context context = ek1.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int id = ek1.getId();
        EventDispatcher m4412z = LV1.m4412z(reactContext, id);
        if (m4412z != null) {
            m4412z.mo85g(new C9778Uw0(LV1.m4349E(reactContext), id, c1363uy, c11240hE1));
        }
        return Ti2.f14964a;
    }
}
