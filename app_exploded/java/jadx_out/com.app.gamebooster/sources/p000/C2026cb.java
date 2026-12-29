package p000;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: cb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C2026cb implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f22616a;

    /* renamed from: b */
    public final /* synthetic */ V31 f22617b;

    public /* synthetic */ C2026cb(V31 v31, int i) {
        this.f22616a = i;
        this.f22617b = v31;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f22616a) {
            case 0:
                this.f22617b.setValue((YI0) obj);
                return Ti2.f14964a;
            case 1:
                this.f22617b.setValue((YI0) obj);
                return Ti2.f14964a;
            case 2:
                N62 n62 = (N62) obj;
                this.f22617b.setValue(n62.f9909c ? n62.f9908b : n62.f9907a);
                return Ti2.f14964a;
            case 3:
                List list = (List) obj;
                V31 v31 = this.f22617b;
                if (v31 != null) {
                    v31.setValue(list);
                }
                return Ti2.f14964a;
            case 4:
                YI0 yi0 = (YI0) obj;
                AbstractC10379bz0.m10865q(yi0, "it");
                this.f22617b.setValue(new C9024Gx0(yi0.mo8555o()));
                return Ti2.f14964a;
            case 5:
                this.f22617b.setValue((YI0) obj);
                return Ti2.f14964a;
            case 6:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((Function1) this.f22617b.getValue()).invoke(f)).floatValue());
            default:
                ((Function1) this.f22617b.getValue()).invoke((C13089sd1) obj);
                return Ti2.f14964a;
        }
    }
}
