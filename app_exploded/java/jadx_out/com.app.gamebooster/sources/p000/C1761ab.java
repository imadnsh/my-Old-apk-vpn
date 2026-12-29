package p000;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;

/* renamed from: ab */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C1761ab implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f20150a;

    /* renamed from: b */
    public final /* synthetic */ V31 f20151b;

    public /* synthetic */ C1761ab(V31 v31, int i) {
        this.f20150a = i;
        this.f20151b = v31;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f20150a) {
            case 0:
                YI0 yi0 = (YI0) this.f20151b.getValue();
                if (yi0 != null) {
                    return yi0;
                }
                AbstractC13634vw0.m35247d("Required value was null.");
                throw new KotlinNothingValueException();
            case 1:
                YI0 yi02 = (YI0) this.f20151b.getValue();
                if (yi02 != null) {
                    return yi02;
                }
                AbstractC13634vw0.m35247d("Required value was null.");
                throw new KotlinNothingValueException();
            case 2:
                V31 v31 = this.f20151b;
                if (v31 != null) {
                    return (List) v31.getValue();
                }
                return null;
            case 3:
                Boolean bool = (Boolean) this.f20151b.getValue();
                bool.booleanValue();
                return bool;
            case 4:
                this.f20151b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return Ti2.f14964a;
            case 5:
                this.f20151b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return Ti2.f14964a;
            case 6:
                this.f20151b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
                return Ti2.f14964a;
            case 7:
                return new C12394oK0((Function1) this.f20151b.getValue());
            case 8:
                return (EL0) ((InterfaceC13254te0) this.f20151b.getValue()).invoke();
            case 9:
                return new C11581jM0((Function1) this.f20151b.getValue());
            case 10:
                this.f20151b.setValue(EnumC13006s40.f56687a);
                return Ti2.f14964a;
            case 11:
                this.f20151b.setValue(EnumC13006s40.f56689c);
                return Ti2.f14964a;
            case 12:
                YI0 yi03 = (YI0) this.f20151b.getValue();
                if (yi03 != null) {
                    return yi03;
                }
                AbstractC13634vw0.m35247d("Required value was null.");
                throw new KotlinNothingValueException();
            default:
                return (C10434cJ1) this.f20151b.getValue();
        }
    }
}
