package io.sentry.internal.modules;

import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.util.AbstractC7386b;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: io.sentry.internal.modules.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7218c extends AbstractC7219d {

    /* renamed from: e */
    public final Pattern f48813e;

    /* renamed from: f */
    public final Pattern f48814f;

    /* renamed from: g */
    public final ClassLoader f48815g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7218c(ILogger iLogger) {
        super(iLogger);
        ClassLoader classLoader = C7218c.class.getClassLoader();
        this.f48813e = Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");
        this.f48814f = Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");
        this.f48815g = AbstractC7386b.m31263d(classLoader);
    }

    @Override // io.sentry.internal.modules.AbstractC7219d
    /* renamed from: b */
    public final Map mo31145b() {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f48815g.getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                Matcher matcher = this.f48813e.matcher(resources.nextElement().toString());
                C7217b c7217b = null;
                String group = (matcher.matches() && matcher.groupCount() == 1) ? matcher.group(1) : null;
                if (group != null) {
                    Matcher matcher2 = this.f48814f.matcher(group);
                    if (matcher2.matches() && matcher2.groupCount() == 2) {
                        c7217b = new C7217b(matcher2.group(1), matcher2.group(2));
                    }
                }
                if (c7217b != null) {
                    arrayList.add(c7217b);
                }
            }
        } catch (Throwable th) {
            this.f48817a.mo30504f(EnumC7361t2.ERROR, "Unable to detect modules via manifest files.", th);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C7217b c7217b2 = (C7217b) it.next();
            hashMap.put(c7217b2.f48811a, c7217b2.f48812b);
        }
        return hashMap;
    }
}
