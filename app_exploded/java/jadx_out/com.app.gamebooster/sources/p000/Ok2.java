package p000;

import com.ironsource.C4933c7;
import java.util.AbstractCollection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Ok2 implements InterfaceC12472op0, InterfaceC10676dp0 {

    /* renamed from: a */
    public final InterfaceC11491ip0 f11097a;

    /* renamed from: b */
    public final C9280Lq0 f11098b;

    /* renamed from: c */
    public final C12811qt1 f11099c;

    /* renamed from: d */
    public final InterfaceC10830em0 f11100d;

    /* renamed from: e */
    public final InterfaceC9974Ym0 f11101e;

    /* renamed from: f */
    public final F20 f11102f;

    public Ok2(InterfaceC11491ip0 interfaceC11491ip0, C9280Lq0 c9280Lq0, C12811qt1 c12811qt1, InterfaceC10830em0 interfaceC10830em0, InterfaceC9974Ym0 interfaceC9974Ym0) {
        AbstractC10379bz0.m10865q(interfaceC11491ip0, "_subscriptionManager");
        AbstractC10379bz0.m10865q(c9280Lq0, "_identityModelStore");
        AbstractC10379bz0.m10865q(c12811qt1, "_propertiesModelStore");
        AbstractC10379bz0.m10865q(interfaceC10830em0, "_customEventController");
        AbstractC10379bz0.m10865q(interfaceC9974Ym0, "_languageContext");
        this.f11097a = interfaceC11491ip0;
        this.f11098b = c9280Lq0;
        this.f11099c = c12811qt1;
        this.f11100d = interfaceC10830em0;
        this.f11101e = interfaceC9974Ym0;
        this.f11102f = new F20();
        c9280Lq0.m32484e(this);
    }

    /* renamed from: a */
    public final void m5361a(HashMap hashMap) {
        PS0.m5637d(EnumC10941fS0.DEBUG, "setTags(tags: " + hashMap + ')');
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (((CharSequence) ((Map.Entry) it.next()).getKey()).length() == 0) {
                PS0.m5637d(EnumC10941fS0.ERROR, "Cannot add tag with empty key");
                return;
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            ((C12648pt1) this.f11099c.m32482a()).getTags().put(entry.getKey(), entry.getValue());
        }
    }

    /* renamed from: b */
    public final InterfaceC9006Go0 m5362b() {
        return ((C13654w22) this.f11097a).f59488e.m33467a();
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: c */
    public final void mo2620c(T01 t01, String str) {
        AbstractC10379bz0.m10865q(t01, "args");
        AbstractC10379bz0.m10865q(str, "tag");
        if (t01.f14307c.equals("onesignal_id")) {
            String valueOf = String.valueOf(t01.f14309e);
            String externalId = m5363d().getExternalId();
            if (externalId == null) {
                externalId = "";
            }
            this.f11102f.m2065a(new Nk2(new Qk2(valueOf, externalId)));
        }
    }

    /* renamed from: d */
    public final C9226Kq0 m5363d() {
        return (C9226Kq0) this.f11098b.m32482a();
    }

    /* renamed from: e */
    public final void m5364e(AbstractCollection abstractCollection) {
        PS0.m5637d(EnumC10941fS0.DEBUG, "removeTags(keys: " + abstractCollection + ')');
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).length() == 0) {
                PS0.m5637d(EnumC10941fS0.ERROR, "Cannot remove tag with empty key");
                return;
            }
        }
        Iterator it2 = abstractCollection.iterator();
        while (it2.hasNext()) {
            ((C12648pt1) this.f11099c.m32482a()).getTags().remove((String) it2.next());
        }
    }

    @Override // p000.InterfaceC10676dp0
    /* renamed from: h */
    public final void mo2625h(Q01 q01, String str) {
        AbstractC10379bz0.m10865q((C9226Kq0) q01, C4933c7.f34604B);
        AbstractC10379bz0.m10865q(str, "tag");
    }
}
