package io.sentry.android.core.internal.tombstone;

import io.sentry.config.AbstractC7152a;
import io.sentry.protocol.DebugImage;

/* renamed from: io.sentry.android.core.internal.tombstone.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6975b {

    /* renamed from: a */
    public String f48041a;

    /* renamed from: b */
    public String f48042b;

    /* renamed from: c */
    public long f48043c;

    /* renamed from: d */
    public long f48044d;

    /* renamed from: e */
    public long f48045e;

    /* renamed from: f */
    public long f48046f;

    /* renamed from: g */
    public long f48047g;

    /* renamed from: a */
    public final DebugImage m30826a() {
        long j = this.f48043c;
        String str = this.f48042b;
        if (str.isEmpty()) {
            return null;
        }
        DebugImage debugImage = new DebugImage();
        debugImage.setCodeId(str);
        debugImage.setCodeFile(this.f48041a);
        String m31032b = AbstractC7152a.m31032b(str);
        if (m31032b != null) {
            str = m31032b;
        }
        debugImage.setDebugId(str);
        debugImage.setImageAddr(String.format("0x%x", Long.valueOf(j)));
        debugImage.setImageSize(this.f48044d - j);
        debugImage.setType("elf");
        return debugImage;
    }
}
