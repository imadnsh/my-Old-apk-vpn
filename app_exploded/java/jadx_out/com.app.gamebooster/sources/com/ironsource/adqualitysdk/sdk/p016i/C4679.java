package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ぃ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4679 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4490 f33770;

    public C4679(C4490 c4490) {
        this.f33770 = c4490;
    }

    /* renamed from: ﾒ */
    public final void m20972(ArrayList arrayList) {
        JSONObject jSONObject;
        C4380 c4380;
        try {
            if (arrayList.isEmpty()) {
                C4490.m20843(this.f33770);
                return;
            }
            PriorityQueue priorityQueue = new PriorityQueue();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                priorityQueue.add(new C4487((C4868) it.next()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (C4487 c4487 = (C4487) priorityQueue.poll(); c4487 != null; c4487 = (C4487) priorityQueue.poll()) {
                C4490 c4490 = this.f33770;
                c4490.getClass();
                AbstractC4622 m20895 = AbstractC4622.m20895();
                synchronized (c4487) {
                    jSONObject = c4487.f32994.f34394;
                }
                String optString = jSONObject.optString(StringFog.decrypt("twBIHA==\n", "x2wvcsWGGxI=\n"));
                String str = c4490.f33003;
                C4623 c4623 = (C4623) m20895;
                if (optString != null) {
                    c4380 = (C4380) c4623.mo20911().get(optString);
                } else {
                    c4623.getClass();
                    c4380 = null;
                }
                if (c4380 != null && c4380.m20756(str)) {
                    C4799 c4799 = this.f33770.f33015;
                    C4868 c4868 = c4487.f32994;
                    c4799.getClass();
                    C4510.m20869().post(new C4803(c4799, c4868));
                }
                if (TextUtils.isEmpty(c4487.m20837())) {
                    c4487.m20842(this.f33770.f33014.f31589.m20493());
                }
                arrayList2.add(c4487);
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            C4490.m20845(this.f33770, arrayList2, new C4685(this));
        } catch (Exception unused) {
            C4490.m20843(this.f33770);
        }
    }
}
