package com.vungle.ads.internal.util;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.List;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.util.z */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6367z extends ObjectInputStream {

    /* renamed from: a */
    public final List f42793a;

    public C6367z(InputStream inputStream, List list) {
        super(inputStream);
        this.f42793a = list;
    }

    @Override // java.io.ObjectInputStream
    public final Class resolveClass(ObjectStreamClass objectStreamClass) {
        AbstractC10379bz0.m10865q(objectStreamClass, "desc");
        Class<?> resolveClass = super.resolveClass(objectStreamClass);
        if (this.f42793a == null || Number.class.isAssignableFrom(resolveClass) || String.class.equals(resolveClass) || Boolean.class.equals(resolveClass) || resolveClass.isArray() || this.f42793a.contains(resolveClass)) {
            AbstractC10379bz0.m10864p(resolveClass, "c");
            return resolveClass;
        }
        StringBuilder m17298a = AbstractC3251l.m17298a("Deserialization is not allowed for ");
        m17298a.append(objectStreamClass.getName());
        throw new IOException(m17298a.toString());
    }
}
