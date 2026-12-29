package p000;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.C1848C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* renamed from: bO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1949bO implements InterfaceC8374wX {

    /* renamed from: a */
    public final Object f21770a = new Object();

    /* renamed from: b */
    public MediaItem.DrmConfiguration f21771b;

    /* renamed from: c */
    public C1748aO f21772c;

    /* renamed from: a */
    public static C1748aO m10643a(MediaItem.DrmConfiguration drmConfiguration) {
        C8498yO c8498yO = new C8498yO();
        Uri uri = drmConfiguration.licenseUri;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = drmConfiguration.forceDefaultLicenseUri;
        C12273ne0 c12273ne0 = new C12273ne0();
        Assertions.checkArgument((z && TextUtils.isEmpty(uri2)) ? false : true);
        c12273ne0.f53351b = c8498yO;
        c12273ne0.f53352c = uri2;
        c12273ne0.f53350a = z;
        c12273ne0.f53353d = new HashMap();
        AbstractC13434uj2 it = drmConfiguration.licenseRequestHeaders.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            Assertions.checkNotNull(str);
            Assertions.checkNotNull(str2);
            synchronized (((HashMap) c12273ne0.f53353d)) {
                ((HashMap) c12273ne0.f53353d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = C1848C.INDEX_UNSET;
        C1550XO c1550xo = new C1550XO();
        UUID uuid = drmConfiguration.scheme;
        C9848Wd0 c9848Wd0 = C10010Zd0.f19447d;
        UUID uuid2 = (UUID) Assertions.checkNotNull(uuid);
        C9848Wd0 c9848Wd02 = (C9848Wd0) Assertions.checkNotNull(c9848Wd0);
        boolean z2 = drmConfiguration.multiSession;
        boolean z3 = drmConfiguration.playClearContentWithoutKey;
        int[] m7527r0 = Uv2.m7527r0(drmConfiguration.forcedSessionTrackTypes);
        int length = m7527r0.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = m7527r0[i2];
            Assertions.checkArgument(i3 == 2 || i3 == 1);
        }
        C1748aO c1748aO = new C1748aO(uuid2, c9848Wd02, c12273ne0, hashMap, z2, (int[]) m7527r0.clone(), z3, c1550xo);
        byte[] keySetId = drmConfiguration.getKeySetId();
        Assertions.checkState(c1748aO.f20018m.isEmpty());
        c1748aO.f20027v = keySetId;
        return c1748aO;
    }

    /* renamed from: b */
    public final InterfaceC8308vX m10644b(MediaItem mediaItem) {
        InterfaceC8308vX interfaceC8308vX;
        Assertions.checkNotNull(mediaItem.localConfiguration);
        MediaItem.DrmConfiguration drmConfiguration = mediaItem.localConfiguration.drmConfiguration;
        if (drmConfiguration == null) {
            return InterfaceC8308vX.f59095a;
        }
        synchronized (this.f21770a) {
            try {
                if (!Util.areEqual(drmConfiguration, this.f21771b)) {
                    this.f21771b = drmConfiguration;
                    this.f21772c = m10643a(drmConfiguration);
                }
                interfaceC8308vX = (InterfaceC8308vX) Assertions.checkNotNull(this.f21772c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC8308vX;
    }
}
