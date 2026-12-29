package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.C2533b0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.network.C2797a;
import com.ironsource.C3335Cc;
import com.ironsource.C5126m4;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.z5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C2871z5 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final b f26418g;

    /* renamed from: com.applovin.impl.z5$b */
    public interface b {
        /* renamed from: a */
        void mo11799a(C2533b0.b bVar);

        /* renamed from: a */
        void mo11801a(String str);
    }

    public C2871z5(C2782l c2782l, b bVar) {
        super("TaskFetchDeveloperUri", c2782l);
        this.f26418g = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String valueOf = String.valueOf(this.f25138a.m14612B().m14794H().get(C5126m4.i.f35952Y));
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Looking up developer URI for package name: ".concat(valueOf));
        }
        this.f25138a.m14706s0().m12641a(new a(C2797a.m14888a(this.f25138a).mo14924c(C3335Cc.f28222a).mo14920b("https://play.google.com/store/apps/details?id=".concat(valueOf)).mo14913a((Object) "").mo14917a(false).mo14918a(), this.f25138a));
    }

    /* renamed from: com.applovin.impl.z5$a */
    public class a extends AbstractC2743r6 {
        public a(C2797a c2797a, C2782l c2782l) {
            super(c2797a, c2782l);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, String str2, int i) {
            if (TextUtils.isEmpty(str2)) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "No developer URI found - response from the Play Store is empty");
                }
                C2871z5.this.f26418g.mo11799a(C2533b0.b.APP_DETAILS_NOT_FOUND);
                return;
            }
            Matcher matcher = Pattern.compile("(?<=\"appstore:developer_url\" content=\").*?(?=\">)").matcher(str2);
            if (!matcher.find()) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "No developer URI found - unable to find the developer_url meta tag from the Play Store listing");
                }
                C2871z5.this.f26418g.mo11799a(C2533b0.b.INVALID_DEVELOPER_URI);
                return;
            }
            String group = matcher.group();
            if (!URLUtil.isValidUrl(group)) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Developer URI (" + group + ") is not valid");
                }
                C2871z5.this.f26418g.mo11799a(C2533b0.b.INVALID_DEVELOPER_URI);
                return;
            }
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Found developer URI: ", group, this.f25140c, this.f25139b);
            }
            C2871z5.this.f26418g.mo11801a(group);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, String str3) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to fetch app details due to: " + str2 + ", and received error code: " + i);
            }
            C2871z5.this.f26418g.mo11799a(C2533b0.b.APP_DETAILS_NOT_FOUND);
        }
    }
}
