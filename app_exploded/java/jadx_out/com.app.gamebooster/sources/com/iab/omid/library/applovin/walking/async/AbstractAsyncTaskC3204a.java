package com.iab.omid.library.applovin.walking.async;

import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC3205b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.walking.async.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractAsyncTaskC3204a extends AbstractAsyncTaskC3205b {

    /* renamed from: c */
    protected final HashSet<String> f27749c;

    /* renamed from: d */
    protected final JSONObject f27750d;

    /* renamed from: e */
    protected final long f27751e;

    public AbstractAsyncTaskC3204a(AbstractAsyncTaskC3205b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(bVar);
        this.f27749c = new HashSet<>(hashSet);
        this.f27750d = jSONObject;
        this.f27751e = j;
    }
}
