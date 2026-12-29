package p000;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import java.util.HashMap;
import java.util.Random;

/* renamed from: sP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8099sP {

    /* renamed from: h */
    public static final C8486yC f56968h = new C8486yC(1);

    /* renamed from: i */
    public static final Random f56969i = new Random();

    /* renamed from: d */
    public C11768kY0 f56973d;

    /* renamed from: f */
    public String f56975f;

    /* renamed from: a */
    public final Timeline.Window f56970a = new Timeline.Window();

    /* renamed from: b */
    public final Timeline.Period f56971b = new Timeline.Period();

    /* renamed from: c */
    public final HashMap f56972c = new HashMap();

    /* renamed from: e */
    public Timeline f56974e = Timeline.EMPTY;

    /* renamed from: g */
    public long f56976g = -1;

    /* renamed from: a */
    public final void m34224a(C8022rP c8022rP) {
        long j = c8022rP.f56113c;
        if (j != -1) {
            this.f56976g = j;
        }
        this.f56975f = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r12 != (-1)) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f A[ADDED_TO_REGION, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C8022rP m34225b(int r19, p000.C12912rY0 r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            java.util.HashMap r3 = r0.f56972c
            java.util.Collection r4 = r3.values()
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L16:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto La3
            java.lang.Object r8 = r4.next()
            rP r8 = (p000.C8022rP) r8
            long r9 = r8.f56113c
            rY0 r11 = r8.f56114d
            r12 = -1
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 != 0) goto L57
            int r9 = r8.f56112b
            if (r1 != r9) goto L57
            if (r2 == 0) goto L57
            long r9 = r2.f56199d
            sP r14 = r8.f56117g
            java.util.HashMap r15 = r14.f56972c
            r16 = r12
            java.lang.String r12 = r14.f56975f
            java.lang.Object r12 = r15.get(r12)
            rP r12 = (p000.C8022rP) r12
            if (r12 == 0) goto L4b
            long r12 = r12.f56113c
            int r15 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r15 == 0) goto L4b
            goto L50
        L4b:
            long r12 = r14.f56976g
            r14 = 1
            long r12 = r12 + r14
        L50:
            int r12 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r12 < 0) goto L59
            r8.f56113c = r9
            goto L59
        L57:
            r16 = r12
        L59:
            if (r2 != 0) goto L60
            int r9 = r8.f56112b
            if (r1 != r9) goto L16
            goto L83
        L60:
            long r9 = r2.f56199d
            if (r11 != 0) goto L71
            boolean r12 = r2.m33837b()
            if (r12 != 0) goto L16
            long r12 = r8.f56113c
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 != 0) goto L16
            goto L83
        L71:
            long r12 = r11.f56199d
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 != 0) goto L16
            int r9 = r2.f56197b
            int r10 = r11.f56197b
            if (r9 != r10) goto L16
            int r9 = r2.f56198c
            int r10 = r11.f56198c
            if (r9 != r10) goto L16
        L83:
            long r9 = r8.f56113c
            int r12 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r12 == 0) goto L9f
            int r12 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r12 >= 0) goto L8e
            goto L9f
        L8e:
            if (r12 != 0) goto L16
            java.lang.Object r9 = androidx.media3.common.util.Util.castNonNull(r5)
            rP r9 = (p000.C8022rP) r9
            rY0 r9 = r9.f56114d
            if (r9 == 0) goto L16
            if (r11 == 0) goto L16
            r5 = r8
            goto L16
        L9f:
            r5 = r8
            r6 = r9
            goto L16
        La3:
            if (r5 != 0) goto Lb5
            yC r4 = p000.C8099sP.f56968h
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            rP r5 = new rP
            r5.<init>(r0, r4, r1, r2)
            r3.put(r4, r5)
        Lb5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8099sP.m34225b(int, rY0):rP");
    }

    /* renamed from: c */
    public final synchronized String m34226c(Timeline timeline, C12912rY0 c12912rY0) {
        return m34225b(timeline.getPeriodByUid(c12912rY0.f56196a, this.f56971b).windowIndex, c12912rY0).f56111a;
    }

    /* renamed from: d */
    public final void m34227d(C0877N7 c0877n7) {
        C12912rY0 c12912rY0;
        Timeline timeline = c0877n7.f9912b;
        int i = c0877n7.f9913c;
        C12912rY0 c12912rY02 = c0877n7.f9914d;
        boolean isEmpty = timeline.isEmpty();
        HashMap hashMap = this.f56972c;
        if (isEmpty) {
            String str = this.f56975f;
            if (str != null) {
                m34224a((C8022rP) Assertions.checkNotNull((C8022rP) hashMap.get(str)));
                return;
            }
            return;
        }
        C8022rP c8022rP = (C8022rP) hashMap.get(this.f56975f);
        this.f56975f = m34225b(i, c12912rY02).f56111a;
        m34228e(c0877n7);
        if (c12912rY02 != null) {
            long j = c12912rY02.f56199d;
            if (c12912rY02.m33837b()) {
                if (c8022rP != null && c8022rP.f56113c == j && (c12912rY0 = c8022rP.f56114d) != null && c12912rY0.f56197b == c12912rY02.f56197b && c12912rY0.f56198c == c12912rY02.f56198c) {
                    return;
                }
                m34225b(i, new C12912rY0(c12912rY02.f56196a, j));
                this.f56973d.getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0010, B:10:0x0014, B:12:0x0024, B:19:0x0036, B:21:0x0042, B:23:0x0048, B:27:0x002b, B:29:0x0053, B:31:0x005f, B:32:0x0063, B:34:0x0068, B:36:0x006e, B:38:0x0085, B:39:0x00b1, B:41:0x00b5, B:42:0x00bc, B:44:0x00c6, B:46:0x00ca, B:48:0x00d7, B:51:0x00de), top: B:2:0x0001 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void m34228e(p000.C0877N7 r10) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8099sP.m34228e(N7):void");
    }
}
