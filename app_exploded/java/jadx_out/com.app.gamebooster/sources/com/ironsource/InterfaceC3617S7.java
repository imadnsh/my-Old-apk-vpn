package com.ironsource;

import java.util.ArrayList;

/* renamed from: com.ironsource.S7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC3617S7 {

    /* renamed from: com.ironsource.S7$a */
    public static class a {

        /* renamed from: a */
        private final ArrayList<C3526N5> f29784a;

        /* renamed from: b */
        private boolean f29785b;

        /* renamed from: c */
        private int f29786c;

        /* renamed from: d */
        private Exception f29787d;

        public a(ArrayList<C3526N5> arrayList) {
            this.f29785b = false;
            this.f29786c = -1;
            this.f29784a = arrayList;
        }

        /* renamed from: a */
        public a m19574a(Exception exc) {
            return new a(this.f29784a, this.f29786c, this.f29785b, exc);
        }

        /* renamed from: b */
        public ArrayList<C3526N5> m19577b() {
            return this.f29784a;
        }

        /* renamed from: c */
        public boolean m19578c() {
            return this.f29785b;
        }

        public String toString() {
            return "EventSendResult{success=" + this.f29785b + ", responseCode=" + this.f29786c + ", exception=" + this.f29787d + '}';
        }

        /* renamed from: a */
        public a m19575a(boolean z) {
            return new a(this.f29784a, this.f29786c, z, this.f29787d);
        }

        /* renamed from: a */
        public a m19573a(int i) {
            return new a(this.f29784a, i, this.f29785b, this.f29787d);
        }

        /* renamed from: a */
        public String m19576a() {
            if (this.f29785b) {
                return "";
            }
            return "rc=" + this.f29786c + ", ex=" + this.f29787d;
        }

        public a(ArrayList<C3526N5> arrayList, int i, boolean z, Exception exc) {
            this.f29784a = arrayList;
            this.f29785b = z;
            this.f29787d = exc;
            this.f29786c = i;
        }
    }

    /* renamed from: a */
    void mo17791a(a aVar);
}
