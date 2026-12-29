package com.ironsource;

import com.ironsource.InterfaceC3556P;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;

/* renamed from: com.ironsource.S */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3609S implements InterfaceC3556P, InterfaceC3556P.a {

    /* renamed from: a */
    private final ReadWriteLock f29757a;

    /* renamed from: b */
    private final Map<String, C3538O> f29758b;

    /* JADX WARN: Multi-variable type inference failed */
    public C3609S() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.ironsource.InterfaceC3556P
    /* renamed from: a */
    public C3538O mo19265a(String str) {
        AbstractC10379bz0.m10865q(str, "adId");
        this.f29757a.readLock().lock();
        try {
            return this.f29758b.get(str);
        } finally {
            this.f29757a.readLock().unlock();
        }
    }

    public C3609S(ReadWriteLock readWriteLock) {
        AbstractC10379bz0.m10865q(readWriteLock, "readWriteLock");
        this.f29757a = readWriteLock;
        this.f29758b = new LinkedHashMap();
    }

    @Override // com.ironsource.InterfaceC3556P
    /* renamed from: a */
    public List<C3538O> mo19266a() {
        this.f29757a.readLock().lock();
        List<C3538O> m34825u1 = AbstractC8207tz.m34825u1(this.f29758b.values());
        this.f29757a.readLock().unlock();
        return m34825u1;
    }

    public /* synthetic */ C3609S(ReadWriteLock readWriteLock, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ReentrantReadWriteLock() : readWriteLock);
    }

    @Override // com.ironsource.InterfaceC3556P.a
    /* renamed from: a */
    public void mo19267a(C3538O c3538o) {
        AbstractC10379bz0.m10865q(c3538o, "adInfo");
        this.f29757a.writeLock().lock();
        try {
            if (this.f29758b.get(c3538o.m19213c()) == null) {
                this.f29758b.put(c3538o.m19213c(), c3538o);
            }
        } finally {
            this.f29757a.writeLock().unlock();
        }
    }

    @Override // com.ironsource.InterfaceC3556P.a
    /* renamed from: a */
    public void mo19269a(JSONObject jSONObject, EnumC5394w0 enumC5394w0, String str) {
        AbstractC10379bz0.m10865q(jSONObject, "json");
        AbstractC10379bz0.m10865q(enumC5394w0, "adStatus");
        AbstractC10379bz0.m10865q(str, "adId");
        this.f29757a.writeLock().lock();
        try {
            C3538O c3538o = this.f29758b.get(str);
            if (c3538o == null) {
                this.f29757a.writeLock().unlock();
                return;
            }
            String optString = jSONObject.optString("bundleId");
            AbstractC10379bz0.m10862n(optString);
            if (optString.length() > 0) {
                c3538o.m19211a(optString);
            }
            String optString2 = jSONObject.optString("dynamicDemandSource");
            AbstractC10379bz0.m10862n(optString2);
            if (optString2.length() > 0) {
                c3538o.m19209a(EnumC5051i8.f35245b.m22023a(optString2));
            }
            c3538o.m19210a(enumC5394w0);
            this.f29757a.writeLock().unlock();
        } catch (Throwable th) {
            this.f29757a.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.ironsource.InterfaceC3556P.a
    /* renamed from: a */
    public void mo19268a(EnumC5394w0 enumC5394w0, String str) {
        AbstractC10379bz0.m10865q(enumC5394w0, "adStatus");
        AbstractC10379bz0.m10865q(str, "adId");
        this.f29757a.writeLock().lock();
        try {
            C3538O c3538o = this.f29758b.get(str);
            if (c3538o == null) {
                return;
            }
            c3538o.m19210a(enumC5394w0);
            c3538o.m19208a(System.currentTimeMillis() / 1000.0d);
        } finally {
            this.f29757a.writeLock().unlock();
        }
    }
}
