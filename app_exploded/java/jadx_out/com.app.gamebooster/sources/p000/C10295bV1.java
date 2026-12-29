package p000;

import android.net.Uri;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import java.util.Collections;
import java.util.Map;

/* renamed from: bV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10295bV1 extends AbstractC0052Am {

    /* renamed from: h */
    public final C1221SJ f21817h;

    /* renamed from: i */
    public final InterfaceC0826MJ f21818i;

    /* renamed from: j */
    public final Format f21819j;

    /* renamed from: l */
    public final C1550XO f21821l;

    /* renamed from: n */
    public final RU1 f21823n;

    /* renamed from: o */
    public final MediaItem f21824o;

    /* renamed from: p */
    public InterfaceC13416ud2 f21825p;

    /* renamed from: k */
    public final long f21820k = C1848C.TIME_UNSET;

    /* renamed from: m */
    public final boolean f21822m = true;

    public C10295bV1(MediaItem.SubtitleConfiguration subtitleConfiguration, InterfaceC0826MJ interfaceC0826MJ, C1550XO c1550xo) {
        this.f21818i = interfaceC0826MJ;
        this.f21821l = c1550xo;
        MediaItem build = new MediaItem.Builder().setUri(Uri.EMPTY).setMediaId(subtitleConfiguration.uri.toString()).setSubtitleConfigurations(AbstractC12315ns0.m32846u(subtitleConfiguration)).setTag(null).build();
        this.f21824o = build;
        Format.Builder builder = new Format.Builder();
        String str = subtitleConfiguration.mimeType;
        Format.Builder label = builder.setSampleMimeType(str == null ? MimeTypes.TEXT_UNKNOWN : str).setLanguage(subtitleConfiguration.language).setSelectionFlags(subtitleConfiguration.selectionFlags).setRoleFlags(subtitleConfiguration.roleFlags).setLabel(subtitleConfiguration.label);
        String str2 = subtitleConfiguration.f21173id;
        this.f21819j = label.setId(str2 != null ? str2 : null).build();
        Map map = Collections.EMPTY_MAP;
        Uri uri = subtitleConfiguration.uri;
        Assertions.checkStateNotNull(uri, "The uri must be set.");
        this.f21817h = new C1221SJ(uri, 0L, 1, null, map, 0L, -1L, null, 1);
        this.f21823n = new RU1(C1848C.TIME_UNSET, C1848C.TIME_UNSET, C1848C.TIME_UNSET, C1848C.TIME_UNSET, 0L, 0L, true, false, false, null, build, null);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: a */
    public final MediaItem mo4844a() {
        return this.f21824o;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: c */
    public final InterfaceC12094mY0 mo7024c(C12912rY0 c12912rY0, C1091QM c1091qm, long j) {
        return new C10132aV1(this.f21817h, this.f21818i, this.f21825p, this.f21819j, this.f21820k, this.f21821l, new C13727wY0(this.f497c.f59770c, 0, c12912rY0), this.f21822m);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: d */
    public final void mo7025d() {
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: h */
    public final void mo7027h(InterfaceC12094mY0 interfaceC12094mY0) {
        ((C10132aV1) interfaceC12094mY0).f20101i.m3167P(null);
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: p */
    public final void mo306p(InterfaceC13416ud2 interfaceC13416ud2) {
        this.f21825p = interfaceC13416ud2;
        m307q(this.f21823n);
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: s */
    public final void mo309s() {
    }
}
