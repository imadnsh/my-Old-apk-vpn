package com.ironsource;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.T5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3633T5 {

    /* renamed from: a */
    private String f29877a;

    /* renamed from: b */
    private boolean f29878b;

    /* renamed from: c */
    private String f29879c;

    /* renamed from: d */
    private InterfaceC3671V7 f29880d;

    /* renamed from: e */
    private boolean f29881e;

    /* renamed from: f */
    private ArrayList<Pair<String, String>> f29882f;

    /* renamed from: com.ironsource.T5$a */
    public static class a {

        /* renamed from: a */
        private String f29883a;

        /* renamed from: d */
        private InterfaceC3671V7 f29886d;

        /* renamed from: b */
        private boolean f29884b = false;

        /* renamed from: c */
        private String f29885c = "POST";

        /* renamed from: e */
        private boolean f29887e = false;

        /* renamed from: f */
        private ArrayList<Pair<String, String>> f29888f = new ArrayList<>();

        public a(String str) {
            this.f29883a = "";
            if (str == null || str.isEmpty()) {
                return;
            }
            this.f29883a = str;
        }

        /* renamed from: a */
        public a m19674a(InterfaceC3671V7 interfaceC3671V7) {
            this.f29886d = interfaceC3671V7;
            return this;
        }

        /* renamed from: b */
        public a m19679b(boolean z) {
            this.f29884b = z;
            return this;
        }

        /* renamed from: c */
        public a m19680c() {
            this.f29885c = "POST";
            return this;
        }

        /* renamed from: a */
        public a m19673a(Pair<String, String> pair) {
            this.f29888f.add(pair);
            return this;
        }

        /* renamed from: b */
        public a m19678b() {
            this.f29885c = C3335Cc.f28222a;
            return this;
        }

        /* renamed from: a */
        public a m19675a(List<Pair<String, String>> list) {
            this.f29888f.addAll(list);
            return this;
        }

        /* renamed from: a */
        public a m19676a(boolean z) {
            this.f29887e = z;
            return this;
        }

        /* renamed from: a */
        public C3633T5 m19677a() {
            return new C3633T5(this);
        }
    }

    public C3633T5(a aVar) {
        this.f29881e = false;
        this.f29877a = aVar.f29883a;
        this.f29878b = aVar.f29884b;
        this.f29879c = aVar.f29885c;
        this.f29880d = aVar.f29886d;
        this.f29881e = aVar.f29887e;
        if (aVar.f29888f != null) {
            this.f29882f = new ArrayList<>(aVar.f29888f);
        }
    }

    /* renamed from: a */
    public boolean m19661a() {
        return this.f29878b;
    }

    /* renamed from: b */
    public String m19662b() {
        return this.f29877a;
    }

    /* renamed from: c */
    public InterfaceC3671V7 m19663c() {
        return this.f29880d;
    }

    /* renamed from: d */
    public ArrayList<Pair<String, String>> m19664d() {
        return new ArrayList<>(this.f29882f);
    }

    /* renamed from: e */
    public String m19665e() {
        return this.f29879c;
    }

    /* renamed from: f */
    public boolean m19666f() {
        return this.f29881e;
    }
}
