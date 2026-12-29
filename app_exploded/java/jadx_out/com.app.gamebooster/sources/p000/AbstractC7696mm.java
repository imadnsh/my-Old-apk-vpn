package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayList;

/* renamed from: mm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7696mm implements InterfaceC0955OJ {

    /* renamed from: a */
    public final boolean f52724a;

    /* renamed from: b */
    public final ArrayList f52725b = new ArrayList(1);

    /* renamed from: c */
    public int f52726c;

    /* renamed from: d */
    public C1221SJ f52727d;

    public AbstractC7696mm(boolean z) {
        this.f52724a = z;
    }

    @Override // p000.InterfaceC0955OJ
    public final void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2) {
        Assertions.checkNotNull(interfaceC13416ud2);
        ArrayList arrayList = this.f52725b;
        if (arrayList.contains(interfaceC13416ud2)) {
            return;
        }
        arrayList.add(interfaceC13416ud2);
        this.f52726c++;
    }

    /* renamed from: j */
    public final void m32531j(int i) {
        C1221SJ c1221sj = (C1221SJ) Util.castNonNull(this.f52727d);
        for (int i2 = 0; i2 < this.f52726c; i2++) {
            InterfaceC13416ud2 interfaceC13416ud2 = (InterfaceC13416ud2) this.f52725b.get(i2);
            boolean z = this.f52724a;
            C7885pN c7885pN = (C7885pN) interfaceC13416ud2;
            synchronized (c7885pN) {
                C11081gG1 c11081gG1 = C7885pN.f54763n;
                if (z && (c1221sj.f13788i & 8) != 8) {
                    c7885pN.f54777h += i;
                }
            }
        }
    }

    /* renamed from: k */
    public final void m32532k() {
        C1221SJ c1221sj = (C1221SJ) Util.castNonNull(this.f52727d);
        for (int i = 0; i < this.f52726c; i++) {
            InterfaceC13416ud2 interfaceC13416ud2 = (InterfaceC13416ud2) this.f52725b.get(i);
            boolean z = this.f52724a;
            C7885pN c7885pN = (C7885pN) interfaceC13416ud2;
            synchronized (c7885pN) {
                try {
                    C11081gG1 c11081gG1 = C7885pN.f54763n;
                    if (z && (c1221sj.f13788i & 8) != 8) {
                        Assertions.checkState(c7885pN.f54775f > 0);
                        long elapsedRealtime = c7885pN.f54772c.elapsedRealtime();
                        int i2 = (int) (elapsedRealtime - c7885pN.f54776g);
                        c7885pN.f54778i += i2;
                        long j = c7885pN.f54779j;
                        long j2 = c7885pN.f54777h;
                        c7885pN.f54779j = j + j2;
                        if (i2 > 0) {
                            c7885pN.f54774e.m29132a((j2 * 8000.0f) / i2, (int) Math.sqrt(j2));
                            if (c7885pN.f54778i < 2000) {
                                if (c7885pN.f54779j >= 524288) {
                                }
                                c7885pN.m33218b(i2, c7885pN.f54777h, c7885pN.f54780k);
                                c7885pN.f54776g = elapsedRealtime;
                                c7885pN.f54777h = 0L;
                            }
                            c7885pN.f54780k = (long) c7885pN.f54774e.m29133b();
                            c7885pN.m33218b(i2, c7885pN.f54777h, c7885pN.f54780k);
                            c7885pN.f54776g = elapsedRealtime;
                            c7885pN.f54777h = 0L;
                        }
                        c7885pN.f54775f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f52727d = null;
    }

    /* renamed from: l */
    public final void m32533l() {
        for (int i = 0; i < this.f52726c; i++) {
            ((InterfaceC13416ud2) this.f52725b.get(i)).getClass();
        }
    }

    /* renamed from: m */
    public final void m32534m(C1221SJ c1221sj) {
        this.f52727d = c1221sj;
        for (int i = 0; i < this.f52726c; i++) {
            InterfaceC13416ud2 interfaceC13416ud2 = (InterfaceC13416ud2) this.f52725b.get(i);
            boolean z = this.f52724a;
            C7885pN c7885pN = (C7885pN) interfaceC13416ud2;
            synchronized (c7885pN) {
                try {
                    C11081gG1 c11081gG1 = C7885pN.f54763n;
                    if (z && (c1221sj.f13788i & 8) != 8) {
                        if (c7885pN.f54775f == 0) {
                            c7885pN.f54776g = c7885pN.f54772c.elapsedRealtime();
                        }
                        c7885pN.f54775f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
