package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T00 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f14302a;

    /* renamed from: b */
    public final WU1 f14303b;

    /* renamed from: c */
    public final /* synthetic */ W00 f14304c;

    public /* synthetic */ T00(W00 w00, WU1 wu1, int i) {
        this.f14302a = i;
        this.f14304c = w00;
        this.f14303b = wu1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7986qt c7986qt;
        switch (this.f14302a) {
            case 0:
                WU1 wu1 = this.f14303b;
                wu1.f16964b.m34045a();
                synchronized (wu1.f16965c) {
                    synchronized (this.f14304c) {
                        try {
                            if (this.f14304c.f16619a.f15945a.contains(new U00(this.f14303b, Y51.f18239f))) {
                                W00 w00 = this.f14304c;
                                WU1 wu12 = this.f14303b;
                                w00.getClass();
                                try {
                                    wu12.m7948h(w00.f16635q, 5);
                                } finally {
                                }
                            }
                            this.f14304c.m7807d();
                        } finally {
                        }
                    }
                }
                return;
            default:
                WU1 wu13 = this.f14303b;
                wu13.f16964b.m34045a();
                synchronized (wu13.f16965c) {
                    synchronized (this.f14304c) {
                        try {
                            if (this.f14304c.f16619a.f15945a.contains(new U00(this.f14303b, Y51.f18239f))) {
                                this.f14304c.f16637s.m9111b();
                                W00 w002 = this.f14304c;
                                WU1 wu14 = this.f14303b;
                                w002.getClass();
                                try {
                                    wu14.m7949i(w002.f16637s, w002.f16633o, w002.f16640v);
                                    this.f14304c.m7811h(this.f14303b);
                                } finally {
                                }
                            }
                            this.f14304c.m7807d();
                        } finally {
                        }
                    }
                }
                return;
        }
    }
}
