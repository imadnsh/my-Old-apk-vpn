package com.adapty.p007ui.internal.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import com.adapty.internal.p006di.DIObject;
import com.adapty.internal.p006di.Dependencies;
import com.adapty.utils.AdaptyLogLevel;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5611t;
import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AZ1;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.C13068sU1;
import p000.C6626gP;
import p000.C7467jO;
import p000.IF1;
import p000.InterfaceC0255Ds;
import p000.SM0;
import p000.Uv2;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\u0012\u001a*\u0012&\u0012$\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u000f0\r0\f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0014\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015\"\u0014\u0010\u0017\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m32050d2 = {"Landroid/content/Context;", "context", "Landroidx/media3/exoplayer/ExoPlayer;", "createPlayer", "(Landroid/content/Context;)Landroidx/media3/exoplayer/ExoPlayer;", "LDs;", "createPlayerCache", "(Landroid/content/Context;)LDs;", "Landroid/net/Uri;", "Landroidx/media3/common/MediaItem;", "asMediaItem", "(Landroid/net/Uri;)Landroidx/media3/common/MediaItem;", "", "Lkotlin/Pair;", "LXD0;", "", "", "Lcom/adapty/internal/di/DIObject;", "providePlayerDeps", "(Landroid/content/Context;)Ljava/lang/Iterable;", C5611t.f40057f, "Ljava/lang/String;", "LOG_PREFIX", "LOG_PREFIX_ERROR", "adapty-ui-video_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VideoUtils {
    public static final String LOG_PREFIX = "UI (video) v4.0.0:";
    public static final String LOG_PREFIX_ERROR = "UI (video) v4.0.0 error:";
    public static final String VERSION_NAME = "4.0.0";

    public static final MediaItem asMediaItem(Uri uri) {
        AbstractC10379bz0.m10865q(uri, "<this>");
        MediaItem fromUri = MediaItem.fromUri(uri);
        AbstractC10379bz0.m10864p(fromUri, "fromUri(this)");
        return fromUri;
    }

    @SuppressLint({"RestrictedApi"})
    public static final ExoPlayer createPlayer(Context context) {
        Object m34972o;
        AbstractC10379bz0.m10865q(context, "context");
        try {
            m34972o = (InterfaceC0255Ds) Dependencies.INSTANCE.resolve(null, IF1.f6249a.mo3768b(InterfaceC0255Ds.class), null);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            return new ExoPlayer.Builder(context).setMediaSourceFactory(new C6626gP(new SmartDataSourceFactory(context, (InterfaceC0255Ds) m34972o), new C7467jO())).build();
        }
        UtilsKt.log(AdaptyLogLevel.ERROR, new VideoUtils$createPlayer$cache$2$1(m31478a));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC0255Ds createPlayerCache(Context context) {
        return new C13068sU1(new File(context.getCacheDir(), "AdaptyUI/video"), new SM0(), new AZ1(context.getApplicationContext(), "exoplayer_internal.db", null, 1));
    }

    @SuppressLint({"RestrictedApi"})
    public static final Iterable<Pair<XD0, Map<String, DIObject<?>>>> providePlayerDeps(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return Uv2.m7483R(new Pair(IF1.f6249a.mo3768b(InterfaceC0255Ds.class), Dependencies.singleVariantDiObject$default(Dependencies.INSTANCE, new VideoUtils$providePlayerDeps$1(context), null, 2, null)));
    }
}
