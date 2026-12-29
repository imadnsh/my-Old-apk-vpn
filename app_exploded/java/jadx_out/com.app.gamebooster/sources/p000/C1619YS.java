package p000;

import android.content.pm.FeatureInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: YS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1619YS implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f18574a;

    /* renamed from: b */
    public final /* synthetic */ C1954bT f18575b;

    public /* synthetic */ C1619YS(C1954bT c1954bT, int i) {
        this.f18574a = i;
        this.f18575b = c1954bT;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f18574a) {
            case 0:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                return Integer.valueOf(Z81.m8817s(this.f18575b.m10659d()).f17681a);
            case 1:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                return Boolean.valueOf(this.f18575b.m10659d().getApplicationContext().getPackageManager().canRequestPackageInstalls());
            case 2:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                FeatureInfo[] systemAvailableFeatures = this.f18575b.m10659d().getApplicationContext().getPackageManager().getSystemAvailableFeatures();
                AbstractC10379bz0.m10864p(systemAvailableFeatures, "getSystemAvailableFeatures(...)");
                List m32302u0 = AbstractC7626li.m32302u0(systemAvailableFeatures);
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m32302u0, 10));
                Iterator it = m32302u0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FeatureInfo) it.next()).name);
                }
                return arrayList;
            default:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                return Boolean.valueOf(this.f18575b.m10659d().getApplicationContext().getPackageManager().hasSystemFeature((String) objArr[0]));
        }
    }
}
