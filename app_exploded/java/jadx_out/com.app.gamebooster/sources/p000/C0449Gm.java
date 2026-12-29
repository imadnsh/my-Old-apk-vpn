package p000;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: Gm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0449Gm implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public Map.Entry f5229a;

    /* renamed from: b */
    public final /* synthetic */ Iterator f5230b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC0515Hm f5231c;

    /* renamed from: d */
    public final /* synthetic */ ReactApplicationContext f5232d;

    public C0449Gm(Iterator it, AbstractC0515Hm abstractC0515Hm, ReactApplicationContext reactApplicationContext) {
        this.f5230b = it;
        this.f5231c = abstractC0515Hm;
        this.f5232d = reactApplicationContext;
    }

    /* renamed from: a */
    public final void m2787a() {
        Map.Entry entry;
        ReactModuleInfo reactModuleInfo;
        do {
            Iterator it = this.f5230b;
            if (!it.hasNext()) {
                this.f5229a = null;
                return;
            }
            entry = (Map.Entry) it.next();
            reactModuleInfo = (ReactModuleInfo) entry.getValue();
            if (!((JA1) AbstractC1676ZI.f19141f).useTurboModules()) {
                break;
            }
        } while (reactModuleInfo.f26784f);
        this.f5229a = entry;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5229a == null) {
            m2787a();
        }
        return this.f5229a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5229a == null) {
            m2787a();
        }
        Map.Entry entry = this.f5229a;
        if (entry == null) {
            throw new NoSuchElementException("ModuleHolder not found");
        }
        m2787a();
        ReactModuleInfo reactModuleInfo = (ReactModuleInfo) entry.getValue();
        String str = (String) entry.getKey();
        C0495HS c0495hs = new C0495HS();
        AbstractC10379bz0.m10865q(str, "name");
        c0495hs.f5795c = this.f5231c;
        c0495hs.f5793a = str;
        c0495hs.f5794b = this.f5232d;
        return new ModuleHolder(reactModuleInfo, c0495hs);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
