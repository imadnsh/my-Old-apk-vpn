package p000;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Util;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: xO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8434xO implements InterfaceC10447cQ0 {

    /* renamed from: o */
    public static final C1224SM f60335o = new C1224SM(29);

    /* renamed from: a */
    public final C8168tO f60336a;

    /* renamed from: b */
    public final InterfaceC8944Fk0 f60337b;

    /* renamed from: c */
    public final C1550XO f60338c;

    /* renamed from: f */
    public C13727wY0 f60341f;

    /* renamed from: g */
    public C0495HS f60342g;

    /* renamed from: h */
    public Handler f60343h;

    /* renamed from: i */
    public C14248zk0 f60344i;

    /* renamed from: j */
    public C8782Ck0 f60345j;

    /* renamed from: k */
    public Uri f60346k;

    /* renamed from: l */
    public C14086yk0 f60347l;

    /* renamed from: m */
    public boolean f60348m;

    /* renamed from: e */
    public final CopyOnWriteArrayList f60340e = new CopyOnWriteArrayList();

    /* renamed from: d */
    public final HashMap f60339d = new HashMap();

    /* renamed from: n */
    public long f60349n = C1848C.TIME_UNSET;

    public C8434xO(C8168tO c8168tO, C1550XO c1550xo, InterfaceC8944Fk0 interfaceC8944Fk0) {
        this.f60336a = c8168tO;
        this.f60337b = interfaceC8944Fk0;
        this.f60338c = c1550xo;
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: a */
    public final void mo4484a(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2, boolean z) {
        C10178am1 c10178am1 = (C10178am1) interfaceC10774eQ0;
        long j3 = c10178am1.f20313a;
        Uri uri = c10178am1.f20316d.f6153c;
        YP0 yp0 = new YP0(j2);
        this.f60338c.getClass();
        this.f60341f.m35462b(yp0, 4, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
    }

    /* renamed from: b */
    public final C14086yk0 m35746b(boolean z, Uri uri) {
        HashMap hashMap = this.f60339d;
        C14086yk0 c14086yk0 = ((C8365wO) hashMap.get(uri)).f59699d;
        if (c14086yk0 != null && z) {
            if (!uri.equals(this.f60346k)) {
                List list = this.f60345j.f2181e;
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        break;
                    }
                    if (uri.equals(((C8728Bk0) list.get(i)).f1260a)) {
                        C14086yk0 c14086yk02 = this.f60347l;
                        if (c14086yk02 == null || !c14086yk02.f61363o) {
                            this.f60346k = uri;
                            C8365wO c8365wO = (C8365wO) hashMap.get(uri);
                            C14086yk0 c14086yk03 = c8365wO.f59699d;
                            if (c14086yk03 == null || !c14086yk03.f61363o) {
                                c8365wO.m35389g(m35747c(uri));
                            } else {
                                this.f60347l = c14086yk03;
                                this.f60344i.m36352w(c14086yk03);
                            }
                        }
                    } else {
                        i++;
                    }
                }
            }
            C8365wO c8365wO2 = (C8365wO) hashMap.get(uri);
            C14086yk0 c14086yk04 = c8365wO2.f59699d;
            if (!c8365wO2.f59706k) {
                c8365wO2.f59706k = true;
                if (c14086yk04 != null && !c14086yk04.f61363o) {
                    c8365wO2.m35387d(true);
                }
            }
        }
        return c14086yk0;
    }

    /* renamed from: c */
    public final Uri m35747c(Uri uri) {
        C13435uk0 c13435uk0;
        C14086yk0 c14086yk0 = this.f60347l;
        if (c14086yk0 == null || !c14086yk0.f61370v.f60563e || (c13435uk0 = (C13435uk0) ((C11896lG1) c14086yk0.f61368t).get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c13435uk0.f58627b));
        int i = c13435uk0.f58628c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    /* renamed from: d */
    public final boolean m35748d(Uri uri) {
        int i;
        C8365wO c8365wO = (C8365wO) this.f60339d.get(uri);
        if (c8365wO.f59699d == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, Util.usToMs(c8365wO.f59699d.f61369u));
        C14086yk0 c14086yk0 = c8365wO.f59699d;
        return c14086yk0.f61363o || (i = c14086yk0.f61352d) == 2 || i == 1 || c8365wO.f59700e + max > elapsedRealtime;
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: e */
    public final void mo4486e(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2) {
        C8782Ck0 c8782Ck0;
        C10178am1 c10178am1 = (C10178am1) interfaceC10774eQ0;
        AbstractC8836Dk0 abstractC8836Dk0 = (AbstractC8836Dk0) c10178am1.f20318f;
        boolean z = abstractC8836Dk0 instanceof C14086yk0;
        if (z) {
            String str = abstractC8836Dk0.f2870a;
            C8782Ck0 c8782Ck02 = C8782Ck0.f2179n;
            List singletonList = Collections.singletonList(new C8728Bk0(Uri.parse(str), new Format.Builder().setId("0").setContainerMimeType(MimeTypes.APPLICATION_M3U8).build(), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            c8782Ck0 = new C8782Ck0("", list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            c8782Ck0 = (C8782Ck0) abstractC8836Dk0;
        }
        this.f60345j = c8782Ck0;
        this.f60346k = ((C8728Bk0) c8782Ck0.f2181e.get(0)).f1260a;
        this.f60340e.add(new C8299vO(this));
        List list2 = c8782Ck0.f2180d;
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            Uri uri = (Uri) list2.get(i);
            this.f60339d.put(uri, new C8365wO(this, uri));
        }
        Uri uri2 = c10178am1.f20316d.f6153c;
        YP0 yp0 = new YP0(j2);
        C8365wO c8365wO = (C8365wO) this.f60339d.get(this.f60346k);
        if (z) {
            c8365wO.m35390h((C14086yk0) abstractC8836Dk0, yp0);
        } else {
            c8365wO.m35387d(false);
        }
        this.f60338c.getClass();
        this.f60341f.m35464d(yp0, 4, -1, null, 0, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    @Override // p000.InterfaceC10447cQ0
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.XP0 mo4494s(p000.InterfaceC10774eQ0 r18, long r19, long r21, java.io.IOException r23, int r24) {
        /*
            r17 = this;
            r0 = r17
            r12 = r23
            r1 = r18
            am1 r1 = (p000.C10178am1) r1
            YP0 r2 = new YP0
            long r3 = r1.f20313a
            I02 r3 = r1.f20316d
            android.net.Uri r3 = r3.f6153c
            r3 = r21
            r2.<init>(r3)
            int r3 = r1.f20315c
            XO r1 = r0.f60338c
            r1.getClass()
            boolean r1 = r12 instanceof androidx.media3.common.ParserException
            r4 = 1
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r1 != 0) goto L57
            boolean r1 = r12 instanceof java.io.FileNotFoundException
            if (r1 != 0) goto L57
            boolean r1 = r12 instanceof androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException
            if (r1 != 0) goto L57
            boolean r1 = r12 instanceof androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException
            if (r1 != 0) goto L57
            int r1 = androidx.media3.datasource.DataSourceException.f21178b
            r1 = r12
        L35:
            if (r1 == 0) goto L4a
            boolean r7 = r1 instanceof androidx.media3.datasource.DataSourceException
            if (r7 == 0) goto L45
            r7 = r1
            androidx.media3.datasource.DataSourceException r7 = (androidx.media3.datasource.DataSourceException) r7
            int r7 = r7.f21179a
            r8 = 2008(0x7d8, float:2.814E-42)
            if (r7 != r8) goto L45
            goto L57
        L45:
            java.lang.Throwable r1 = r1.getCause()
            goto L35
        L4a:
            int r1 = r24 + (-1)
            int r1 = r1 * 1000
            r7 = 5000(0x1388, float:7.006E-42)
            int r1 = java.lang.Math.min(r1, r7)
            long r7 = (long) r1
            r14 = r7
            goto L58
        L57:
            r14 = r5
        L58:
            int r1 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            r5 = 0
            if (r1 != 0) goto L5f
            r13 = r4
            goto L60
        L5f:
            r13 = r5
        L60:
            wY0 r1 = r0.f60341f
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = -1
            r6 = r5
            r5 = 0
            r7 = r6
            r6 = 0
            r16 = r7
            r7 = 0
            r0 = r16
            r1.m35466f(r2, r3, r4, r5, r6, r7, r8, r10, r12, r13)
            if (r13 == 0) goto L7e
            XP0 r0 = p000.C0495HS.f5791i
            return r0
        L7e:
            XP0 r1 = new XP0
            r1.<init>(r0, r14, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8434xO.mo4494s(eQ0, long, long, java.io.IOException, int):XP0");
    }
}
