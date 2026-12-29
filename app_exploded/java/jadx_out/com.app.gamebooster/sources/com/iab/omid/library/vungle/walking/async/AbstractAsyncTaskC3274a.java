package com.iab.omid.library.vungle.walking.async;

import com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC3275b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.walking.async.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractAsyncTaskC3274a extends AbstractAsyncTaskC3275b {

    /* renamed from: c */
    public final HashSet<String> f27921c;

    /* renamed from: d */
    public final JSONObject f27922d;

    /* renamed from: e */
    public final long f27923e;

    public AbstractAsyncTaskC3274a(AbstractAsyncTaskC3275b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j) {
        super(bVar);
        this.f27921c = new HashSet<>(hashSet);
        this.f27922d = jSONObject;
        this.f27923e = j;
    }
}
