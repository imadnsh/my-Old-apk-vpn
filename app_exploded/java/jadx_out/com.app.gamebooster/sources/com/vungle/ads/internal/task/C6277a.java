package com.vungle.ads.internal.task;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.C12994s00;

/* renamed from: com.vungle.ads.internal.task.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6277a {
    /* renamed from: a */
    public static C6281e m28370a(String str, List list, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            list = C12994s00.f56619a;
        }
        AbstractC10379bz0.m10865q(list, "staleAdDirs");
        C6281e m28382h = new C6281e("CleanupJob").m28382h();
        Bundle bundle = new Bundle();
        if (str != null) {
            bundle.putString("AD_ID_KEY", str);
        }
        if (str == null) {
            bundle.putStringArrayList("STALE_DIRS_KEY", new ArrayList<>(list));
        }
        return m28382h.m28374a(bundle).m28375a(str == null);
    }
}
