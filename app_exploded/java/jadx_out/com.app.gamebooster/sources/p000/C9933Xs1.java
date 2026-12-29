package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ConditionVariable;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;

/* renamed from: Xs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9933Xs1 implements InterfaceC10774eQ0 {

    /* renamed from: a */
    public final Uri f18044a;

    /* renamed from: b */
    public final I02 f18045b;

    /* renamed from: c */
    public final C0495HS f18046c;

    /* renamed from: d */
    public final C10362bt1 f18047d;

    /* renamed from: e */
    public final ConditionVariable f18048e;

    /* renamed from: g */
    public volatile boolean f18050g;

    /* renamed from: i */
    public long f18052i;

    /* renamed from: j */
    public C1221SJ f18053j;

    /* renamed from: k */
    public Yc2 f18054k;

    /* renamed from: l */
    public boolean f18055l;

    /* renamed from: m */
    public final /* synthetic */ C10362bt1 f18056m;

    /* renamed from: f */
    public final E80 f18049f = new E80();

    /* renamed from: h */
    public boolean f18051h = true;

    public C9933Xs1(C10362bt1 c10362bt1, Uri uri, InterfaceC0955OJ interfaceC0955OJ, C0495HS c0495hs, C10362bt1 c10362bt12, ConditionVariable conditionVariable) {
        this.f18056m = c10362bt1;
        this.f18044a = uri;
        this.f18045b = new I02(interfaceC0955OJ);
        this.f18046c = c0495hs;
        this.f18047d = c10362bt12;
        this.f18048e = conditionVariable;
        YP0.f18562b.getAndIncrement();
        this.f18053j = m8283b(0L);
    }

    @Override // p000.InterfaceC10774eQ0
    /* renamed from: a */
    public final void mo8282a() {
        this.f18050g = true;
    }

    /* renamed from: b */
    public final C1221SJ m8283b(long j) {
        Map map = Collections.EMPTY_MAP;
        String str = this.f18056m.f22111i;
        Map map2 = C10362bt1.f22087O;
        Uri uri = this.f18044a;
        Assertions.checkStateNotNull(uri, "The uri must be set.");
        return new C1221SJ(uri, 0L, 1, null, map2, j, -1L, str, 6);
    }

    @Override // p000.InterfaceC10774eQ0
    public final void load() {
        InterfaceC0955OJ interfaceC0955OJ;
        InterfaceC12354o50 interfaceC12354o50;
        int i;
        int i2 = 0;
        while (i2 == 0 && !this.f18050g) {
            try {
                long j = this.f18049f.f3157a;
                C1221SJ m8283b = m8283b(j);
                this.f18053j = m8283b;
                long open = this.f18045b.open(m8283b);
                if (this.f18050g) {
                    if (i2 != 1 && this.f18046c.m3157D() != -1) {
                        this.f18049f.f3157a = this.f18046c.m3157D();
                    }
                    QF0.m5987s(this.f18045b);
                    return;
                }
                if (open != -1) {
                    open += j;
                    C10362bt1 c10362bt1 = this.f18056m;
                    c10362bt1.f22119q.post(new RunnableC9825Vs1(c10362bt1, 0));
                }
                long j2 = open;
                this.f18056m.f22121s = C13942xq0.m35875a(this.f18045b.f6151a.getResponseHeaders());
                I02 i02 = this.f18045b;
                C13942xq0 c13942xq0 = this.f18056m.f22121s;
                if (c13942xq0 == null || (i = c13942xq0.f60666f) == -1) {
                    interfaceC0955OJ = i02;
                } else {
                    interfaceC0955OJ = new C13616vq0(i02, i, this);
                    Yc2 m10747B = this.f18056m.m10747B(new C10041Zs1(0, true));
                    this.f18054k = m10747B;
                    m10747B.mo3880c(C10362bt1.f22088P);
                }
                this.f18046c.m3159H(interfaceC0955OJ, this.f18044a, this.f18045b.f6151a.getResponseHeaders(), j, j2, this.f18047d);
                if (this.f18056m.f22121s != null && (interfaceC12354o50 = (InterfaceC12354o50) this.f18046c.f5794b) != null) {
                    InterfaceC12354o50 mo8383e = interfaceC12354o50.mo8383e();
                    if (mo8383e instanceof C13490v21) {
                        ((C13490v21) mo8383e).f58812q = true;
                    }
                }
                if (this.f18051h) {
                    ((InterfaceC12354o50) Assertions.checkNotNull((InterfaceC12354o50) this.f18046c.f5794b)).mo89c(j, this.f18052i);
                    this.f18051h = false;
                }
                while (i2 == 0 && !this.f18050g) {
                    try {
                        this.f18048e.block();
                        C0495HS c0495hs = this.f18046c;
                        i2 = ((InterfaceC12354o50) Assertions.checkNotNull((InterfaceC12354o50) c0495hs.f5794b)).mo87a((InterfaceC12520p50) Assertions.checkNotNull((C6756iO) c0495hs.f5795c), this.f18049f);
                        long m3157D = this.f18046c.m3157D();
                        if (m3157D > this.f18056m.f22112j + j) {
                            this.f18048e.close();
                            C10362bt1 c10362bt12 = this.f18056m;
                            c10362bt12.f22119q.post(c10362bt12.f22118p);
                            j = m3157D;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.f18046c.m3157D() != -1) {
                    this.f18049f.f3157a = this.f18046c.m3157D();
                }
                QF0.m5987s(this.f18045b);
            } catch (Throwable th) {
                if (i2 != 1 && this.f18046c.m3157D() != -1) {
                    this.f18049f.f3157a = this.f18046c.m3157D();
                }
                QF0.m5987s(this.f18045b);
                throw th;
            }
        }
    }
}
