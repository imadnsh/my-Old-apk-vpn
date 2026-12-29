package io.sentry;

import io.sentry.util.AbstractC7386b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: io.sentry.C1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6792C1 implements InterfaceC6831M0 {

    /* renamed from: a */
    public Integer f47358a;

    /* renamed from: b */
    public List f47359b;

    /* renamed from: c */
    public HashMap f47360c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6792C1.class == obj.getClass()) {
            C6792C1 c6792c1 = (C6792C1) obj;
            if (AbstractC7386b.m31268i(this.f47358a, c6792c1.f47358a) && AbstractC7386b.m31268i(this.f47359b, c6792c1.f47359b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f47358a, this.f47359b});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f47358a != null) {
            interfaceC7263p1.mo30639l("segment_id").mo30645s(this.f47358a);
        }
        HashMap hashMap = this.f47360c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f47360c.get(str));
            }
        }
        interfaceC7263p1.endObject();
        interfaceC7263p1.setLenient(true);
        if (this.f47358a != null) {
            interfaceC7263p1.mo30646t();
        }
        List list = this.f47359b;
        if (list != null) {
            interfaceC7263p1.mo30647u(iLogger, list);
        }
        interfaceC7263p1.setLenient(false);
    }
}
