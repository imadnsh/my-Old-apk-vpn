package io.sentry.android.replay;

import io.sentry.InterfaceC7428z1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import p000.AbstractC13019s81;
import p000.C12928re0;
import p000.OM0;

/* renamed from: io.sentry.android.replay.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C7049c implements InterfaceC7428z1 {

    /* renamed from: c */
    public static final Object f48355c = AbstractC13019s81.m34079V(OM0.f10863c, C7047a.f48343j);

    /* renamed from: d */
    public static final HashSet f48356d;

    /* renamed from: a */
    public String f48357a;

    /* renamed from: b */
    public final Map f48358b = Collections.synchronizedMap(new C12928re0());

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("status_code");
        hashSet.add("method");
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add("http.response_content_length");
        hashSet.add("http.request_content_length");
        f48356d = hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01df  */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, kotlin.Lazy] */
    @Override // io.sentry.InterfaceC7428z1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.rrweb.AbstractC7341b mo30681a(io.sentry.C7176g r11) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.C7049c.mo30681a(io.sentry.g):io.sentry.rrweb.b");
    }
}
