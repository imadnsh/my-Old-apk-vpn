package p000;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

/* renamed from: VA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1402VA implements ComponentFactory {

    /* renamed from: a */
    public final /* synthetic */ int f16107a;

    /* renamed from: b */
    public final /* synthetic */ Object f16108b;

    public /* synthetic */ C1402VA(Object obj, int i) {
        this.f16107a = i;
        this.f16108b = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        Object lambda$of$2;
        Object lambda$intoSet$4;
        Object lambda$intoSet$3;
        Object lambda$of$0;
        Object lambda$of$1;
        switch (this.f16107a) {
            case 0:
                lambda$of$2 = Component.lambda$of$2(this.f16108b, componentContainer);
                return lambda$of$2;
            case 1:
                lambda$intoSet$4 = Component.lambda$intoSet$4(this.f16108b, componentContainer);
                return lambda$intoSet$4;
            case 2:
                lambda$intoSet$3 = Component.lambda$intoSet$3(this.f16108b, componentContainer);
                return lambda$intoSet$3;
            case 3:
                lambda$of$0 = Component.lambda$of$0(this.f16108b, componentContainer);
                return lambda$of$0;
            default:
                lambda$of$1 = Component.lambda$of$1(this.f16108b, componentContainer);
                return lambda$of$1;
        }
    }
}
