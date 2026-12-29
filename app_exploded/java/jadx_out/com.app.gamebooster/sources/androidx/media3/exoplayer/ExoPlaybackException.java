package androidx.media3.exoplayer;

import android.os.Bundle;
import androidx.media3.common.Format;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import p000.C12912rY0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* renamed from: h */
    public static final String f21183h = Util.intToStringMaxRadix(1001);

    /* renamed from: i */
    public static final String f21184i = Util.intToStringMaxRadix(1002);

    /* renamed from: j */
    public static final String f21185j = Util.intToStringMaxRadix(1003);

    /* renamed from: k */
    public static final String f21186k = Util.intToStringMaxRadix(1004);

    /* renamed from: l */
    public static final String f21187l = Util.intToStringMaxRadix(1005);

    /* renamed from: m */
    public static final String f21188m = Util.intToStringMaxRadix(1006);

    /* renamed from: a */
    public final int f21189a;

    /* renamed from: b */
    public final String f21190b;

    /* renamed from: c */
    public final int f21191c;

    /* renamed from: d */
    public final Format f21192d;

    /* renamed from: e */
    public final int f21193e;

    /* renamed from: f */
    public final C12912rY0 f21194f;

    /* renamed from: g */
    public final boolean f21195g;

    public ExoPlaybackException(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, false);
    }

    /* renamed from: a */
    public final ExoPlaybackException m10145a(C12912rY0 c12912rY0) {
        return new ExoPlaybackException((String) Util.castNonNull(getMessage()), getCause(), this.errorCode, this.f21189a, this.f21190b, this.f21191c, this.f21192d, this.f21193e, c12912rY0, this.timestampMs, this.f21195g);
    }

    @Override // androidx.media3.common.PlaybackException
    public final boolean errorInfoEquals(PlaybackException playbackException) {
        if (!super.errorInfoEquals(playbackException)) {
            return false;
        }
        ExoPlaybackException exoPlaybackException = (ExoPlaybackException) Util.castNonNull(playbackException);
        return this.f21189a == exoPlaybackException.f21189a && Util.areEqual(this.f21190b, exoPlaybackException.f21190b) && this.f21191c == exoPlaybackException.f21191c && Util.areEqual(this.f21192d, exoPlaybackException.f21192d) && this.f21193e == exoPlaybackException.f21193e && Util.areEqual(this.f21194f, exoPlaybackException.f21194f) && this.f21195g == exoPlaybackException.f21195g;
    }

    @Override // androidx.media3.common.PlaybackException
    public final Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(f21183h, this.f21189a);
        bundle.putString(f21184i, this.f21190b);
        bundle.putInt(f21185j, this.f21191c);
        Format format = this.f21192d;
        if (format != null) {
            bundle.putBundle(f21186k, format.toBundle(false));
        }
        bundle.putInt(f21187l, this.f21193e);
        bundle.putBoolean(f21188m, this.f21195g);
        return bundle;
    }

    public ExoPlaybackException(String str, Throwable th, int i, int i2, String str2, int i3, Format format, int i4, C12912rY0 c12912rY0, long j, boolean z) {
        super(str, th, i, Bundle.EMPTY, j);
        Assertions.checkArgument(!z || i2 == 1);
        Assertions.checkArgument(th != null || i2 == 3);
        this.f21189a = i2;
        this.f21190b = str2;
        this.f21191c = i3;
        this.f21192d = format;
        this.f21193e = i4;
        this.f21194f = c12912rY0;
        this.f21195g = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ExoPlaybackException(int r14, java.lang.Throwable r15, int r16, java.lang.String r17, int r18, androidx.media3.common.Format r19, int r20, boolean r21) {
        /*
            r13 = this;
            if (r14 == 0) goto L43
            r0 = 1
            if (r14 == r0) goto L14
            r0 = 3
            if (r14 == r0) goto L11
            java.lang.String r0 = "Unexpected runtime error"
        La:
            r5 = r17
            r6 = r18
            r7 = r19
            goto L4b
        L11:
            java.lang.String r0 = "Remote error"
            goto La
        L14:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r5 = r17
            r0.append(r5)
            java.lang.String r1 = " error, index="
            r0.append(r1)
            r6 = r18
            r0.append(r6)
            java.lang.String r1 = ", format="
            r0.append(r1)
            r7 = r19
            r0.append(r7)
            java.lang.String r1 = ", format_supported="
            r0.append(r1)
            java.lang.String r1 = androidx.media3.common.util.Util.getFormatSupportString(r20)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            goto L4b
        L43:
            r5 = r17
            r6 = r18
            r7 = r19
            java.lang.String r0 = "Source error"
        L4b:
            r1 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L58
            java.lang.String r1 = ": null"
            java.lang.String r0 = p000.AbstractC0804Lz.m4593j(r0, r1)
        L58:
            r1 = r0
            r9 = 0
            long r10 = android.os.SystemClock.elapsedRealtime()
            r0 = r13
            r4 = r14
            r2 = r15
            r3 = r16
            r8 = r20
            r12 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlaybackException.<init>(int, java.lang.Throwable, int, java.lang.String, int, androidx.media3.common.Format, int, boolean):void");
    }
}
