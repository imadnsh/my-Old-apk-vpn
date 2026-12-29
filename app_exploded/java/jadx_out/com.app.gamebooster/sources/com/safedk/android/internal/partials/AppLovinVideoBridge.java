package com.safedk.android.internal.partials;

import android.media.MediaPlayer;
import android.net.Uri;
import android.widget.VideoView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;

/* compiled from: AppLovinSourceFile */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class AppLovinVideoBridge {
    public static void VideoViewPlay(VideoView vv) {
        Logger.m26786d("AppLovinVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/AppLovinVideoBridge;->VideoViewPlay(Landroid/widget/VideoView;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "VideoViewPlay: player ", vv, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25886a(C5666h.f41162a, (Object) vv);
                CreativeInfoManager.m25899a(C5666h.f41162a, BrandSafetyUtils.m25366a(vv), false, "video-view");
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in VideoViewPlay: ", e.getMessage());
            }
        }
        vv.start();
    }

    public static void VideoViewStop(VideoView vv) {
        Logger.m26786d("AppLovinVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/AppLovinVideoBridge;->VideoViewStop(Landroid/widget/VideoView;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "VideoViewStop: player ", vv, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25899a(C5666h.f41162a, BrandSafetyUtils.m25366a(vv), true, "video-view");
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in VideoViewStop : ", e.getMessage());
            }
        }
        vv.stopPlayback();
    }

    public static void VideoViewPause(VideoView vv) {
        Logger.m26786d("AppLovinVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/AppLovinVideoBridge;->VideoViewPause(Landroid/widget/VideoView;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "VideoViewPause: player ", vv, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25899a(C5666h.f41162a, BrandSafetyUtils.m25366a(vv), true, "video-view");
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in VideoViewPause : ", e.getMessage());
            }
        }
        vv.suspend();
    }

    public static void VideoViewSetVideoUri(VideoView vv, Uri uri) {
        Logger.m26786d("AppLovinVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/AppLovinVideoBridge;->VideoViewSetVideoUri(Landroid/widget/VideoView;Landroid/net/Uri;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "VideoViewSetVideoUri: player ", vv, ", uri: ", uri, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25887a(C5666h.f41162a, vv, uri);
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in VideoViewSetVideoPath: ", e.getMessage());
            }
        }
        vv.setVideoURI(uri);
    }

    public static void MediaPlayerRelease(MediaPlayer mp) throws IllegalStateException {
        Logger.m26786d("AppLovinVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/AppLovinVideoBridge;->MediaPlayerRelease(Landroid/media/MediaPlayer;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "MediaPlayerRelease: ", mp, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                if (CreativeInfoManager.m25904a(C5666h.f41162a, AdNetworkConfiguration.SUPPORTS_MEDIA_PLAYER_RELEASE_EOV, false)) {
                    CreativeInfoManager.m25899a(C5666h.f41162a, (String) null, true, "media-player");
                }
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in MediaPlayerStart: ", e.getMessage());
            }
        }
        mp.release();
    }
}
