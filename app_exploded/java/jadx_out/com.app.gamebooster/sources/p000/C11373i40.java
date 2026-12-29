package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import com.safedk.android.analytics.brandsafety.C5626m;
import kotlin.jvm.functions.Function1;

/* renamed from: i40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C11373i40 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f46861a;

    /* renamed from: b */
    public final /* synthetic */ Context f46862b;

    /* renamed from: c */
    public final /* synthetic */ String f46863c;

    public /* synthetic */ C11373i40(Context context, String str, int i) {
        this.f46861a = i;
        this.f46862b = context;
        this.f46863c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ImageView imageView = (ImageView) obj;
        switch (this.f46861a) {
            case 0:
                AbstractC10379bz0.m10865q(imageView, C5626m.f40484t);
                ComponentCallbacks2C13368uH1 m16010c = ComponentCallbacks2C2920a.m16010c(this.f46862b);
                m16010c.getClass();
                ((C12224nH1) new C12224nH1(m16010c.f58336a, m16010c, Drawable.class, m16010c.f58337b).m32674w(this.f46863c).m3901n(new C0734Kw(), true)).m32673v(imageView);
                break;
            case 1:
                AbstractC10379bz0.m10865q(imageView, C5626m.f40484t);
                ComponentCallbacks2C13368uH1 m16010c2 = ComponentCallbacks2C2920a.m16010c(this.f46862b);
                m16010c2.getClass();
                ((C12224nH1) new C12224nH1(m16010c2.f58336a, m16010c2, Drawable.class, m16010c2.f58337b).m32674w(this.f46863c).m3901n(new C0734Kw(), true)).m32673v(imageView);
                break;
            default:
                AbstractC10379bz0.m10865q(imageView, C5626m.f40484t);
                ComponentCallbacks2C13368uH1 m16010c3 = ComponentCallbacks2C2920a.m16010c(this.f46862b);
                m16010c3.getClass();
                ((C12224nH1) new C12224nH1(m16010c3.f58336a, m16010c3, Drawable.class, m16010c3.f58337b).m32674w(this.f46863c).m3901n(new C0734Kw(), true)).m32673v(imageView);
                break;
        }
        return Ti2.f14964a;
    }
}
