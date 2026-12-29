package com.applovin.impl.sdk.nativeAd;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.AbstractC2532b;
import com.applovin.impl.AbstractC2552d;
import com.applovin.impl.AbstractC2581f8;
import com.applovin.impl.AbstractC2591g8;
import com.applovin.impl.AbstractC2621j8;
import com.applovin.impl.AbstractC2734q7;
import com.applovin.impl.AbstractC2747s0;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.C2505a8;
import com.applovin.impl.C2544c1;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2571e8;
import com.applovin.impl.C2584g1;
import com.applovin.impl.C2611i8;
import com.applovin.impl.C2827u7;
import com.applovin.impl.EnumC2873z7;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.adview.AppLovinVideoView;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.internal.partials.AppLovinVideoBridge;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC8432xM;
import p000.GD0;

@SuppressLint({"ViewConstructor"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AppLovinVastMediaView extends AppLovinMediaView implements AppLovinCommunicatorSubscriber {
    private static final String COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING = "PROGRESS_TRACKING";
    private static final long FADE_ANIMATION_DURATION_MILLIS = 250;
    private static final String TAG = "AppLovinVastMediaView";
    private final AtomicBoolean automaticPauseHandled;
    private final AtomicBoolean automaticResumeHandled;
    private final Handler countdownHandler;
    private final C2544c1 countdownManager;
    private ImageView industryIconImageView;
    private final AtomicBoolean initialOnAttachedToWindowHandled;
    private boolean isVideoMuted;
    private boolean isVideoPausedByUser;
    private final boolean isVideoStream;
    private boolean isViewAttached;
    private int lastVideoPositionFromPauseMillis;
    private final AbstractC2532b lifecycleCallbacksAdapter;
    private final AtomicBoolean mediaErrorHandled;
    private MediaPlayer mediaPlayer;
    private ImageView muteButtonImageView;
    private ImageView playPauseButtonImageView;
    private FrameLayout replayIconContainer;
    private int savedVideoPercentViewed;
    private long startTimeMillis;
    private final C2827u7 vastAd;
    private long videoDurationMillis;
    private final AtomicBoolean videoEndListenerNotified;
    private final Set<C2571e8> videoProgressTrackers;
    private final C2792e videoUiEventHandler;
    private final AppLovinVideoView videoView;
    private boolean videoWasCompleted;
    private LinearLayout videoWidgetLinearLayout;
    private Activity viewActivity;

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$a */
    public class C2788a extends AbstractC2532b {
        public C2788a() {
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (activity.equals(AppLovinVastMediaView.this.viewActivity)) {
                AppLovinVastMediaView.this.maybeHandlePause();
            }
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (!activity.equals(AppLovinVastMediaView.this.viewActivity) || AppLovinVastMediaView.this.isVideoPausedByUser) {
                return;
            }
            AppLovinVastMediaView.this.maybeHandleResume();
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$b */
    public class C2789b implements C2544c1.b {
        public C2789b() {
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: a */
        public void mo11835a() {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis - (AppLovinVastMediaView.this.videoView.getDuration() - AppLovinVastMediaView.this.videoView.getCurrentPosition()));
            int videoPercentViewed = AppLovinVastMediaView.this.getVideoPercentViewed();
            HashSet hashSet = new HashSet();
            Iterator it = new HashSet(AppLovinVastMediaView.this.videoProgressTrackers).iterator();
            while (it.hasNext()) {
                C2571e8 c2571e8 = (C2571e8) it.next();
                if (c2571e8.m12176a(seconds, videoPercentViewed)) {
                    hashSet.add(c2571e8);
                    AppLovinVastMediaView.this.videoProgressTrackers.remove(c2571e8);
                }
            }
            AppLovinVastMediaView.this.maybeFireTrackers(hashSet);
            if (videoPercentViewed >= 25 && videoPercentViewed < 50) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().m13831x();
                return;
            }
            if (videoPercentViewed >= 50 && videoPercentViewed < 75) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().m13832y();
            } else if (videoPercentViewed >= 75) {
                AppLovinVastMediaView.this.vastAd.getAdEventTracker().m13824C();
            }
        }

        @Override // com.applovin.impl.C2544c1.b
        /* renamed from: b */
        public boolean mo11836b() {
            return !AppLovinVastMediaView.this.videoWasCompleted;
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$c */
    public class ViewOnClickListenerC2790c implements View.OnClickListener {
        private ViewOnClickListenerC2790c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Uri m11579c;
            C2505a8 m15315l1 = AppLovinVastMediaView.this.vastAd.m15315l1();
            if (m15315l1 == null || (m11579c = m15315l1.m11579c()) == null) {
                return;
            }
            C2803p c2803p = AppLovinVastMediaView.this.logger;
            if (C2803p.m15039a()) {
                AppLovinVastMediaView.this.logger.m15050a(AppLovinVastMediaView.TAG, "Industry icon clicked, opening URL: " + m11579c);
            }
            AppLovinVastMediaView.this.maybeFireTrackers(C2827u7.d.INDUSTRY_ICON_CLICK);
            if (!AppLovinVastMediaView.this.nativeAd.isCustomTabsEnabled()) {
                AbstractC2734q7.m13870a(m11579c, view.getContext(), AppLovinVastMediaView.this.sdk);
                return;
            }
            C2584g1 m14610A = AppLovinVastMediaView.this.sdk.m14610A();
            AppLovinVastMediaView appLovinVastMediaView = AppLovinVastMediaView.this;
            m14610A.m12336a(m11579c, appLovinVastMediaView.nativeAd, appLovinVastMediaView.sdk.m14714w0());
        }

        public /* synthetic */ ViewOnClickListenerC2790c(AppLovinVastMediaView appLovinVastMediaView, C2788a c2788a) {
            this();
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$d */
    public class C2791d implements AppLovinTouchToClickListener.OnClickListener {
        private C2791d() {
        }

        @Override // com.applovin.impl.adview.AppLovinTouchToClickListener.OnClickListener
        public void onClick(View view, MotionEvent motionEvent) {
            Uri mo14241e0;
            AppLovinVastMediaView.this.maybeFireTrackers(C2827u7.d.VIDEO_CLICK);
            AppLovinVastMediaView.this.vastAd.getAdEventTracker().m13829v();
            if (AppLovinVastMediaView.this.vastAd.mo14305C0() && (mo14241e0 = AppLovinVastMediaView.this.vastAd.mo14241e0()) != null) {
                C2803p c2803p = AppLovinVastMediaView.this.logger;
                if (C2803p.m15039a()) {
                    AppLovinVastMediaView.this.logger.m15050a(AppLovinVastMediaView.TAG, "Clicking through video");
                }
                AppLovinVastMediaView.this.sdk.m14693l().maybeSubmitPersistentPostbacks(AppLovinVastMediaView.this.vastAd.m14357b(motionEvent));
                AppLovinVastMediaView.this.nativeAd.handleNativeAdClick(mo14241e0, null, (!((Boolean) AppLovinVastMediaView.this.sdk.m14652a(C2548c5.f23826w)).booleanValue() || AppLovinVastMediaView.this.viewActivity == null) ? AppLovinVastMediaView.this.getContext() : AppLovinVastMediaView.this.viewActivity);
            }
        }

        public /* synthetic */ C2791d(AppLovinVastMediaView appLovinVastMediaView, C2788a c2788a) {
            this();
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$e */
    public class C2792e implements MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnCompletionListener {
        private C2792e() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/nativeAd/AppLovinVastMediaView$e;->onCompletion(Landroid/media/MediaPlayer;)V");
            CreativeInfoManager.onVideoCompleted(C5666h.f41162a, mediaPlayer, "media-player");
            m14874x12cadd14(mediaPlayer);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            AppLovinVastMediaView.this.handleMediaError(GD0.m2525g(i, "Video view error (", i2, ",", ")"));
            return true;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            if (i != 3) {
                return false;
            }
            AppLovinVastMediaView.this.countdownManager.m11873b();
            if (AppLovinVastMediaView.this.isViewAttached) {
                return false;
            }
            AppLovinVastMediaView.this.pauseVideo();
            return false;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            AppLovinVastMediaView.this.mediaPlayer = mediaPlayer;
            AppLovinVastMediaView.this.mediaPlayer.setOnInfoListener(AppLovinVastMediaView.this.videoUiEventHandler);
            AppLovinVastMediaView.this.mediaPlayer.setOnErrorListener(AppLovinVastMediaView.this.videoUiEventHandler);
            float f = !AppLovinVastMediaView.this.isVideoMuted ? 1 : 0;
            AppLovinVastMediaView.this.mediaPlayer.setVolume(f, f);
            AppLovinVastMediaView.this.videoDurationMillis = r4.mediaPlayer.getDuration();
            AppLovinVastMediaView.this.vastAd.getAdEventTracker().m13825b(TimeUnit.MILLISECONDS.toSeconds(AppLovinVastMediaView.this.videoDurationMillis), AbstractC2817t7.m15225e(AppLovinVastMediaView.this.sdk));
            C2803p c2803p = AppLovinVastMediaView.this.logger;
            if (C2803p.m15039a()) {
                AppLovinVastMediaView.this.logger.m15050a(AppLovinVastMediaView.TAG, "MediaPlayer prepared: " + AppLovinVastMediaView.this.mediaPlayer);
            }
            if (AppLovinVastMediaView.this.isViewAttached) {
                AppLovinVideoBridge.VideoViewPlay(AppLovinVastMediaView.this.videoView);
            }
        }

        /* renamed from: safedk_AppLovinVastMediaView$e_onCompletion_88f7c28abf0dd7120d52ce73cde77146 */
        public void m14874x12cadd14(MediaPlayer p0) {
            C2803p c2803p = AppLovinVastMediaView.this.logger;
            if (C2803p.m15039a()) {
                AppLovinVastMediaView.this.logger.m15050a(AppLovinVastMediaView.TAG, "Video completed");
            }
            AppLovinVastMediaView.this.videoWasCompleted = true;
            AppLovinVastMediaView.this.finishVideo();
            if (AppLovinVastMediaView.this.replayIconContainer != null) {
                AbstractC2621j8.m12751a(AppLovinVastMediaView.this.replayIconContainer, AppLovinVastMediaView.FADE_ANIMATION_DURATION_MILLIS, new RunnableC2796c(this, 0));
            } else {
                AppLovinVastMediaView.this.showMediaImageView();
            }
        }

        public /* synthetic */ C2792e(AppLovinVastMediaView appLovinVastMediaView, C2788a c2788a) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m14872a() {
            AppLovinVastMediaView.this.videoView.seekTo(0);
        }
    }

    /* renamed from: com.applovin.impl.sdk.nativeAd.AppLovinVastMediaView$f */
    public class ViewOnClickListenerC2793f implements View.OnClickListener {
        private ViewOnClickListenerC2793f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == AppLovinVastMediaView.this.playPauseButtonImageView) {
                if (AppLovinVastMediaView.this.videoView.isPlaying()) {
                    AppLovinVastMediaView.this.isVideoPausedByUser = true;
                    AppLovinVastMediaView.this.maybeHandlePause();
                    return;
                } else {
                    AppLovinVastMediaView.this.isVideoPausedByUser = false;
                    AppLovinVastMediaView.this.maybeHandleResume();
                    return;
                }
            }
            if (view != AppLovinVastMediaView.this.muteButtonImageView) {
                if (view == AppLovinVastMediaView.this.replayIconContainer) {
                    AbstractC2621j8.m12760b(AppLovinVastMediaView.this.replayIconContainer, AppLovinVastMediaView.FADE_ANIMATION_DURATION_MILLIS, new RunnableC2796c(this, 1));
                }
            } else {
                if (AppLovinVastMediaView.this.mediaPlayer == null) {
                    return;
                }
                try {
                    AppLovinVastMediaView.this.isVideoMuted = !r4.isVideoMuted;
                    float f = !AppLovinVastMediaView.this.isVideoMuted ? 1 : 0;
                    AppLovinVastMediaView.this.mediaPlayer.setVolume(f, f);
                    AppLovinVastMediaView appLovinVastMediaView = AppLovinVastMediaView.this;
                    appLovinVastMediaView.populateMuteImage(appLovinVastMediaView.isVideoMuted);
                } catch (Throwable unused) {
                }
            }
        }

        public /* synthetic */ ViewOnClickListenerC2793f(AppLovinVastMediaView appLovinVastMediaView, C2788a c2788a) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m14875a() {
            AppLovinVastMediaView.this.videoWasCompleted = false;
            AppLovinVastMediaView.this.automaticResumeHandled.set(false);
            AppLovinVastMediaView.this.sdk.m14679e().m11863a(AppLovinVastMediaView.this.lifecycleCallbacksAdapter);
            AppLovinVastMediaView.this.maybeHandleResume();
        }
    }

    public AppLovinVastMediaView(AppLovinNativeAdImpl appLovinNativeAdImpl, C2782l c2782l, Context context) {
        super(appLovinNativeAdImpl, c2782l, context);
        C2788a c2788a = null;
        C2792e c2792e = new C2792e(this, c2788a);
        this.videoUiEventHandler = c2792e;
        Handler handler = new Handler(Looper.getMainLooper());
        this.countdownHandler = handler;
        this.countdownManager = new C2544c1(handler, this.sdk);
        this.videoEndListenerNotified = new AtomicBoolean();
        this.mediaErrorHandled = new AtomicBoolean();
        this.initialOnAttachedToWindowHandled = new AtomicBoolean();
        this.automaticPauseHandled = new AtomicBoolean();
        this.automaticResumeHandled = new AtomicBoolean();
        this.isVideoMuted = true;
        this.lastVideoPositionFromPauseMillis = -1;
        HashSet hashSet = new HashSet();
        this.videoProgressTrackers = hashSet;
        this.lifecycleCallbacksAdapter = new C2788a();
        C2827u7 vastAd = appLovinNativeAdImpl.getVastAd();
        this.vastAd = vastAd;
        boolean mo14235D0 = vastAd.mo14235D0();
        this.isVideoStream = mo14235D0;
        if (mo14235D0) {
            AppLovinCommunicator.getInstance(context).subscribe(this, "video_caching_failed");
        }
        if (vastAd.m15320r1()) {
            this.industryIconImageView = C2505a8.m11574a(vastAd.m15315l1().m11581e(), context, c2782l);
            int dpToPx = AppLovinSdkUtils.dpToPx(context, ((Integer) c2782l.m14652a(C2548c5.f23688g5)).intValue());
            this.industryIconImageView.setLayoutParams(new FrameLayout.LayoutParams(dpToPx, dpToPx, ((Integer) c2782l.m14652a(C2548c5.f23706i5)).intValue()));
            this.industryIconImageView.setOnClickListener(new ViewOnClickListenerC2790c(this, c2788a));
            addView(this.industryIconImageView);
        }
        if (((Boolean) c2782l.m14652a(C2548c5.f23751n5)).booleanValue()) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.videoWidgetLinearLayout = linearLayout;
            int i = 0;
            linearLayout.setOrientation(0);
            this.videoWidgetLinearLayout.setBackgroundResource(C2912R.drawable.applovin_rounded_black_background);
            this.videoWidgetLinearLayout.setAlpha(((Float) c2782l.m14652a(C2548c5.f23742m5)).floatValue());
            ImageView imageView = new ImageView(context);
            this.playPauseButtonImageView = imageView;
            imageView.setClickable(true);
            ViewOnClickListenerC2793f viewOnClickListenerC2793f = new ViewOnClickListenerC2793f(this, c2788a);
            this.playPauseButtonImageView.setOnClickListener(viewOnClickListenerC2793f);
            int dpToPx2 = AppLovinSdkUtils.dpToPx(context, ((Integer) c2782l.m14652a(C2548c5.f23724k5)).intValue());
            this.playPauseButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(dpToPx2, dpToPx2));
            populatePlayPauseImage(false);
            this.videoWidgetLinearLayout.addView(this.playPauseButtonImageView);
            this.muteButtonImageView = new ImageView(context);
            if (populateMuteImage(this.isVideoMuted)) {
                i = AppLovinSdkUtils.dpToPx(context, ((Integer) c2782l.m14652a(C2548c5.f23715j5)).intValue());
                this.muteButtonImageView.setClickable(true);
                this.muteButtonImageView.setOnClickListener(viewOnClickListenerC2793f);
                this.muteButtonImageView.setLayoutParams(new FrameLayout.LayoutParams(i, i));
                this.videoWidgetLinearLayout.addView(this.muteButtonImageView);
            }
            int dpToPx3 = AppLovinSdkUtils.dpToPx(context, ((Integer) c2782l.m14652a(C2548c5.f23733l5)).intValue());
            this.videoWidgetLinearLayout.setPadding(dpToPx3, dpToPx3, dpToPx3, dpToPx3);
            int i2 = dpToPx3 * 2;
            this.videoWidgetLinearLayout.setLayoutParams(new FrameLayout.LayoutParams(dpToPx2 + i + i2, Math.max(dpToPx2, i) + i2, 8388691));
            addView(this.videoWidgetLinearLayout);
        }
        if (((Boolean) c2782l.m14652a(C2548c5.f23760o5)).booleanValue()) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.replayIconContainer = frameLayout;
            frameLayout.setBackgroundColor(-16777216);
            this.replayIconContainer.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.replayIconContainer.setVisibility(4);
            this.replayIconContainer.setOnClickListener(new ViewOnClickListenerC2793f(this, c2788a));
            ImageView imageView2 = new ImageView(getContext());
            int dpToPx4 = AppLovinSdkUtils.dpToPx(context, ((Integer) c2782l.m14652a(C2548c5.f23769p5)).intValue());
            imageView2.setLayoutParams(new FrameLayout.LayoutParams(dpToPx4, dpToPx4, 17));
            imageView2.setImageResource(C2912R.drawable.applovin_ic_replay_icon);
            imageView2.setAdjustViewBounds(true);
            imageView2.setMaxHeight(this.replayIconContainer.getHeight());
            imageView2.setMaxWidth(this.replayIconContainer.getWidth());
            this.replayIconContainer.addView(imageView2);
            addView(this.replayIconContainer);
        }
        AppLovinVideoView appLovinVideoView = new AppLovinVideoView(getContext());
        this.videoView = appLovinVideoView;
        appLovinVideoView.setOnPreparedListener(c2792e);
        appLovinVideoView.setOnCompletionListener(c2792e);
        appLovinVideoView.setOnErrorListener(c2792e);
        appLovinVideoView.setOnTouchListener(new AppLovinTouchToClickListener(c2782l, C2548c5.f23674f0, getContext(), new C2791d(this, c2788a)));
        addView(appLovinVideoView);
        bringChildToFront(this.industryIconImageView);
        bringChildToFront(this.videoWidgetLinearLayout);
        prepareMediaPlayer();
        appLovinNativeAdImpl.setVideoView(appLovinVideoView);
        hashSet.addAll(vastAd.m15308a(C2827u7.d.VIDEO, AbstractC2581f8.f24143a));
    }

    private void areCachedAdResourcesMissing(boolean z) {
        if (AbstractC2817t7.m15162a(z, this.vastAd, this.sdk, getContext()).isEmpty()) {
            return;
        }
        handleUnavailableCachedResources();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishVideo() {
        maybeFireTrackers(C2827u7.d.VIDEO, AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
        maybeHandlePause();
        this.sdk.m14679e().m11865b(this.lifecycleCallbacksAdapter);
        if (this.videoWasCompleted) {
            maybeFireRemainingCompletionTrackers();
            this.vastAd.getAdEventTracker().m13830w();
        }
        if (this.videoEndListenerNotified.compareAndSet(false, true)) {
            this.sdk.m14693l().trackVideoEnd(this.vastAd, TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.startTimeMillis), getVideoPercentViewed(), this.isVideoStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getVideoPercentViewed() {
        int currentPosition = this.videoView.getCurrentPosition();
        if (this.videoWasCompleted) {
            return 100;
        }
        return currentPosition > 0 ? (int) ((currentPosition / this.videoDurationMillis) * 100.0f) : this.savedVideoPercentViewed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMediaError(String str) {
        if (C2803p.m15039a()) {
            this.logger.m15053b(TAG, str);
        }
        maybeFireTrackers(C2827u7.d.ERROR, EnumC2873z7.MEDIA_FILE_ERROR);
        this.vastAd.getAdEventTracker().m12816b(str);
        if (this.mediaErrorHandled.compareAndSet(false, true)) {
            this.sdk.m14617E().m14052a("handleVastVideoError", str, this.vastAd);
            finishVideo();
            showMediaImageView();
        }
    }

    private void handleUnavailableCachedResources() {
        if (C2803p.m15039a()) {
            this.logger.m15053b(TAG, "Video failed due to unavailable resources");
        }
        finishVideo();
        showMediaImageView();
    }

    private void maybeFireRemainingCompletionTrackers() {
        if (getVideoPercentViewed() < this.vastAd.m14375h0() || this.videoProgressTrackers.isEmpty()) {
            return;
        }
        if (C2803p.m15039a()) {
            this.logger.m15057k(TAG, "Firing " + this.videoProgressTrackers.size() + " un-fired video progress trackers when video was completed.");
        }
        maybeFireTrackers(this.videoProgressTrackers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeFireTrackers(Set<C2571e8> set) {
        maybeFireTrackers(set, EnumC2873z7.UNSPECIFIED);
    }

    private void maybeHandleOnAttachedToWindow() {
        if (this.initialOnAttachedToWindowHandled.compareAndSet(false, true)) {
            if (this.industryIconImageView != null && this.vastAd.m15320r1()) {
                maybeFireTrackers(C2827u7.d.INDUSTRY_ICON_IMPRESSION);
                this.industryIconImageView.setVisibility(0);
            }
            this.startTimeMillis = SystemClock.elapsedRealtime();
            maybeFireTrackers(C2827u7.d.IMPRESSION);
            maybeFireTrackers(C2827u7.d.VIDEO, "creativeView");
            this.vastAd.getAdEventTracker().m12821g();
            this.vastAd.setHasShown(true);
            this.sdk.m14693l().trackImpression(this.vastAd);
            this.viewActivity = AbstractC2552d.m12023a(AbstractC2621j8.m12758b(this));
            this.sdk.m14679e().m11863a(this.lifecycleCallbacksAdapter);
            AppLovinVideoBridge.VideoViewPlay(this.videoView);
            this.countdownManager.m11872a(COUNTDOWN_IDENTIFIER_PROGRESS_TRACKING, TimeUnit.SECONDS.toMillis(1L), new C2789b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandlePause() {
        if (this.automaticPauseHandled.compareAndSet(false, true)) {
            maybeFireTrackers(C2827u7.d.VIDEO, "pause");
            this.vastAd.getAdEventTracker().m13833z();
            pauseVideo();
            populatePlayPauseImage(true);
            this.automaticResumeHandled.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeHandleResume() {
        if (this.automaticResumeHandled.compareAndSet(false, true)) {
            maybeFireTrackers(C2827u7.d.VIDEO, "resume");
            this.vastAd.getAdEventTracker().m13822A();
            if (this.lastVideoPositionFromPauseMillis >= 0) {
                if (C2803p.m15039a()) {
                    this.logger.m15050a(TAG, "Resuming video at position " + this.lastVideoPositionFromPauseMillis);
                }
                AppLovinVideoBridge.VideoViewPlay(this.videoView);
                this.countdownManager.m11873b();
                this.lastVideoPositionFromPauseMillis = -1;
            } else if (C2803p.m15039a()) {
                this.logger.m15050a(TAG, "Invalid last video position");
            }
            populatePlayPauseImage(false);
            this.automaticPauseHandled.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseVideo() {
        if (C2803p.m15039a()) {
            this.logger.m15050a(TAG, "Pausing video");
        }
        this.savedVideoPercentViewed = getVideoPercentViewed();
        this.lastVideoPositionFromPauseMillis = this.videoView.getCurrentPosition();
        AppLovinVideoBridge.VideoViewPause(this.videoView);
        this.countdownManager.m11874c();
        if (C2803p.m15039a()) {
            this.logger.m15050a(TAG, "Paused video at position " + this.lastVideoPositionFromPauseMillis + " ms");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean populateMuteImage(boolean z) {
        if (this.muteButtonImageView == null) {
            return false;
        }
        AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) getContext().getDrawable(z ? C2912R.drawable.applovin_ic_unmute_to_mute : C2912R.drawable.applovin_ic_mute_to_unmute);
        if (animatedVectorDrawable != null) {
            this.muteButtonImageView.setImageDrawable(animatedVectorDrawable);
            animatedVectorDrawable.start();
            return true;
        }
        Uri m14313I = z ? this.vastAd.m14313I() : this.vastAd.m14367d0();
        if (m14313I == null) {
            return false;
        }
        ImageViewUtils.setImageUri(this.muteButtonImageView, m14313I, this.sdk);
        return true;
    }

    private void populatePlayPauseImage(boolean z) {
        ImageView imageView = this.playPauseButtonImageView;
        if (imageView == null) {
            return;
        }
        imageView.setImageResource(z ? C2912R.drawable.applovin_ic_play_icon : C2912R.drawable.applovin_ic_pause_icon);
    }

    private void prepareMediaPlayer() {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        areCachedAdResourcesMissing(!this.isVideoStream);
        AppLovinVideoBridge.VideoViewSetVideoUri(this.videoView, this.vastAd.mo14251n0());
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMediaImageView() {
        if (this.imageView.getDrawable() == null) {
            return;
        }
        this.imageView.setVisibility(0);
        this.videoView.setVisibility(8);
        LinearLayout linearLayout = this.videoWidgetLinearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ImageView imageView = this.industryIconImageView;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinMediaView
    public void destroy() {
        finishVideo();
        ImageView imageView = this.industryIconImageView;
        if (imageView != null) {
            imageView.setOnClickListener(null);
        }
        ImageView imageView2 = this.playPauseButtonImageView;
        if (imageView2 != null) {
            imageView2.setOnClickListener(null);
        }
        ImageView imageView3 = this.muteButtonImageView;
        if (imageView3 != null) {
            imageView3.setOnClickListener(null);
        }
        FrameLayout frameLayout = this.replayIconContainer;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(null);
        }
        AppLovinVideoView appLovinVideoView = this.videoView;
        if (appLovinVideoView != null) {
            AppLovinVideoBridge.VideoViewPause(appLovinVideoView);
            AppLovinVideoBridge.VideoViewStop(this.videoView);
        }
        this.videoView.setOnTouchListener(null);
        this.viewActivity = null;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            AppLovinVideoBridge.MediaPlayerRelease(mediaPlayer);
        }
        this.vastAd.getAdEventTracker().m12820f();
        this.countdownManager.m11871a();
        this.countdownHandler.removeCallbacksAndMessages(null);
        if (this.isVideoStream) {
            AppLovinCommunicator.getInstance(getContext()).unsubscribe(this, "video_caching_failed");
        }
        super.destroy();
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinMediaView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return TAG;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.isViewAttached = true;
        maybeHandleOnAttachedToWindow();
        if (this.isVideoPausedByUser) {
            return;
        }
        maybeHandleResume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isViewAttached = false;
        maybeHandlePause();
    }

    @Override // com.applovin.impl.sdk.nativeAd.AppLovinMediaView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("video_caching_failed".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle messageData = appLovinCommunicatorMessage.getMessageData();
            if (messageData.getLong(CreativeInfo.f40174c) == this.vastAd.getAdIdNumber() && this.isVideoStream) {
                int i = messageData.getInt("load_response_code");
                String string = messageData.getString("load_exception_message");
                if ((string == null && !AbstractC2747s0.m14034a(i)) || this.videoWasCompleted || this.videoView.isPlaying()) {
                    return;
                }
                handleMediaError(AbstractC8432xM.m35717c(i, "Video cache error during stream. ResponseCode=", ", exception=", string));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeFireTrackers(C2827u7.d dVar) {
        maybeFireTrackers(dVar, EnumC2873z7.UNSPECIFIED);
    }

    private void maybeFireTrackers(C2827u7.d dVar, String str) {
        maybeFireTrackers(dVar, str, EnumC2873z7.UNSPECIFIED);
    }

    private void maybeFireTrackers(C2827u7.d dVar, EnumC2873z7 enumC2873z7) {
        maybeFireTrackers(dVar, "", enumC2873z7);
    }

    private void maybeFireTrackers(C2827u7.d dVar, String str, EnumC2873z7 enumC2873z7) {
        maybeFireTrackers((Set<C2571e8>) this.vastAd.m15307a(dVar, str), enumC2873z7);
    }

    private void maybeFireTrackers(Set<C2571e8> set, EnumC2873z7 enumC2873z7) {
        if (set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.videoView.getCurrentPosition());
        C2611i8 m15319q1 = this.vastAd.m15319q1();
        Uri m12669d = m15319q1 != null ? m15319q1.m12669d() : null;
        if (C2803p.m15039a()) {
            this.logger.m15050a(TAG, "Firing " + set.size() + " tracker(s): " + set);
        }
        AbstractC2591g8.m12449a(set, seconds, m12669d, enumC2873z7, this.sdk);
    }
}
