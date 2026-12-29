package com.applovin.mediation.nativeAds;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.applovin.impl.C2596h3;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.mediation.ads.C2672b;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.nativeAd.AppLovinStarRatingView;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.C2912R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC8323vk;
import p000.RunnableC12416oV0;
import p000.ViewOnClickListenerC7924pv;

@SuppressLint({"ViewConstructor"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class MaxNativeAdView extends FrameLayout {

    /* renamed from: a */
    private final View f26476a;

    /* renamed from: b */
    private final TextView f26477b;

    /* renamed from: c */
    private final TextView f26478c;

    /* renamed from: d */
    private final TextView f26479d;

    /* renamed from: e */
    private final Button f26480e;

    /* renamed from: f */
    private final ImageView f26481f;

    /* renamed from: g */
    private final FrameLayout f26482g;

    /* renamed from: h */
    private final ViewGroup f26483h;

    /* renamed from: i */
    private final FrameLayout f26484i;

    /* renamed from: j */
    private final ViewGroup f26485j;

    /* renamed from: k */
    private final ViewGroup f26486k;

    /* renamed from: l */
    private final FrameLayout f26487l;

    /* renamed from: m */
    private C2672b f26488m;

    /* renamed from: com.applovin.mediation.nativeAds.MaxNativeAdView$a */
    public class ViewTreeObserverOnPreDrawListenerC2903a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a */
        final /* synthetic */ WeakReference f26489a;

        /* renamed from: b */
        final /* synthetic */ ViewGroup f26490b;

        public ViewTreeObserverOnPreDrawListenerC2903a(WeakReference weakReference, ViewGroup viewGroup) {
            this.f26489a = weakReference;
            this.f26490b = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f26489a.get();
            if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                C2782l.f25691E0.m14635Q();
                if (C2803p.m15039a()) {
                    C2782l.f25691E0.m14635Q().m15057k("MaxNativeAdView", "Failed to remove onPreDrawListener since the view tree observer is not alive.");
                }
            } else {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            this.f26489a.clear();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f26490b.getLayoutParams();
            layoutParams.height = ((View) this.f26490b.getParent()).getWidth();
            this.f26490b.setLayoutParams(layoutParams);
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxNativeAdView(MaxNativeAd maxNativeAd, Activity activity) {
        this(maxNativeAd, activity, (StatsEvent) null);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Landroid/app/Activity;)V");
        CreativeInfoManager.onMaxNativeAdCreated(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MaxNativeAdView(MaxNativeAd p1, Activity p2, StatsEvent p3) {
        this(p1, (String) null, p2);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Landroid/app/Activity;)V");
        if ("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Landroid/app/Activity;)V" == 0) {
        } else {
            this(p1, (String) null, p2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxNativeAdView(MaxNativeAd maxNativeAd, MaxNativeAdViewBinder maxNativeAdViewBinder, Context context) {
        this(maxNativeAd, maxNativeAdViewBinder, context, (StatsEvent) null);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Lcom/applovin/mediation/nativeAds/MaxNativeAdViewBinder;Landroid/content/Context;)V");
        CreativeInfoManager.onMaxNativeAdCreated(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public MaxNativeAdView(MaxNativeAd maxNativeAd, String str, Activity activity) {
        this(maxNativeAd, str, activity, (StatsEvent) null);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Ljava/lang/String;Landroid/app/Activity;)V");
        CreativeInfoManager.onMaxNativeAdCreated(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxNativeAdView(MaxNativeAd maxNativeAd, String str, Context context) {
        this(maxNativeAd, str, context, (StatsEvent) null);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Ljava/lang/String;Landroid/content/Context;)V");
        CreativeInfoManager.onMaxNativeAdCreated(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxNativeAdView(MaxNativeAdViewBinder maxNativeAdViewBinder, Context context) {
        this(maxNativeAdViewBinder, context, (StatsEvent) null);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAdViewBinder;Landroid/content/Context;)V");
        CreativeInfoManager.onMaxNativeAdCreated(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41162a, this, me);
        return super.dispatchTouchEvent(me);
    }

    public C2672b getAdViewTracker() {
        return this.f26488m;
    }

    public TextView getAdvertiserTextView() {
        return this.f26478c;
    }

    public TextView getBodyTextView() {
        return this.f26479d;
    }

    public Button getCallToActionButton() {
        return this.f26480e;
    }

    public List<View> getClickableViews() {
        ArrayList arrayList = new ArrayList(5);
        TextView textView = this.f26477b;
        if (textView != null) {
            arrayList.add(textView);
        }
        TextView textView2 = this.f26478c;
        if (textView2 != null) {
            arrayList.add(textView2);
        }
        TextView textView3 = this.f26479d;
        if (textView3 != null) {
            arrayList.add(textView3);
        }
        Button button = this.f26480e;
        if (button != null) {
            arrayList.add(button);
        }
        ImageView imageView = this.f26481f;
        if (imageView != null) {
            arrayList.add(imageView);
        }
        return arrayList;
    }

    @Deprecated
    public FrameLayout getIconContentView() {
        return this.f26482g;
    }

    public ImageView getIconImageView() {
        return this.f26481f;
    }

    public View getMainView() {
        return this.f26476a;
    }

    @Deprecated
    public FrameLayout getMediaContentView() {
        return this.f26487l;
    }

    public ViewGroup getMediaContentViewGroup() {
        ViewGroup viewGroup = this.f26486k;
        return viewGroup != null ? viewGroup : this.f26487l;
    }

    @Deprecated
    public FrameLayout getOptionsContentView() {
        return this.f26484i;
    }

    public ViewGroup getOptionsContentViewGroup() {
        ViewGroup viewGroup = this.f26483h;
        return viewGroup != null ? viewGroup : this.f26484i;
    }

    public ViewGroup getStarRatingContentViewGroup() {
        return this.f26485j;
    }

    public TextView getTitleTextView() {
        return this.f26477b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C2672b c2672b = this.f26488m;
        if (c2672b != null) {
            c2672b.m13259c();
        }
        if (isHardwareAccelerated()) {
            return;
        }
        C2803p.m15048j("MaxNativeAdView", "Attached to non-hardware accelerated window: some native ad views require hardware accelerated Activities to render properly.");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void recycle() {
        setOnClickListener(null);
        C2672b c2672b = this.f26488m;
        if (c2672b != null) {
            c2672b.m13257a();
            this.f26488m = null;
        }
        View view = this.f26476a;
        if (view == null || view.getParent() == this) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.f26476a.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            removeView(viewGroup);
        }
        addView(this.f26476a);
    }

    public void render(C2596h3 c2596h3, AbstractC2671a.a aVar, C2782l c2782l) {
        recycle();
        if (!c2596h3.m12493y0().get() || !c2596h3.m12492x0().get()) {
            this.f26488m = new C2672b(c2596h3, this, aVar, c2782l);
        }
        MaxNativeAd nativeAd = c2596h3.getNativeAd();
        if (c2596h3.m12494z0() && nativeAd.isContainerClickable()) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15050a("MaxNativeAdView", "Enabling container click");
            }
            setOnClickListener(new ViewOnClickListenerC7924pv(nativeAd, 8));
        }
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15050a("MaxNativeAdView", "Rendering custom ad view");
        }
        m15913a(nativeAd);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MaxNativeAdView(MaxNativeAd p1, String p2, Activity p3, StatsEvent p4) {
        this(p1, p2, p3.getApplicationContext());
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Ljava/lang/String;Landroid/app/Activity;)V");
        if ("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Ljava/lang/String;Landroid/app/Activity;)V" == 0) {
        } else {
            this(p1, p2, p3.getApplicationContext());
        }
    }

    /* renamed from: a */
    private int m15911a(String str, MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return "vertical_banner_template".equals(str) ? C2912R.layout.max_native_ad_vertical_banner_view : ("media_banner_template".equals(str) || "no_body_banner_template".equals(str)) ? C2912R.layout.max_native_ad_media_banner_view : "vertical_media_banner_template".equals(str) ? C2912R.layout.max_native_ad_vertical_media_banner_view : C2912R.layout.max_native_ad_banner_view;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return "vertical_leader_template".equals(str) ? C2912R.layout.max_native_ad_vertical_leader_view : C2912R.layout.max_native_ad_leader_view;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return C2912R.layout.max_native_ad_mrec_view;
        }
        if (maxAdFormat == MaxAdFormat.NATIVE) {
            throw new IllegalArgumentException(AbstractC8323vk.m35202m("Attempting to render MAX native ad with invalid template: ", str));
        }
        throw new IllegalArgumentException("Unsupported ad format: " + maxAdFormat);
    }

    /* renamed from: b */
    private void m15916b(MaxNativeAd maxNativeAd) {
        if (StringUtils.isValidString(maxNativeAd.getTitle())) {
            this.f26477b.setText(maxNativeAd.getTitle());
        } else {
            this.f26477b.setVisibility(8);
        }
        if (this.f26478c != null) {
            if (StringUtils.isValidString(maxNativeAd.getAdvertiser())) {
                this.f26478c.setText(maxNativeAd.getAdvertiser());
            } else {
                this.f26478c.setVisibility(8);
            }
        }
        if (this.f26479d != null) {
            if (StringUtils.isValidString(maxNativeAd.getBody())) {
                this.f26479d.setText(maxNativeAd.getBody());
            } else if (maxNativeAd.getFormat() == MaxAdFormat.NATIVE || maxNativeAd.getFormat() == MaxAdFormat.MREC) {
                this.f26479d.setVisibility(8);
            } else {
                this.f26479d.setVisibility(4);
            }
        }
        if (this.f26480e != null) {
            if (StringUtils.isValidString(maxNativeAd.getCallToAction())) {
                this.f26480e.setText(maxNativeAd.getCallToAction());
            } else if (maxNativeAd.getFormat() == MaxAdFormat.NATIVE || maxNativeAd.getFormat() == MaxAdFormat.MREC) {
                this.f26480e.setVisibility(8);
            } else {
                this.f26480e.setVisibility(4);
            }
        }
        MaxNativeAd.MaxNativeAdImage icon = maxNativeAd.getIcon();
        View iconView = maxNativeAd.getIconView();
        FrameLayout frameLayout = this.f26482g;
        if (frameLayout != null) {
            if (icon == null || this.f26481f == null) {
                if (iconView != null) {
                    iconView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.f26482g.removeAllViews();
                    this.f26482g.addView(iconView);
                } else {
                    frameLayout.setVisibility(8);
                }
            } else if (icon.getDrawable() != null) {
                this.f26481f.setImageDrawable(icon.getDrawable());
            } else if (icon.getUri() == null || !StringUtils.isValidString(icon.getUri().toString())) {
                this.f26482g.setVisibility(8);
            } else {
                ImageViewUtils.setAndDownscaleImageUri(this.f26481f, icon.getUri());
            }
        }
        View optionsView = maxNativeAd.getOptionsView();
        FrameLayout frameLayout2 = this.f26484i;
        if (frameLayout2 != null && optionsView != null) {
            optionsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f26484i.addView(optionsView);
            this.f26484i.bringToFront();
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        View mediaView = maxNativeAd.getMediaView();
        if (this.f26487l != null) {
            if (mediaView != null) {
                mediaView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f26487l.addView(mediaView);
            } else if (maxNativeAd.getFormat() == MaxAdFormat.LEADER) {
                this.f26487l.setVisibility(8);
            }
        }
        if (this.f26485j != null) {
            Double starRating = maxNativeAd.getStarRating();
            if (starRating != null) {
                this.f26485j.removeAllViews();
                AppLovinStarRatingView appLovinStarRatingView = new AppLovinStarRatingView(starRating, getContext());
                appLovinStarRatingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f26485j.addView(appLovinStarRatingView);
            } else {
                this.f26485j.setVisibility(8);
            }
        }
        m15915b();
        postDelayed(new RunnableC12416oV0(this, 3), 2000L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MaxNativeAdView(MaxNativeAd p1, String p2, Context p3, StatsEvent p4) {
        this(p1, new MaxNativeAdViewBinder.Builder(-1).setTemplateType(p2).setTitleTextViewId(C2912R.id.applovin_native_title_text_view).setAdvertiserTextViewId(C2912R.id.applovin_native_advertiser_text_view).setBodyTextViewId(C2912R.id.applovin_native_body_text_view).setCallToActionButtonId(C2912R.id.applovin_native_cta_button).setIconImageViewId(C2912R.id.applovin_native_icon_image_view).setIconContentViewId(C2912R.id.applovin_native_icon_view).setOptionsContentViewGroupId(C2912R.id.applovin_native_options_view).setOptionsContentFrameLayoutId(C2912R.id.applovin_native_options_view).setStarRatingContentViewGroupId(C2912R.id.applovin_native_star_rating_view).setMediaContentViewGroupId(C2912R.id.applovin_native_media_content_view).setMediaContentFrameLayoutId(C2912R.id.applovin_native_media_content_view).build(), p3);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Ljava/lang/String;Landroid/content/Context;)V");
        if ("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Ljava/lang/String;Landroid/content/Context;)V" == 0) {
        } else {
            this(p1, new MaxNativeAdViewBinder.Builder(-1).setTemplateType(p2).setTitleTextViewId(C2912R.id.applovin_native_title_text_view).setAdvertiserTextViewId(C2912R.id.applovin_native_advertiser_text_view).setBodyTextViewId(C2912R.id.applovin_native_body_text_view).setCallToActionButtonId(C2912R.id.applovin_native_cta_button).setIconImageViewId(C2912R.id.applovin_native_icon_image_view).setIconContentViewId(C2912R.id.applovin_native_icon_view).setOptionsContentViewGroupId(C2912R.id.applovin_native_options_view).setOptionsContentFrameLayoutId(C2912R.id.applovin_native_options_view).setStarRatingContentViewGroupId(C2912R.id.applovin_native_star_rating_view).setMediaContentViewGroupId(C2912R.id.applovin_native_media_content_view).setMediaContentFrameLayoutId(C2912R.id.applovin_native_media_content_view).build(), p3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MaxNativeAdView(MaxNativeAdViewBinder p1, Context p2, StatsEvent p3) {
        this((MaxNativeAd) null, p1, p2);
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAdViewBinder;Landroid/content/Context;)V");
        if ("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAdViewBinder;Landroid/content/Context;)V" == 0) {
        } else {
            this((MaxNativeAd) null, p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MaxNativeAdView(MaxNativeAd p1, MaxNativeAdViewBinder p2, Context p3, StatsEvent p4) {
        super(p3);
        int i;
        Logger.m26786d("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Lcom/applovin/mediation/nativeAds/MaxNativeAdViewBinder;Landroid/content/Context;)V");
        if ("AppLovin|SafeDK: Execution> Lcom/applovin/mediation/nativeAds/MaxNativeAdView;-><init>(Lcom/applovin/mediation/nativeAds/MaxNativeAd;Lcom/applovin/mediation/nativeAds/MaxNativeAdViewBinder;Landroid/content/Context;)V" == 0) {
            return;
        }
        super(p3);
        boolean z = p2.templateType != null;
        MaxAdFormat format = p1 != null ? p1.getFormat() : MaxAdFormat.NATIVE;
        View view = p2.mainView;
        if (view != null) {
            this.f26476a = view;
        } else {
            if (z) {
                i = m15911a(p2.templateType, format);
            } else {
                i = p2.layoutResourceId;
            }
            this.f26476a = LayoutInflater.from(p3).inflate(i, (ViewGroup) this, false);
        }
        addView(this.f26476a);
        this.f26477b = (TextView) findViewById(p2.titleTextViewId);
        this.f26478c = (TextView) findViewById(p2.advertiserTextViewId);
        this.f26479d = (TextView) findViewById(p2.bodyTextViewId);
        this.f26480e = (Button) findViewById(p2.callToActionButtonId);
        this.f26481f = (ImageView) findViewById(p2.iconImageViewId);
        this.f26482g = (FrameLayout) findViewById(p2.iconContentViewId);
        this.f26483h = (ViewGroup) findViewById(p2.optionsContentViewGroupId);
        this.f26484i = (FrameLayout) findViewById(p2.optionsContentFrameLayoutId);
        this.f26485j = (ViewGroup) findViewById(p2.starRatingContentViewGroupId);
        this.f26486k = (ViewGroup) findViewById(p2.mediaContentViewGroupId);
        this.f26487l = (FrameLayout) findViewById(p2.mediaContentFrameLayoutId);
        if (p1 != null) {
            m15916b(p1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m15912a() {
        setSelected(true);
    }

    /* renamed from: a */
    private void m15913a(MaxNativeAd maxNativeAd) {
        TextView textView = this.f26477b;
        if (textView != null) {
            textView.setText(maxNativeAd.getTitle());
        }
        TextView textView2 = this.f26479d;
        if (textView2 != null) {
            textView2.setText(maxNativeAd.getBody());
        }
        TextView textView3 = this.f26478c;
        if (textView3 != null) {
            textView3.setText(maxNativeAd.getAdvertiser());
        }
        Button button = this.f26480e;
        if (button != null) {
            button.setText(maxNativeAd.getCallToAction());
        }
        MaxNativeAd.MaxNativeAdImage icon = maxNativeAd.getIcon();
        ImageView imageView = this.f26481f;
        if (imageView != null) {
            if (icon != null) {
                if (icon.getDrawable() != null) {
                    this.f26481f.setImageDrawable(icon.getDrawable());
                } else if (icon.getUri() != null) {
                    ImageViewUtils.setAndDownscaleImageUri(this.f26481f, icon.getUri());
                } else {
                    this.f26481f.setImageDrawable(null);
                }
            } else {
                imageView.setImageDrawable(null);
            }
        }
        View mediaView = maxNativeAd.getMediaView();
        ViewGroup viewGroup = this.f26486k;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            if (mediaView != null) {
                ViewParent parent = mediaView.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeAllViews();
                }
                mediaView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f26486k.addView(mediaView);
            }
        }
        View optionsView = maxNativeAd.getOptionsView();
        ViewGroup viewGroup2 = this.f26483h;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
            if (optionsView != null) {
                ViewParent parent2 = optionsView.getParent();
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeAllViews();
                }
                optionsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f26483h.addView(optionsView);
                this.f26483h.bringToFront();
            }
        }
        ViewGroup viewGroup3 = this.f26485j;
        if (viewGroup3 != null) {
            viewGroup3.removeAllViews();
            Double starRating = maxNativeAd.getStarRating();
            if (starRating != null) {
                AppLovinStarRatingView appLovinStarRatingView = new AppLovinStarRatingView(starRating, getContext());
                appLovinStarRatingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f26485j.addView(appLovinStarRatingView);
            }
        }
    }

    /* renamed from: b */
    private void m15915b() {
        ViewGroup viewGroup = (ViewGroup) findViewById(C2912R.id.applovin_native_inner_parent_layout);
        if (viewGroup == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC2903a(new WeakReference(viewTreeObserver), viewGroup));
        }
    }
}
