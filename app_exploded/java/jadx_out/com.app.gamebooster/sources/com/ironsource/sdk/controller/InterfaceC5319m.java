package com.ironsource.sdk.controller;

import com.ironsource.C3385F8;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.sdk.controller.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC5319m {

    /* renamed from: com.ironsource.sdk.controller.m$a */
    public static final class a implements InterfaceC5319m {

        /* renamed from: a */
        private final String f37508a;

        /* renamed from: b */
        private final String f37509b;

        /* renamed from: c */
        private final String f37510c;

        /* renamed from: d */
        private final String f37511d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            this(str, null, null, null, 14, null);
            AbstractC10379bz0.m10865q(str, "funToCall");
        }

        @Override // com.ironsource.sdk.controller.InterfaceC5319m
        /* renamed from: a */
        public String mo23894a() {
            StringBuilder sb = new StringBuilder();
            sb.append("SSA_CORE.SDKController.runFunction('" + this.f37508a);
            String str = this.f37509b;
            if (str != null && str.length() != 0) {
                sb.append("?parameters=" + this.f37509b);
            }
            String str2 = this.f37510c;
            if (str2 != null && str2.length() != 0) {
                sb.append("','" + this.f37510c);
            }
            String str3 = this.f37511d;
            if (str3 != null && str3.length() != 0) {
                sb.append("','" + this.f37511d);
            }
            sb.append("');");
            return sb.toString();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            this(str, str2, null, null, 12, null);
            AbstractC10379bz0.m10865q(str, "funToCall");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            this(str, str2, str3, null, 8, null);
            AbstractC10379bz0.m10865q(str, "funToCall");
        }

        public a(String str, String str2, String str3, String str4) {
            AbstractC10379bz0.m10865q(str, "funToCall");
            this.f37508a = str;
            this.f37509b = str2;
            this.f37510c = str3;
            this.f37511d = str4;
        }

        public /* synthetic */ a(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.m$b */
    public static final class b implements InterfaceC5319m {

        /* renamed from: a */
        private int f37512a;

        /* renamed from: b */
        private String f37513b;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC5319m interfaceC5319m, int i) {
            this(interfaceC5319m.mo23894a(), i);
            AbstractC10379bz0.m10865q(interfaceC5319m, "jsMethod");
        }

        @Override // com.ironsource.sdk.controller.InterfaceC5319m
        /* renamed from: a */
        public String mo23894a() {
            String str = "console.log(\"JS exception: \" + JSON.stringify(e));";
            if (this.f37512a != C3385F8.d.MODE_0.m18350b() && (this.f37512a < C3385F8.d.MODE_1.m18350b() || this.f37512a > C3385F8.d.MODE_3.m18350b())) {
                str = "empty";
            }
            String m35722h = AbstractC8432xM.m35722h(new StringBuilder("try{"), this.f37513b, "}catch(e){", str, "}");
            AbstractC10379bz0.m10864p(m35722h, "toString(...)");
            return m35722h;
        }

        public b(String str, int i) {
            AbstractC10379bz0.m10865q(str, "script");
            this.f37513b = str;
            this.f37512a = i;
        }
    }

    /* renamed from: a */
    String mo23894a();
}
