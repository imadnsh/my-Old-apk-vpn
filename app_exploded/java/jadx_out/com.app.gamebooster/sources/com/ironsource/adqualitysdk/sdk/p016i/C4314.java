package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ꭻ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4314 {

    /* renamed from: ﻏ */
    public static final Map f32485;

    /* renamed from: ﻐ */
    public final ExecutorService f32486;

    /* renamed from: ﻛ */
    public final List f32487;

    /* renamed from: ｋ */
    public final C4363 f32488;

    /* renamed from: ﾇ */
    public final C4480 f32489;

    /* renamed from: ﾒ */
    public final Context f32490;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(StringFog.decrypt("NRk9GnR/FeIyEi4IaX0MzTUI\n", "W3xJbRsNfqQ=\n"), 1);
        hashMap.put(StringFog.decrypt("l+1Xd8bcX76X7VVN19JfvZfx\n", "8oMhHrSzMdM=\n"), 2);
        hashMap.put(StringFog.decrypt("dYH9l59wf2BclfubjX95bH6J+4o=\n", "HeCP8+gRDQU=\n"), 1);
        hashMap.put(StringFog.decrypt("z1E8rbgnrTDMWAepoD2tMA==\n", "rTRUzM5OwkI=\n"), 2);
        f32485 = Collections.unmodifiableMap(hashMap);
    }

    public C4314(Context context, List list) {
        C4480 c4480 = new C4480();
        C4363 c4363 = new C4363();
        this.f32490 = context;
        this.f32489 = c4480;
        this.f32488 = c4363;
        this.f32487 = Collections.unmodifiableList(new ArrayList(list));
        this.f32486 = Executors.newSingleThreadExecutor();
    }
}
