package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.C3415H2;
import com.ironsource.mediationsdk.C5142d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.mediationsdk.demandOnly.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5144a {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.a$a */
    public static final class a implements InterfaceC5144a {

        /* renamed from: a */
        private final List<C3415H2> f36235a;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5144a
        /* renamed from: a */
        public C3415H2 mo22599a(String str) {
            Object obj;
            AbstractC10379bz0.m10865q(str, "instanceName");
            Iterator<T> it = this.f36235a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC10379bz0.m10859k(((C3415H2) obj).m18508c(), str)) {
                    break;
                }
            }
            return (C3415H2) obj;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5144a
        /* renamed from: b */
        public String mo22601b() {
            return this.f36235a.isEmpty() ? "" : AbstractC8323vk.m35202m("1", ((C3415H2) AbstractC8207tz.m34795Q0(this.f36235a)).m18508c());
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5144a
        public C3415H2 get(int i) {
            if (i < 0 || i >= this.f36235a.size()) {
                return null;
            }
            return this.f36235a.get(i);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5144a
        public boolean isEmpty() {
            return this.f36235a.isEmpty();
        }

        public a(List<C3415H2> list) {
            AbstractC10379bz0.m10865q(list, C5142d.f36190h);
            this.f36235a = list;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5144a
        /* renamed from: a */
        public List<C3415H2> mo22600a() {
            return this.f36235a;
        }

        public /* synthetic */ a(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : list);
        }
    }

    /* renamed from: a */
    C3415H2 mo22599a(String str);

    /* renamed from: a */
    List<C3415H2> mo22600a();

    /* renamed from: b */
    String mo22601b();

    C3415H2 get(int i);

    boolean isEmpty();
}
