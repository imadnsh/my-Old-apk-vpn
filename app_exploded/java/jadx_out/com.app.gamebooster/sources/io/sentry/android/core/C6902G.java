package io.sentry.android.core;

import android.view.View;
import io.sentry.android.replay.C7102v;
import io.sentry.android.replay.InterfaceC7065f;
import io.sentry.util.C7385a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.IK1;

/* renamed from: io.sentry.android.core.G */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6902G extends CopyOnWriteArrayList {

    /* renamed from: a */
    public final /* synthetic */ int f47699a;

    /* renamed from: b */
    public final /* synthetic */ Object f47700b;

    public /* synthetic */ C6902G(Object obj, int i) {
        this.f47699a = i;
        this.f47700b = obj;
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f47699a) {
            case 0:
                InterfaceC6900F interfaceC6900F = (InterfaceC6900F) obj;
                boolean add = super.add(interfaceC6900F);
                if (Boolean.FALSE.equals(((C6904H) this.f47700b).f47710b.f47718d)) {
                    interfaceC6900F.mo30707e();
                } else if (Boolean.TRUE.equals(((C6904H) this.f47700b).f47710b.f47718d)) {
                    interfaceC6900F.mo30708g();
                }
                return add;
            default:
                InterfaceC7065f interfaceC7065f = (InterfaceC7065f) obj;
                C7102v c7102v = (C7102v) this.f47700b;
                C7385a c7385a = c7102v.f48529b;
                c7385a.m31259c();
                try {
                    Iterator it = c7102v.f48531d.iterator();
                    while (it.hasNext()) {
                        View view = (View) it.next();
                        if (interfaceC7065f != null) {
                            interfaceC7065f.mo30899c(view, true);
                        }
                    }
                    IK1.m3472U(c7385a, null);
                    return super.add(interfaceC7065f);
                } finally {
                }
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f47699a) {
            case 1:
                if (obj == null ? true : obj instanceof InterfaceC7065f) {
                    return super.contains((InterfaceC7065f) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f47699a) {
            case 1:
                if (obj == null ? true : obj instanceof InterfaceC7065f) {
                    return super.indexOf((InterfaceC7065f) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f47699a) {
            case 1:
                if (obj == null ? true : obj instanceof InterfaceC7065f) {
                    return super.lastIndexOf((InterfaceC7065f) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
    public /* bridge */ boolean remove(Object obj) {
        switch (this.f47699a) {
            case 1:
                if (obj == null ? true : obj instanceof InterfaceC7065f) {
                    return super.remove((InterfaceC7065f) obj);
                }
                return false;
            default:
                return super.remove(obj);
        }
    }
}
