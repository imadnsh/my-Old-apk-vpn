package p000;

import android.os.Build;
import java.lang.reflect.Method;

/* renamed from: z11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14138z11 {

    /* renamed from: a */
    public Method f61599a;

    /* renamed from: b */
    public Method f61600b;

    /* renamed from: c */
    public Method f61601c;

    public C14138z11(Method method, Method method2, Method method3) {
        this.f61599a = method;
        this.f61600b = method2;
        this.f61601c = method3;
    }

    /* renamed from: a */
    public static void m36268a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
