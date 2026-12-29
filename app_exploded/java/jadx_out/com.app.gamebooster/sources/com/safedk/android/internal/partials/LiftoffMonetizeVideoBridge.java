package com.safedk.android.internal.partials;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* compiled from: LiftoffMonetizeSourceFile */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes6.dex */
public class LiftoffMonetizeVideoBridge {
    public static void MediaPlayerStart(MediaPlayer mp) throws IllegalStateException {
        Logger.m26786d("LiftoffMonetizeVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/LiftoffMonetizeVideoBridge;->MediaPlayerStart(Landroid/media/MediaPlayer;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "MediaPlayerStart: ", mp, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25886a(C5666h.f41165d, mp);
                CreativeInfoManager.m25899a(C5666h.f41165d, (String) null, false, "media-player");
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in MediaPlayerStart: ", e.getMessage());
            }
        }
        mp.start();
    }

    public static void MediaPlayerStop(MediaPlayer mp) throws IllegalStateException {
        Logger.m26786d("LiftoffMonetizeVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/LiftoffMonetizeVideoBridge;->MediaPlayerStop(Landroid/media/MediaPlayer;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "MediaPlayerStop: ", mp, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25899a(C5666h.f41165d, (String) null, true, "media-player");
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in MediaPlayerStop: ", e.getMessage());
            }
        }
        mp.stop();
    }

    public static void MediaPlayerPause(MediaPlayer mp) throws IllegalStateException {
        Logger.m26786d("LiftoffMonetizeVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/LiftoffMonetizeVideoBridge;->MediaPlayerPause(Landroid/media/MediaPlayer;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "MediaPlayerPause: ", mp, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25899a(C5666h.f41165d, (String) null, true, "media-player");
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in MediaPlayerPause: ", e.getMessage());
            }
        }
        mp.pause();
    }

    public static void MediaPlayerRelease(MediaPlayer mp) throws IllegalStateException {
        Logger.m26786d("LiftoffMonetizeVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/LiftoffMonetizeVideoBridge;->MediaPlayerRelease(Landroid/media/MediaPlayer;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "MediaPlayerRelease: ", mp, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                if (CreativeInfoManager.m25904a(C5666h.f41165d, AdNetworkConfiguration.SUPPORTS_MEDIA_PLAYER_RELEASE_EOV, false)) {
                    CreativeInfoManager.m25899a(C5666h.f41165d, (String) null, true, "media-player");
                }
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in MediaPlayerStart: ", e.getMessage());
            }
        }
        mp.release();
    }

    public static void MediaPlayerSetDataSource(MediaPlayer mp, Context context, Uri uri) throws IOException, IllegalArgumentException, IllegalStateException {
        Logger.m26786d("LiftoffMonetizeVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/LiftoffMonetizeVideoBridge;->MediaPlayerSetDataSource(Landroid/media/MediaPlayer;Landroid/content/Context;Landroid/net/Uri;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "media player set data source: player ", mp, ", context ", context, ",  uri= ", uri, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                CreativeInfoManager.m25887a(C5666h.f41165d, mp, uri);
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in MediaPlayerSetDataSource: ", e.getMessage());
            }
        }
        mp.setDataSource(context, uri);
    }

    public static void MediaPlayerSetSurface(MediaPlayer mp, Surface surface) {
        Logger.m26786d("LiftoffMonetizeVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/LiftoffMonetizeVideoBridge;->MediaPlayerSetSurface(Landroid/media/MediaPlayer;Landroid/view/Surface;)V");
        if (SafeDK.m25067ad()) {
            try {
                Logger.m26788d("VideoBridge", "MediaPlayerSetSurface: player ", mp, ", surface ", surface, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            } catch (Exception e) {
                Logger.m26788d("VideoBridge", "exception in MediaPlayerSetSurface: ", e.getMessage());
            }
        }
        mp.setSurface(surface);
    }
}
