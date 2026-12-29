package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Util;
import com.ironsource.C5126m4;

/* renamed from: Ej */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0310Ej {

    /* renamed from: c */
    public static final C0310Ej f3606c = new C0310Ej(AbstractC12315ns0.m32846u(C0246Dj.f2861d));

    /* renamed from: d */
    public static final C11081gG1 f3607d;

    /* renamed from: e */
    public static final C11896lG1 f3608e;

    /* renamed from: a */
    public final SparseArray f3609a = new SparseArray();

    /* renamed from: b */
    public final int f3610b;

    static {
        Object[] objArr = {2, 5, 6};
        AbstractC6490eM.m29074m(3, objArr);
        f3607d = AbstractC12315ns0.m32840m(3, objArr);
        C12807qs0 c12807qs0 = new C12807qs0(4);
        c12807qs0.m33705b(5, 6);
        c12807qs0.m33705b(17, 6);
        c12807qs0.m33705b(7, 6);
        c12807qs0.m33705b(30, 10);
        c12807qs0.m33705b(18, 6);
        c12807qs0.m33705b(6, 8);
        c12807qs0.m33705b(8, 8);
        c12807qs0.m33705b(14, 8);
        f3608e = c12807qs0.m33704a(true);
    }

    public C0310Ej(C11081gG1 c11081gG1) {
        for (int i = 0; i < c11081gG1.f45493d; i++) {
            C0246Dj c0246Dj = (C0246Dj) c11081gG1.get(i);
            this.f3609a.put(c0246Dj.f2862a, c0246Dj);
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f3609a.size(); i3++) {
            i2 = Math.max(i2, ((C0246Dj) this.f3609a.valueAt(i3)).f2863b);
        }
        this.f3610b = i2;
    }

    /* renamed from: a */
    public static C11081gG1 m1950a(int i, int[] iArr) {
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            m32841n.m29208a(new C0246Dj(i2, i));
        }
        return m32841n.m31341g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x009c, code lost:
    
        if ("Xiaomi".equals(r3) == false) goto L43;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C0310Ej m1951b(android.content.Context r5, android.content.Intent r6, androidx.media3.common.AudioAttributes r7, p000.C0650Jj r8) {
        /*
            java.lang.String r0 = "audio"
            java.lang.Object r0 = r5.getSystemService(r0)
            java.lang.Object r0 = androidx.media3.common.util.Assertions.checkNotNull(r0)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            r1 = 33
            if (r8 == 0) goto L11
            goto L1b
        L11:
            int r8 = androidx.media3.common.util.Util.SDK_INT
            if (r8 < r1) goto L1a
            Jj r8 = p000.AbstractC0180Cj.m1375b(r0, r7)
            goto L1b
        L1a:
            r8 = 0
        L1b:
            int r2 = androidx.media3.common.util.Util.SDK_INT
            if (r2 < r1) goto L30
            boolean r1 = androidx.media3.common.util.Util.isTv(r5)
            if (r1 != 0) goto L2b
            boolean r1 = androidx.media3.common.util.Util.isAutomotive(r5)
            if (r1 == 0) goto L30
        L2b:
            Ej r5 = p000.AbstractC0180Cj.m1374a(r0, r7)
            return r5
        L30:
            r1 = 23
            if (r2 < r1) goto L3d
            boolean r8 = p000.AbstractC0049Aj.m274b(r0, r8)
            if (r8 == 0) goto L3d
            Ej r5 = p000.C0310Ej.f3606c
            return r5
        L3d:
            us0 r8 = new us0
            r0 = 4
            r8.<init>(r0)
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.m29208a(r0)
            r0 = 29
            r1 = 10
            if (r2 < r0) goto L79
            boolean r0 = androidx.media3.common.util.Util.isTv(r5)
            if (r0 != 0) goto L5d
            boolean r0 = androidx.media3.common.util.Util.isAutomotive(r5)
            if (r0 == 0) goto L79
        L5d:
            ns0 r5 = p000.AbstractC0113Bj.m758a(r7)
            r5.getClass()
            r8.m29211d(r5)
            Ej r5 = new Ej
            vs0 r6 = r8.mo35004h()
            int[] r6 = p000.Uv2.m7527r0(r6)
            gG1 r6 = m1950a(r1, r6)
            r5.<init>(r6)
            return r5
        L79:
            android.content.ContentResolver r5 = r5.getContentResolver()
            java.lang.String r7 = "use_external_surround_sound_flag"
            r0 = 0
            int r7 = android.provider.Settings.Global.getInt(r5, r7, r0)
            r2 = 1
            if (r7 != r2) goto L89
            r7 = r2
            goto L8a
        L89:
            r7 = r0
        L8a:
            if (r7 != 0) goto L9e
            java.lang.String r3 = androidx.media3.common.util.Util.MANUFACTURER
            java.lang.String r4 = "Amazon"
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L9e
            java.lang.String r4 = "Xiaomi"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto Lae
        L9e:
            java.lang.String r3 = "external_surround_sound_enabled"
            int r5 = android.provider.Settings.Global.getInt(r5, r3, r0)
            if (r5 != r2) goto Lae
            gG1 r5 = p000.C0310Ej.f3607d
            r5.getClass()
            r8.m29211d(r5)
        Lae:
            if (r6 == 0) goto Le4
            if (r7 != 0) goto Le4
            java.lang.String r5 = "android.media.extra.AUDIO_PLUG_STATE"
            int r5 = r6.getIntExtra(r5, r0)
            if (r5 != r2) goto Le4
            java.lang.String r5 = "android.media.extra.ENCODINGS"
            int[] r5 = r6.getIntArrayExtra(r5)
            if (r5 == 0) goto Lcc
            java.util.List r5 = p000.Uv2.m7512k(r5)
            r5.getClass()
            r8.m29211d(r5)
        Lcc:
            Ej r5 = new Ej
            vs0 r7 = r8.mo35004h()
            int[] r7 = p000.Uv2.m7527r0(r7)
            java.lang.String r8 = "android.media.extra.MAX_CHANNEL_COUNT"
            int r6 = r6.getIntExtra(r8, r1)
            gG1 r6 = m1950a(r6, r7)
            r5.<init>(r6)
            return r5
        Le4:
            Ej r5 = new Ej
            vs0 r6 = r8.mo35004h()
            int[] r6 = p000.Uv2.m7527r0(r6)
            gG1 r6 = m1950a(r1, r6)
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0310Ej.m1951b(android.content.Context, android.content.Intent, androidx.media3.common.AudioAttributes, Jj):Ej");
    }

    /* renamed from: c */
    public static C0310Ej m1952c(Context context, AudioAttributes audioAttributes, C0650Jj c0650Jj) {
        return m1951b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), audioAttributes, c0650Jj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00dc, code lost:
    
        if (r7 != 5) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f7 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f9  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair m1953d(androidx.media3.common.AudioAttributes r12, androidx.media3.common.Format r13) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0310Ej.m1953d(androidx.media3.common.AudioAttributes, androidx.media3.common.Format):android.util.Pair");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0310Ej)) {
            return false;
        }
        C0310Ej c0310Ej = (C0310Ej) obj;
        return Util.contentEquals(this.f3609a, c0310Ej.f3609a) && this.f3610b == c0310Ej.f3610b;
    }

    public final int hashCode() {
        return (Util.contentHashCode(this.f3609a) * 31) + this.f3610b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f3610b + ", audioProfiles=" + this.f3609a + C5126m4.j.f36039e;
    }
}
