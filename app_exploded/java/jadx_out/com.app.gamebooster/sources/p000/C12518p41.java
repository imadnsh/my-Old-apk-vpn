package p000;

import com.adapty.internal.utils.HashingHelper;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.Objects;
import java.util.UUID;

/* renamed from: p41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12518p41 extends AbstractC12462ol2 {
    public C12518p41(int i, String str) {
        super(i);
        if (!AbstractC0804Lz.m4584a(4, i) && !AbstractC0804Lz.m4584a(6, i)) {
            throw new IllegalArgumentException("Invalid UUID version");
        }
        if (!HashingHelper.MD5.equals(str) && !AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1.equals(str)) {
            throw new IllegalArgumentException("Invalid message digest algorithm");
        }
    }

    @Override // p000.AbstractC12462ol2
    /* renamed from: a */
    public final UUID mo6038a() {
        Objects.requireNonNull((Object) null, "Null name");
        throw null;
    }
}
