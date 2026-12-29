package io.sentry.protocol;

import io.sentry.C6864U2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.sentry.protocol.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7287f implements InterfaceC6831M0 {

    /* renamed from: a */
    public C7304t f49022a;

    /* renamed from: b */
    public List f49023b;

    /* renamed from: c */
    public HashMap f49024c;

    /* renamed from: a */
    public static C7287f m31218a(C7287f c7287f, C6864U2 c6864u2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (c6864u2.getProguardUuid() != null) {
            DebugImage debugImage = new DebugImage();
            debugImage.setType(DebugImage.PROGUARD);
            debugImage.setUuid(c6864u2.getProguardUuid());
            arrayList.add(debugImage);
        }
        for (String str : c6864u2.getBundleIds()) {
            DebugImage debugImage2 = new DebugImage();
            debugImage2.setType(DebugImage.JVM);
            debugImage2.setDebugId(str);
            arrayList.add(debugImage2);
        }
        if (c7287f == null && arrayList.isEmpty()) {
            return null;
        }
        if (c7287f == null) {
            c7287f = new C7287f();
        }
        if (!arrayList.isEmpty()) {
            if (c7287f.f49023b == null) {
                c7287f.m31219b(new ArrayList());
            }
            List list = c7287f.f49023b;
            if (list != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    DebugImage debugImage3 = (DebugImage) it.next();
                    Iterator it2 = list.iterator();
                    while (true) {
                        z = true;
                        if (!it2.hasNext()) {
                            break;
                        }
                        DebugImage debugImage4 = (DebugImage) it2.next();
                        if (DebugImage.PROGUARD.equals(debugImage3.getType())) {
                            z = DebugImage.PROGUARD.equals(debugImage4.getType());
                        } else if (!DebugImage.JVM.equals(debugImage3.getType()) || !DebugImage.JVM.equals(debugImage4.getType()) || debugImage3.getDebugId() == null || !debugImage3.getDebugId().equals(debugImage4.getDebugId())) {
                            z = false;
                        }
                        if (z) {
                            z = false;
                            break;
                        }
                    }
                    if (z) {
                        list.add(debugImage3);
                    }
                }
            }
        }
        return c7287f;
    }

    /* renamed from: b */
    public final void m31219b(List list) {
        this.f49023b = list != null ? new ArrayList(list) : null;
    }

    @Override // io.sentry.InterfaceC6831M0
    public final void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) {
        interfaceC7263p1.beginObject();
        if (this.f49022a != null) {
            interfaceC7263p1.mo30639l("sdk_info").mo30647u(iLogger, this.f49022a);
        }
        if (this.f49023b != null) {
            interfaceC7263p1.mo30639l("images").mo30647u(iLogger, this.f49023b);
        }
        HashMap hashMap = this.f49024c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.f49024c.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }
}
