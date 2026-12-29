package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.C2533b0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.ironsource.C3335Cc;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import java.util.ArrayList;
import java.util.Arrays;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.x5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2853x5 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final b f26301g;

    /* renamed from: h */
    private final String f26302h;

    /* renamed from: i */
    private String f26303i;

    /* renamed from: com.applovin.impl.x5$b */
    public interface b {
        /* renamed from: a */
        void mo11800a(C2533b0.b bVar, String str);

        /* renamed from: a */
        void mo11802a(String str, String str2);
    }

    public C2853x5(C2782l c2782l, String str, b bVar) {
        super("TaskFetchAppAdsContent", c2782l);
        this.f26302h = str;
        this.f26301g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList(Arrays.asList(Uri.parse(this.f26302h).getAuthority().split("\\.")));
        if (arrayList.size() > 0) {
            String str = (String) arrayList.get(0);
            if ("www".equals(str) || "m".equals(str)) {
                arrayList.remove(0);
            }
        }
        String join = TextUtils.join(".", arrayList);
        Uri build = new Uri.Builder().scheme("https").authority(join).appendPath("app-ads.txt").build();
        C2797a mo14918a = C2797a.m14888a(this.f25138a).mo14924c(C3335Cc.f28222a).mo14920b(build.toString()).mo14914a(new Uri.Builder().scheme(C5614g.f40092e).authority(join).appendPath("app-ads.txt").build().toString()).mo14913a((Object) "").mo14917a(false).mo14918a();
        this.f26303i = build.toString();
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34601s(new StringBuilder("Looking up app-ads.txt at "), this.f26303i, this.f25140c, this.f25139b);
        }
        this.f25138a.m14706s0().m12641a(new a(mo14918a, this.f25138a));
    }

    /* renamed from: com.applovin.impl.x5$a */
    public class a extends AbstractC2743r6 {
        public a(C2797a c2797a, C2782l c2782l) {
            super(c2797a, c2782l);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, String str2, int i) {
            if (TextUtils.isEmpty(str2)) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "No app-ads.txt found");
                }
                C2853x5.this.f26301g.mo11800a(C2533b0.b.APPADSTXT_NOT_FOUND, C2853x5.this.f26303i);
            } else {
                if (C2803p.m15039a()) {
                    this.f25140c.m15050a(this.f25139b, "Found app-ads.txt");
                }
                C2853x5.this.f26301g.mo11802a(str2, C2853x5.this.f26303i);
            }
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, String str3) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to fetch app-ads.txt due to: " + str2 + ", and received error code: " + i);
            }
            C2853x5.this.f26301g.mo11800a(C2533b0.b.APPADSTXT_NOT_FOUND, C2853x5.this.f26303i);
        }
    }
}
