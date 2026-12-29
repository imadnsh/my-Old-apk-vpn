package io.sentry;

import com.google.android.gms.common.Scopes;
import io.sentry.protocol.C7307w;
import java.util.HashMap;
import p000.AbstractC0804Lz;

/* renamed from: io.sentry.s3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7357s3 implements InterfaceC6831M0 {

    /* renamed from: a */
    public final C7307w f49330a;

    /* renamed from: b */
    public final String f49331b;

    /* renamed from: c */
    public final String f49332c;

    /* renamed from: d */
    public final String f49333d;

    /* renamed from: e */
    public HashMap f49334e;

    public C7357s3(C7307w c7307w, String str, String str2, String str3) {
        this.f49330a = c7307w;
        this.f49331b = str;
        this.f49332c = str2;
        this.f49333d = str3;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("event_id");
        this.f49330a.serialize(interfaceC7263p1, iLogger);
        String str = this.f49331b;
        if (str != null) {
            interfaceC7263p1.mo30639l("name").mo30640n(str);
        }
        String str2 = this.f49332c;
        if (str2 != null) {
            interfaceC7263p1.mo30639l(Scopes.EMAIL).mo30640n(str2);
        }
        String str3 = this.f49333d;
        if (str3 != null) {
            interfaceC7263p1.mo30639l("comments").mo30640n(str3);
        }
        HashMap hashMap = this.f49334e;
        if (hashMap != null) {
            for (String str4 : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str4).mo30647u(iLogger, this.f49334e.get(str4));
            }
        }
        interfaceC7263p1.endObject();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserFeedback{eventId=");
        sb.append(this.f49330a);
        sb.append(", name='");
        sb.append(this.f49331b);
        sb.append("', email='");
        sb.append(this.f49332c);
        sb.append("', comments='");
        return AbstractC0804Lz.m4595l(this.f49333d, "'}", sb);
    }
}
