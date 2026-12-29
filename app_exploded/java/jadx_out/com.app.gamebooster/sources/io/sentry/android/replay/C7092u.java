package io.sentry.android.replay;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p000.AbstractC10379bz0;

/* renamed from: io.sentry.android.replay.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7092u extends ArrayList {

    /* renamed from: a */
    public final /* synthetic */ C7102v f48510a;

    public C7092u(C7102v c7102v) {
        this.f48510a = c7102v;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        View view = (View) obj;
        AbstractC10379bz0.m10865q(view, "element");
        Iterator it = this.f48510a.f48530c.iterator();
        while (it.hasNext()) {
            ((InterfaceC7065f) it.next()).mo30899c(view, true);
        }
        return super.add(view);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC10379bz0.m10865q(collection, "elements");
        Iterator it = this.f48510a.f48530c.iterator();
        while (it.hasNext()) {
            InterfaceC7065f interfaceC7065f = (InterfaceC7065f) it.next();
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                interfaceC7065f.mo30899c((View) it2.next(), true);
            }
        }
        return super.addAll(collection);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof View) {
            return super.contains((View) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof View) {
            return super.indexOf((View) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof View) {
            return super.lastIndexOf((View) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof View) {
            return super.remove((View) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        Object remove = super.remove(i);
        AbstractC10379bz0.m10864p(remove, "removeAt(...)");
        View view = (View) remove;
        Iterator it = this.f48510a.f48530c.iterator();
        while (it.hasNext()) {
            ((InterfaceC7065f) it.next()).mo30899c(view, false);
        }
        return view;
    }
}
