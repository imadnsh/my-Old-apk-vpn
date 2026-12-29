package io.sentry;

import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/* renamed from: io.sentry.W2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6872W2 extends AbstractC6879Y1 implements InterfaceC6831M0 {

    /* renamed from: A */
    public HashMap f47567A;

    /* renamed from: p */
    public File f47568p;

    /* renamed from: t */
    public int f47572t;

    /* renamed from: v */
    public Date f47574v;

    /* renamed from: s */
    public C7307w f47571s = new C7307w();

    /* renamed from: q */
    public String f47569q = "replay_event";

    /* renamed from: r */
    public EnumC6868V2 f47570r = EnumC6868V2.SESSION;

    /* renamed from: x */
    public List f47576x = new ArrayList();

    /* renamed from: y */
    public List f47577y = new ArrayList();

    /* renamed from: z */
    public List f47578z = new ArrayList();

    /* renamed from: w */
    public List f47575w = new ArrayList();

    /* renamed from: u */
    public Date f47573u = new Date();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6872W2.class == obj.getClass()) {
            C6872W2 c6872w2 = (C6872W2) obj;
            if (this.f47572t == c6872w2.f47572t && AbstractC7386b.m31268i(this.f47569q, c6872w2.f47569q) && this.f47570r == c6872w2.f47570r && AbstractC7386b.m31268i(this.f47571s, c6872w2.f47571s) && AbstractC7386b.m31268i(this.f47575w, c6872w2.f47575w) && AbstractC7386b.m31268i(this.f47576x, c6872w2.f47576x) && AbstractC7386b.m31268i(this.f47577y, c6872w2.f47577y) && AbstractC7386b.m31268i(this.f47578z, c6872w2.f47578z)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f47569q, this.f47570r, this.f47571s, Integer.valueOf(this.f47572t), this.f47575w, this.f47576x, this.f47577y, this.f47578z});
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("type").mo30640n(this.f47569q);
        interfaceC7263p1.mo30639l("replay_type").mo30647u(iLogger, this.f47570r);
        interfaceC7263p1.mo30639l("segment_id").mo30631b(this.f47572t);
        interfaceC7263p1.mo30639l("timestamp").mo30647u(iLogger, this.f47573u);
        if (this.f47571s != null) {
            interfaceC7263p1.mo30639l("replay_id").mo30647u(iLogger, this.f47571s);
        }
        if (this.f47574v != null) {
            interfaceC7263p1.mo30639l("replay_start_timestamp").mo30647u(iLogger, this.f47574v);
        }
        if (this.f47575w != null) {
            interfaceC7263p1.mo30639l("urls").mo30647u(iLogger, this.f47575w);
        }
        if (this.f47576x != null) {
            interfaceC7263p1.mo30639l("error_ids").mo30647u(iLogger, this.f47576x);
        }
        if (this.f47577y != null) {
            interfaceC7263p1.mo30639l("trace_ids").mo30647u(iLogger, this.f47577y);
        }
        if (this.f47578z != null) {
            interfaceC7263p1.mo30639l("segment_names").mo30647u(iLogger, this.f47578z);
        }
        AbstractC7152a.m31027O(this, interfaceC7263p1, iLogger);
        HashMap hashMap = this.f47567A;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f47567A.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
