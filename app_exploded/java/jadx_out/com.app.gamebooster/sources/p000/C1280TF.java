package p000;

import android.app.Activity;
import android.net.Uri;
import com.facebook.react.ReactActivity;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.exception.Exceptions$AppContextLost;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: TF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1280TF implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f14598a;

    /* renamed from: b */
    public final /* synthetic */ C1476WF f14599b;

    public /* synthetic */ C1280TF(C1476WF c1476wf, int i) {
        this.f14598a = i;
        this.f14599b = c1476wf;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C11359hz1 reactDelegate;
        switch (this.f14598a) {
            case 0:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                Activity m30096c = this.f14599b.m32571b().m30096c();
                ReactActivity reactActivity = m30096c instanceof ReactActivity ? (ReactActivity) m30096c : null;
                if (reactActivity != null && (reactDelegate = reactActivity.f26747c.getReactDelegate()) != null) {
                    reactDelegate.m30157e();
                }
                return Ti2.f14964a;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr2, "<destruct>");
                Object obj2 = objArr2[0];
                String str = (String) objArr2[1];
                String str2 = (String) obj2;
                C12722qK1 c12722qK1 = this.f14599b.f52875a;
                if (c12722qK1 == null) {
                    throw new IllegalArgumentException("The module wasn't created! You can't access the runtime context.");
                }
                C13650w11 m1434b = c12722qK1.f55444c.m1434b(str2);
                if (m1434b == null) {
                    return null;
                }
                Map map = m1434b.f59470b.f55266c;
                if (str == null) {
                    str = "DEFAULT_MODULE_VIEW";
                }
                Tn2 tn2 = (Tn2) map.get(str);
                if (tn2 == null) {
                    return null;
                }
                Set keySet = tn2.f14991d.keySet();
                int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(keySet, 10));
                if (m29786e0 < 16) {
                    m29786e0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
                for (Object obj3 : keySet) {
                    linkedHashMap.put(obj3, Boolean.TRUE);
                }
                return AbstractC10949fW0.m29437j0(new Pair("validAttributes", linkedHashMap), new Pair("directEventTypes", null));
            case 2:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                ReactApplicationContext m30095b = this.f14599b.m32571b().m30095b();
                if (m30095b == null) {
                    throw new Exceptions$AppContextLost();
                }
                return Uri.fromFile(m30095b.getCacheDir()) + "/";
            default:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                ReactApplicationContext m30095b2 = this.f14599b.m32571b().m30095b();
                if (m30095b2 == null) {
                    throw new Exceptions$AppContextLost();
                }
                return Uri.fromFile(m30095b2.getFilesDir()) + "/";
        }
    }
}
