package p000;

import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import java.io.Serializable;

/* renamed from: hv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C11346hv0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f46695a = 1;

    /* renamed from: b */
    public final /* synthetic */ Object f46696b;

    /* renamed from: c */
    public final /* synthetic */ Serializable f46697c;

    /* renamed from: d */
    public final /* synthetic */ Object f46698d;

    /* renamed from: e */
    public final /* synthetic */ Object f46699e;

    public /* synthetic */ C11346hv0(Listeners listeners, String str, ShowStatus showStatus, LegacyShowUseCase legacyShowUseCase) {
        this.f46696b = listeners;
        this.f46697c = str;
        this.f46698d = showStatus;
        this.f46699e = legacyShowUseCase;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Ti2 showCompleted$lambda$12;
        switch (this.f46695a) {
            case 0:
                Number number = (Number) this.f46696b;
                C10694dv0 c10694dv0 = (C10694dv0) this.f46698d;
                Number number2 = (Number) this.f46697c;
                C10531cv0 c10531cv0 = (C10531cv0) this.f46699e;
                if (!number.equals(c10694dv0.f43705a) || !number2.equals(c10694dv0.f43706b)) {
                    c10694dv0.f43705a = number;
                    c10694dv0.f43706b = number2;
                    c10694dv0.f43709e = new C11544j62(c10531cv0, c10694dv0.f43707c, number, number2, null);
                    c10694dv0.f43713i.f45919b.setValue(Boolean.TRUE);
                    c10694dv0.f43710f = false;
                    c10694dv0.f43711g = true;
                }
                return Ti2.f14964a;
            default:
                showCompleted$lambda$12 = LegacyShowUseCase.showCompleted$lambda$12((Listeners) this.f46696b, (String) this.f46697c, (ShowStatus) this.f46698d, (LegacyShowUseCase) this.f46699e);
                return showCompleted$lambda$12;
        }
    }

    public /* synthetic */ C11346hv0(Number number, C10694dv0 c10694dv0, Number number2, C10531cv0 c10531cv0) {
        this.f46696b = number;
        this.f46698d = c10694dv0;
        this.f46697c = number2;
        this.f46699e = c10531cv0;
    }
}
