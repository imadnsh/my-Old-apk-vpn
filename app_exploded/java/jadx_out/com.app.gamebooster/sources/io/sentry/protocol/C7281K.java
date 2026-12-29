package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.HashMap;
import java.util.List;

/* renamed from: io.sentry.protocol.K */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7281K implements InterfaceC6831M0 {

    /* renamed from: a */
    public String f48979a;

    /* renamed from: b */
    public String f48980b;

    /* renamed from: c */
    public String f48981c;

    /* renamed from: d */
    public String f48982d;

    /* renamed from: e */
    public Double f48983e;

    /* renamed from: f */
    public Double f48984f;

    /* renamed from: g */
    public Double f48985g;

    /* renamed from: h */
    public Double f48986h;

    /* renamed from: i */
    public String f48987i;

    /* renamed from: j */
    public Double f48988j;

    /* renamed from: k */
    public List f48989k;

    /* renamed from: l */
    public HashMap f48990l;

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f48979a != null) {
            interfaceC7263p1.mo30639l("rendering_system").mo30640n(this.f48979a);
        }
        if (this.f48980b != null) {
            interfaceC7263p1.mo30639l("type").mo30640n(this.f48980b);
        }
        if (this.f48981c != null) {
            interfaceC7263p1.mo30639l("identifier").mo30640n(this.f48981c);
        }
        if (this.f48982d != null) {
            interfaceC7263p1.mo30639l("tag").mo30640n(this.f48982d);
        }
        if (this.f48983e != null) {
            interfaceC7263p1.mo30639l("width").mo30645s(this.f48983e);
        }
        if (this.f48984f != null) {
            interfaceC7263p1.mo30639l("height").mo30645s(this.f48984f);
        }
        if (this.f48985g != null) {
            interfaceC7263p1.mo30639l("x").mo30645s(this.f48985g);
        }
        if (this.f48986h != null) {
            interfaceC7263p1.mo30639l("y").mo30645s(this.f48986h);
        }
        if (this.f48987i != null) {
            interfaceC7263p1.mo30639l("visibility").mo30640n(this.f48987i);
        }
        if (this.f48988j != null) {
            interfaceC7263p1.mo30639l("alpha").mo30645s(this.f48988j);
        }
        List list = this.f48989k;
        if (list != null && !list.isEmpty()) {
            interfaceC7263p1.mo30639l("children").mo30647u(iLogger, this.f48989k);
        }
        HashMap hashMap = this.f48990l;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f48990l.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
