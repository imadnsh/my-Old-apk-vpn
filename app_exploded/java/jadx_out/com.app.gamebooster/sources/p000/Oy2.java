package p000;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Oy2 extends Bx2 {

    /* renamed from: c */
    public final HashSet f11292c;

    /* renamed from: d */
    public final JSONObject f11293d;

    /* renamed from: e */
    public final long f11294e;

    /* renamed from: f */
    public final /* synthetic */ int f11295f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Oy2(C11254hL1 c11254hL1, HashSet hashSet, JSONObject jSONObject, long j, int i) {
        super(c11254hL1);
        this.f11295f = i;
        this.f11292c = new HashSet(hashSet);
        this.f11293d = jSONObject;
        this.f11294e = j;
    }

    @Override // p000.Bx2
    /* renamed from: a */
    public final void onPostExecute(String str) {
        Px2 px2;
        switch (this.f11295f) {
            case 0:
                Px2 px22 = Px2.f12065c;
                if (px22 != null) {
                    for (Xw2 xw2 : Collections.unmodifiableCollection(px22.f12066a)) {
                        if (this.f11292c.contains(xw2.f18143h)) {
                            AbstractC0535I5 abstractC0535I5 = xw2.f18140e;
                            if (this.f11294e >= abstractC0535I5.f6183d && abstractC0535I5.f6182c != 3) {
                                abstractC0535I5.f6182c = 3;
                                C6505eZ.f44227k.m29151r(abstractC0535I5.m3422h(), "setNativeViewHierarchy", str, (String) abstractC0535I5.f6181b);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (px2 = Px2.f12065c) != null) {
                    for (Xw2 xw22 : Collections.unmodifiableCollection(px2.f12066a)) {
                        if (this.f11292c.contains(xw22.f18143h)) {
                            AbstractC0535I5 abstractC0535I52 = xw22.f18140e;
                            if (this.f11294e >= abstractC0535I52.f6183d) {
                                abstractC0535I52.f6182c = 2;
                                C6505eZ.f44227k.m29151r(abstractC0535I52.m3422h(), "setNativeViewHierarchy", str, (String) abstractC0535I52.f6181b);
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
        switch (this.f11295f) {
            case 0:
                return this.f11293d.toString();
            default:
                C11254hL1 c11254hL1 = this.f1445b;
                JSONObject jSONObject = (JSONObject) c11254hL1.f46234a;
                JSONObject jSONObject2 = this.f11293d;
                if (Ux2.m7545e(jSONObject2, jSONObject)) {
                    return null;
                }
                c11254hL1.f46234a = jSONObject2;
                return jSONObject2.toString();
        }
    }

    @Override // p000.Bx2, android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        switch (this.f11295f) {
            case 0:
                onPostExecute((String) obj);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }
}
