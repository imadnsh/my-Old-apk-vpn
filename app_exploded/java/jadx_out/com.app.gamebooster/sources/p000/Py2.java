package p000;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Py2 extends AbstractAsyncTaskC12006lx2 {

    /* renamed from: c */
    public final HashSet f12084c;

    /* renamed from: d */
    public final JSONObject f12085d;

    /* renamed from: e */
    public final long f12086e;

    /* renamed from: f */
    public final /* synthetic */ int f12087f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Py2(C11250hJ1 c11250hJ1, HashSet hashSet, JSONObject jSONObject, long j, int i) {
        super(c11250hJ1);
        this.f12087f = i;
        this.f12084c = new HashSet(hashSet);
        this.f12085d = jSONObject;
        this.f12086e = j;
    }

    @Override // p000.AbstractAsyncTaskC12006lx2
    /* renamed from: a */
    public final void onPostExecute(String str) {
        Vx2 vx2;
        switch (this.f12087f) {
            case 0:
                Vx2 vx22 = Vx2.f16595c;
                if (vx22 != null) {
                    for (Ww2 ww2 : Collections.unmodifiableCollection(vx22.f16596a)) {
                        if (this.f12084c.contains(ww2.f17311h)) {
                            AbstractC0535I5 abstractC0535I5 = ww2.f17308e;
                            if (this.f12086e >= abstractC0535I5.f6183d && abstractC0535I5.f6182c != 3) {
                                abstractC0535I5.f6182c = 3;
                                C8364wN.f59691n.m35383j(abstractC0535I5.m3422h(), "setNativeViewHierarchy", str, (String) abstractC0535I5.f6181b);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (vx2 = Vx2.f16595c) != null) {
                    for (Ww2 ww22 : Collections.unmodifiableCollection(vx2.f16596a)) {
                        if (this.f12084c.contains(ww22.f17311h)) {
                            AbstractC0535I5 abstractC0535I52 = ww22.f17308e;
                            if (this.f12086e >= abstractC0535I52.f6183d) {
                                abstractC0535I52.f6182c = 2;
                                C8364wN.f59691n.m35383j(abstractC0535I52.m3422h(), "setNativeViewHierarchy", str, (String) abstractC0535I52.f6181b);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f12087f) {
            case 0:
                return this.f12085d.toString();
            default:
                C11250hJ1 c11250hJ1 = this.f51977b;
                JSONObject jSONObject = (JSONObject) c11250hJ1.f46215a;
                JSONObject jSONObject2 = this.f12085d;
                if (Wx2.m8091e(jSONObject2, jSONObject)) {
                    return null;
                }
                c11250hJ1.f46215a = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // p000.AbstractAsyncTaskC12006lx2, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f12087f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
