package p000;

import android.graphics.drawable.Drawable;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: o52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12356o52 extends AbstractC11619jd1 {

    /* renamed from: b */
    public final /* synthetic */ int f53740b;

    /* renamed from: c */
    public final /* synthetic */ C12522p52 f53741c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12356o52(C12522p52 c12522p52, int i) {
        super(null);
        this.f53740b = i;
        this.f53741c = c12522p52;
    }

    @Override // p000.AbstractC11619jd1
    /* renamed from: a */
    public final void mo29488a(InterfaceC12711qF0 interfaceC12711qF0, Object obj, Object obj2) {
        switch (this.f53740b) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                C12522p52 c12522p52 = this.f53741c;
                C12522p52.m33140a(c12522p52, (String) obj, (String) obj2);
                break;
            case 1:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                C12522p52 c12522p522 = this.f53741c;
                C12522p52.m33140a(c12522p522, (String) obj, (String) obj2);
                break;
            case 2:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                C12522p52 c12522p523 = this.f53741c;
                C12522p52.m33140a(c12522p523, (Integer) obj, (Integer) obj2);
                break;
            case 3:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                C12522p52 c12522p524 = this.f53741c;
                C12522p52.m33140a(c12522p524, (Integer) obj, (Integer) obj2);
                break;
            case 4:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                C12522p52 c12522p525 = this.f53741c;
                C12522p52.m33140a(c12522p525, (String) obj, (String) obj2);
                break;
            case 5:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                C12522p52 c12522p526 = this.f53741c;
                C12522p52.m33140a(c12522p526, (String) obj, (String) obj2);
                break;
            case 6:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                String str = (String) obj2;
                if (!AbstractC10379bz0.m10859k(str, (String) obj)) {
                    C12522p52 c12522p527 = this.f53741c;
                    S92 reactContext = c12522p527.getReactContext();
                    AbstractC10379bz0.m10865q(reactContext, "context");
                    Drawable drawable = null;
                    if (str != null) {
                        int identifier = reactContext.getResources().getIdentifier(str, "drawable", reactContext.getPackageName());
                        if (identifier > 0) {
                            drawable = AbstractC12602pe0.m33386y(identifier, reactContext);
                        } else {
                            int identifier2 = reactContext.getResources().getIdentifier(str, "drawable", "android");
                            if (identifier2 > 0) {
                                drawable = AbstractC12602pe0.m33386y(identifier2, reactContext);
                            } else {
                                AbstractC6925S.m30769z("TabsScreen", "TabsScreen could not resolve drawable resource with the name ".concat(str));
                            }
                        }
                    }
                    c12522p527.setIcon(drawable);
                    break;
                }
                break;
            default:
                AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
                C12522p52 c12522p528 = this.f53741c;
                C12522p52.m33140a(c12522p528, (Drawable) obj, (Drawable) obj2);
                break;
        }
    }
}
