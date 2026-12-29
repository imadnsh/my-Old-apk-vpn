package p000;

import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;

/* renamed from: mQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7674mQ {

    /* renamed from: a */
    public final int f52461a;

    /* renamed from: b */
    public final TrackGroup f52462b;

    /* renamed from: c */
    public final int f52463c;

    /* renamed from: d */
    public final Format f52464d;

    public AbstractC7674mQ(int i, TrackGroup trackGroup, int i2) {
        this.f52461a = i;
        this.f52462b = trackGroup;
        this.f52463c = i2;
        this.f52464d = trackGroup.getFormat(i2);
    }

    /* renamed from: a */
    public abstract int mo28815a();

    /* renamed from: b */
    public abstract boolean mo28816b(AbstractC7674mQ abstractC7674mQ);
}
