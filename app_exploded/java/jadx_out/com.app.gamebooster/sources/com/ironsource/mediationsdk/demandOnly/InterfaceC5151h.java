package com.ironsource.mediationsdk.demandOnly;

import android.app.Activity;
import com.ironsource.C5216o9;
import com.ironsource.InterfaceC5061j;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5160q;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.mediationsdk.demandOnly.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5151h extends InterfaceC5160q {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.h$a */
    public static abstract class a implements InterfaceC5151h {

        /* renamed from: a */
        private final String f36302a;

        /* renamed from: b */
        private final String f36303b;

        /* renamed from: c */
        private final boolean f36304c;

        public a(String str, String str2, boolean z) {
            this.f36302a = str;
            this.f36303b = str2;
            this.f36304c = z;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5160q
        /* renamed from: a */
        public abstract IronSourceError mo22646a();

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5151h
        /* renamed from: b */
        public String mo22643b() {
            return this.f36303b;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5151h
        /* renamed from: c */
        public boolean mo22644c() {
            return this.f36304c;
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5151h
        /* renamed from: e */
        public String mo22645e() {
            return this.f36302a;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.h$b */
    public static final class b extends a {

        /* renamed from: d */
        private final String f36305d;

        /* renamed from: e */
        private final Activity f36306e;

        /* renamed from: f */
        private final ISDemandOnlyBannerLayout f36307f;

        public /* synthetic */ b(String str, Activity activity, String str2, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, activity, str2, iSDemandOnlyBannerLayout, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? false : z);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5151h.a, com.ironsource.mediationsdk.demandOnly.InterfaceC5160q
        /* renamed from: a */
        public IronSourceError mo22646a() {
            IronSourceError m22702a = new InterfaceC5160q.a(this.f36305d).m22702a(this);
            if (m22702a != null) {
                return m22702a;
            }
            return null;
        }

        /* renamed from: f */
        public final Activity m22647f() {
            return this.f36306e;
        }

        /* renamed from: g */
        public final ISDemandOnlyBannerLayout m22648g() {
            return this.f36307f;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Activity activity, String str2, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str3, boolean z) {
            super(str2, str3, z);
            AbstractC10379bz0.m10865q(str, C5216o9.f36907f);
            this.f36305d = str;
            this.f36306e = activity;
            this.f36307f = iSDemandOnlyBannerLayout;
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.h$c */
    public static final class c {

        /* renamed from: a */
        private String f36308a = "";

        /* renamed from: b */
        private Activity f36309b;

        /* renamed from: c */
        private String f36310c;

        /* renamed from: d */
        private boolean f36311d;

        /* renamed from: e */
        private String f36312e;

        /* renamed from: f */
        private ISDemandOnlyBannerLayout f36313f;

        /* renamed from: a */
        public final c m22652a(IronSource.EnumC5137a enumC5137a) {
            AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
            String enumC5137a2 = enumC5137a.toString();
            AbstractC10379bz0.m10864p(enumC5137a2, "toString(...)");
            this.f36308a = enumC5137a2;
            return this;
        }

        /* renamed from: b */
        public final c m22656b(String str) {
            this.f36310c = str;
            return this;
        }

        /* renamed from: a */
        public final c m22650a(Activity activity) {
            this.f36309b = activity;
            return this;
        }

        /* renamed from: b */
        public final d m22657b() {
            return new d(this.f36308a, this.f36309b, this.f36310c, this.f36312e, this.f36311d);
        }

        /* renamed from: a */
        public final c m22651a(Activity activity, Activity activity2) {
            if (activity == null) {
                activity = activity2;
            }
            this.f36309b = activity;
            return this;
        }

        /* renamed from: a */
        public final c m22655a(boolean z) {
            this.f36311d = z;
            return this;
        }

        /* renamed from: a */
        public final c m22654a(String str) {
            this.f36312e = str;
            return this;
        }

        /* renamed from: a */
        public final c m22653a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout) {
            this.f36313f = iSDemandOnlyBannerLayout;
            return this;
        }

        /* renamed from: a */
        public final b m22649a() {
            return new b(this.f36308a, this.f36309b, this.f36310c, this.f36313f, this.f36312e, this.f36311d);
        }
    }

    /* renamed from: com.ironsource.mediationsdk.demandOnly.h$d */
    public static final class d extends a implements InterfaceC5061j {

        /* renamed from: d */
        private final String f36314d;

        /* renamed from: e */
        private final Activity f36315e;

        public /* synthetic */ d(String str, Activity activity, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, activity, str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? false : z);
        }

        @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5151h.a, com.ironsource.mediationsdk.demandOnly.InterfaceC5160q
        /* renamed from: a */
        public IronSourceError mo22646a() {
            IronSourceError m22703a = new InterfaceC5160q.b(this.f36314d).m22703a(this);
            if (m22703a != null) {
                return m22703a;
            }
            return null;
        }

        @Override // com.ironsource.InterfaceC5061j
        /* renamed from: d */
        public Activity mo22068d() {
            return this.f36315e;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, Activity activity, String str2, String str3, boolean z) {
            super(str2, str3, z);
            AbstractC10379bz0.m10865q(str, C5216o9.f36907f);
            this.f36314d = str;
            this.f36315e = activity;
        }
    }

    /* renamed from: b */
    String mo22643b();

    /* renamed from: c */
    boolean mo22644c();

    /* renamed from: e */
    String mo22645e();
}
