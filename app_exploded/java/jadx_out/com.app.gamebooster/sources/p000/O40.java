package p000;

import com.adapty.internal.crossplatform.p005ui.ExtKt;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import java.util.Date;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class O40 implements AdaptyUiTagResolver, AdaptyUiTimerResolver {

    /* renamed from: a */
    public final /* synthetic */ Map f10627a;

    public /* synthetic */ O40(Map map) {
        this.f10627a = map;
    }

    @Override // com.adapty.p007ui.listeners.AdaptyUiTagResolver
    public String replacement(String str) {
        String show$lambda$0;
        show$lambda$0 = ExtKt.show$lambda$0(this.f10627a, str);
        return show$lambda$0;
    }

    @Override // com.adapty.p007ui.listeners.AdaptyUiTimerResolver
    public Date timerEndAtDate(String str) {
        Date show$lambda$1;
        show$lambda$1 = ExtKt.show$lambda$1(this.f10627a, str);
        return show$lambda$1;
    }
}
