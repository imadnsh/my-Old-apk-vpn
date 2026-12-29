package p000;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OQ0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f10885a;

    /* renamed from: b */
    public final /* synthetic */ PQ0 f10886b;

    public /* synthetic */ OQ0(PQ0 pq0, int i) {
        this.f10885a = i;
        this.f10886b = pq0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        int i = this.f10885a;
        Ti2 ti2 = Ti2.f14964a;
        PQ0 pq0 = this.f10886b;
        switch (i) {
            case 0:
                Bundle bundle = Bundle.EMPTY;
                pq0.m32572c(bundle, "onLocaleSettingsChanged");
                pq0.m32572c(bundle, "onCalendarSettingsChanged");
                break;
            case 1:
                ReactApplicationContext m30095b = pq0.m32571b().m30095b();
                int i2 = 0;
                if (m30095b != null) {
                    ReactApplicationContext m30095b2 = pq0.m32571b().m30095b();
                    String string = m30095b2 != null ? m30095b2.getString(2131951626) : null;
                    ReactApplicationContext m30095b3 = pq0.m32571b().m30095b();
                    String string2 = m30095b3 != null ? m30095b3.getString(2131951625) : null;
                    if (AbstractC10379bz0.m10859k(string2, "true")) {
                        SharedPreferences.Editor edit = m30095b.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).edit();
                        edit.putBoolean("RCTI18nUtil_allowRTL", true);
                        edit.putBoolean("RCTI18nUtil_forceRTL", true);
                        edit.apply();
                    } else if (AbstractC10379bz0.m10859k(string, "true") || AbstractC10379bz0.m10859k(string, "false")) {
                        SharedPreferences.Editor edit2 = m30095b.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).edit();
                        edit2.putBoolean("RCTI18nUtil_allowRTL", AbstractC10379bz0.m10859k(string, "true"));
                        if (AbstractC10379bz0.m10859k(string2, "false")) {
                            edit2.putBoolean("RCTI18nUtil_forceRTL", false);
                        }
                        edit2.apply();
                    }
                }
                OQ0 oq0 = new OQ0(pq0, i2);
                pq0.f11559c = oq0;
                AbstractC12597pc1.f54937a.add(oq0);
                break;
            default:
                ArrayList arrayList = AbstractC12597pc1.f54937a;
                InterfaceC13254te0 interfaceC13254te0 = pq0.f11559c;
                AbstractC10379bz0.m10865q(interfaceC13254te0, "observer");
                AbstractC12597pc1.f54937a.remove(interfaceC13254te0);
                break;
        }
        return ti2;
    }
}
