package io.sentry.featureflags;

import io.sentry.protocol.C7290i;
import io.sentry.protocol.C7291j;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: io.sentry.featureflags.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C7173b implements InterfaceC7174c {

    /* renamed from: a */
    public volatile List f48719a;

    /* renamed from: b */
    public final C7385a f48720b = new C7385a();

    /* renamed from: c */
    public final int f48721c;

    public C7173b(int i, List list) {
        this.f48721c = i;
        this.f48719a = list;
    }

    @Override // io.sentry.featureflags.InterfaceC7174c
    public final void clear() {
        C7385a c7385a = this.f48720b;
        c7385a.m31259c();
        try {
            this.f48719a = Collections.EMPTY_LIST;
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.featureflags.InterfaceC7174c
    public final C7291j getFeatureFlags() {
        List<C7172a> list = this.f48719a;
        ArrayList arrayList = new ArrayList(list.size());
        for (C7172a c7172a : list) {
            arrayList.add(new C7290i(c7172a.f48716a, c7172a.f48717b));
        }
        return new C7291j(arrayList);
    }

    @Override // io.sentry.featureflags.InterfaceC7174c
    /* renamed from: p */
    public final void mo31118p(String str, Boolean bool) {
        if (str != null) {
            C7385a c7385a = this.f48720b;
            c7385a.m31259c();
            try {
                List<C7172a> list = this.f48719a;
                ArrayList arrayList = new ArrayList(list.size() + 1);
                for (C7172a c7172a : list) {
                    if (!c7172a.f48716a.equals(str)) {
                        arrayList.add(c7172a);
                    }
                }
                arrayList.add(new C7172a(str, bool.booleanValue(), System.nanoTime()));
                if (arrayList.size() > this.f48721c) {
                    arrayList.remove(0);
                }
                this.f48719a = Collections.unmodifiableList(arrayList);
                c7385a.close();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // io.sentry.featureflags.InterfaceC7174c
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final InterfaceC7174c m36875clone() {
        return new C7173b(this.f48721c, this.f48719a);
    }
}
