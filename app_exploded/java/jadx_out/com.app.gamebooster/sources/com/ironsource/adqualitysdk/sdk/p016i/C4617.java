package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ỵ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4617 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f33551;

    /* renamed from: ﾇ */
    public final /* synthetic */ ArrayList f33552;

    public C4617(ArrayList arrayList, JSONObject jSONObject) {
        this.f33552 = arrayList;
        this.f33551 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        Iterator it = this.f33552.iterator();
        while (it.hasNext()) {
            C4148 c4148 = (C4148) it.next();
            JSONObject jSONObject = this.f33551;
            Context context = c4148.f31939.f31591.f34408;
            String str = AbstractC4760.f34127;
            int i = AbstractC4751.f34095;
            Intent putExtra = new Intent(str).putExtra(AbstractC4760.f34119, jSONObject.toString());
            C4796 m21023 = C4796.m21023(context);
            if (m21023.f34254) {
                synchronized (m21023.f34252) {
                    try {
                        putExtra.getAction();
                        String resolveTypeIfNeeded = putExtra.resolveTypeIfNeeded(m21023.f34253.getContentResolver());
                        putExtra.getData();
                        String scheme = putExtra.getScheme();
                        putExtra.getCategories();
                        boolean z = (putExtra.getFlags() & 8) != 0;
                        if (z) {
                            Log.v(C4796.f34249, StringFog.decrypt("+bewGdVrd3zM8rcPyXg+\n", "q9LDdrkdHhI=\n") + resolveTypeIfNeeded + StringFog.decrypt("HZsbnTbwo6E=\n", "Peh49VOdxoE=\n") + scheme + StringFog.decrypt("HY95WitReXBTlD8=\n", "PeAfekI/DRU=\n") + putExtra);
                        }
                        ArrayList arrayList = (ArrayList) m21023.f34251.get(putExtra.getAction());
                        if (arrayList != null) {
                            if (z) {
                                Log.v(C4796.f34249, StringFog.decrypt("dEYBhEOof4RcVgHXDA==\n", "NSV17SzGX+g=\n") + arrayList);
                            }
                            if (arrayList.size() > 0) {
                                if (arrayList.get(0) != null) {
                                    throw new ClassCastException();
                                }
                                if (!z) {
                                    throw null;
                                }
                                StringFog.decrypt("RH+FDnxzpYgpf5YMfXS4myl4mAFgf7nP\n", "CR7xbRQay+8=\n");
                                throw null;
                            }
                        }
                    } finally {
                    }
                }
            }
        }
    }
}
