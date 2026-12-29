package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;

/* renamed from: io.sentry.rrweb.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7346g extends AbstractC7344e implements InterfaceC6831M0 {

    /* renamed from: d */
    public EnumC7345f f49277d;

    /* renamed from: e */
    public int f49278e;

    /* renamed from: f */
    public float f49279f;

    /* renamed from: g */
    public float f49280g;

    /* renamed from: h */
    public int f49281h;

    /* renamed from: i */
    public int f49282i;

    /* renamed from: j */
    public HashMap f49283j;

    /* renamed from: k */
    public HashMap f49284k;

    public C7346g() {
        super(EnumC7343d.MouseInteraction);
        this.f49281h = 2;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f49274a);
        interfaceC7263p1.mo30639l("timestamp").mo30631b(this.f49275b);
        interfaceC7263p1.mo30639l("data");
        interfaceC7263p1.beginObject();
        interfaceC7263p1.mo30639l("source").mo30647u(iLogger, this.f49276c);
        interfaceC7263p1.mo30639l("type").mo30647u(iLogger, this.f49277d);
        interfaceC7263p1.mo30639l("id").mo30631b(this.f49278e);
        interfaceC7263p1.mo30639l("x").mo30632c(this.f49279f);
        interfaceC7263p1.mo30639l("y").mo30632c(this.f49280g);
        interfaceC7263p1.mo30639l("pointerType").mo30631b(this.f49281h);
        interfaceC7263p1.mo30639l("pointerId").mo30631b(this.f49282i);
        HashMap hashMap = this.f49284k;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f49284k.get(str);
                interfaceC7263p1.mo30639l(str);
                interfaceC7263p1.mo30647u(iLogger, obj);
            }
        }
        interfaceC7263p1.endObject();
        HashMap hashMap2 = this.f49283j;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                Object obj2 = this.f49283j.get(str2);
                interfaceC7263p1.mo30639l(str2);
                interfaceC7263p1.mo30647u(iLogger, obj2);
            }
        }
        interfaceC7263p1.endObject();
    }
}
