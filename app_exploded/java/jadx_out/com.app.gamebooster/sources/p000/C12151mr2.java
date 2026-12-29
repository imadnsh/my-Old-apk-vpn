package p000;

import android.os.Bundle;
import com.facebook.react.bridge.BaseJavaModule;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* renamed from: mr2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12151mr2 implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f52795a;

    /* renamed from: b */
    public final /* synthetic */ C12480or2 f52796b;

    public /* synthetic */ C12151mr2(C12480or2 c12480or2, int i) {
        this.f52795a = i;
        this.f52796b = c12480or2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f52795a) {
            case 0:
                Object obj3 = (InterfaceC11830kt1) obj2;
                AbstractC10379bz0.m10865q((Object[]) obj, "<unused var>");
                AbstractC10379bz0.m10865q(obj3, BaseJavaModule.METHOD_TYPE_PROMISE);
                C12480or2 c12480or2 = this.f52796b;
                String m33092d = C12480or2.m33092d(c12480or2, (String) obj3);
                C0612JI m33093e = c12480or2.m33093e();
                m33093e.f7011d.m6140j(new C0483HI());
                m33093e.m3781b(m33092d);
                C10987fk0.m29569i(new Pair("servicePackage", m33092d));
                break;
            default:
                Object obj4 = (InterfaceC11830kt1) obj2;
                AbstractC10379bz0.m10865q((Object[]) obj, "<unused var>");
                AbstractC10379bz0.m10865q(obj4, BaseJavaModule.METHOD_TYPE_PROMISE);
                C12480or2 c12480or22 = this.f52796b;
                String m33092d2 = C12480or2.m33092d(c12480or22, (String) obj4);
                C0612JI m33093e2 = c12480or22.m33093e();
                if (m33092d2.equals(m33093e2.f7010c)) {
                    m33093e2.m3780a();
                    C10987fk0.m29569i(new Pair("servicePackage", m33092d2));
                } else {
                    new Bundle();
                }
                break;
        }
        return Ti2.f14964a;
    }
}
