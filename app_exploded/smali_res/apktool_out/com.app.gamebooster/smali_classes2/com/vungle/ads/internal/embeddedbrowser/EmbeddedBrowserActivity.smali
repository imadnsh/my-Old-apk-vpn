.class public final Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;
.super Landroid/app/Activity;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/embeddedbrowser/i0;


# annotations
.annotation runtime Lkotlin/Metadata;
    bv = {}
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;",
        "Landroid/app/Activity;",
        "Lcom/vungle/ads/internal/embeddedbrowser/i0;",
        "<init>",
        "()V",
        "vungle-ads_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x7,
        0x1
    }
.end annotation


# static fields
.field public static u:Lcom/vungle/ads/internal/embeddedbrowser/a;

.field public static final v:Ljava/util/Set;


# instance fields
.field public a:Lcom/vungle/ads/internal/embeddedbrowser/i;

.field public b:Landroid/webkit/WebView;

.field public c:Lcom/vungle/ads/internal/embeddedbrowser/j0;

.field public d:Z

.field public e:Landroid/widget/ImageView;

.field public f:Landroid/widget/ImageView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/widget/LinearLayout;

.field public i:Landroid/widget/TextView;

.field public j:Ljava/lang/String;

.field public k:Z

.field public l:Ljava/lang/String;

.field public m:Z

.field public n:Ljava/lang/String;

.field public final o:Lcom/vungle/ads/internal/n2;

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Ljava/lang/String;

.field public t:Ljava/lang/Object;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/a;->a:Lcom/vungle/ads/internal/embeddedbrowser/a;

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->u:Lcom/vungle/ads/internal/embeddedbrowser/a;

    const/16 v0, 0x42

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x17

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0xa0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    filled-new-array {v0, v1, v2}, [Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->v:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    new-instance v0, Lcom/vungle/ads/internal/n2;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_SESSION_DURATION_MS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v0, v1}, Lcom/vungle/ads/internal/n2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    iput-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->o:Lcom/vungle/ads/internal/n2;

    return-void
.end method

.method public static final a(Landroid/view/View;LQt2;)LQt2;
    .locals 3

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "insets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x28f

    .line 88
    iget-object p1, p1, LQt2;->a:LMt2;

    invoke-virtual {p1, v0}, LMt2;->g(I)LSw0;

    move-result-object p1

    .line 89
    const-string v0, "insets.getInsets(\n      \u2026.Type.ime()\n            )"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    iget v0, p1, LSw0;->a:I

    iget v1, p1, LSw0;->b:I

    iget v2, p1, LSw0;->c:I

    iget p1, p1, LSw0;->d:I

    .line 91
    invoke-virtual {p0, v0, v1, v2, p1}, Landroid/view/View;->setPadding(IIII)V

    .line 92
    sget-object p0, LQt2;->b:LQt2;

    return-object p0
.end method

.method public static final a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V
    .locals 3

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 175
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    .line 176
    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    .line 177
    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    return-void

    .line 178
    :cond_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;Landroid/view/View;)V
    .locals 2

    const-string p1, "this$0"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->j:Ljava/lang/String;

    const/4 v0, 0x0

    if-nez p1, :cond_1

    .line 64
    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->f()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    if-nez p1, :cond_1

    goto :goto_1

    .line 65
    :cond_1
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->i:Landroid/widget/TextView;

    if-eqz v1, :cond_4

    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 66
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->c:Lcom/vungle/ads/internal/embeddedbrowser/j0;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->a(Ljava/lang/String;)V

    .line 67
    :cond_2
    iget-object p0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz p0, :cond_3

    invoke-static {p0, p1}, Lcom/safedk/android/internal/partials/LiftoffMonetizeNetworkBridge;->webviewLoadUrl(Landroid/webkit/WebView;Ljava/lang/String;)V

    :cond_3
    :goto_1
    return-void

    .line 68
    :cond_4
    const-string p0, "tryAgainButton"

    invoke-static {p0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0
.end method

.method public static final a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    const-string p2, "this$0"

    invoke-static {p0, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    iget-object p0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-nez p0, :cond_0

    return-void

    .line 107
    :cond_0
    iget-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    .line 108
    iget-object p0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    .line 109
    invoke-static {p2, p0}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;)V

    .line 110
    sget-boolean p0, Lcom/vungle/ads/internal/util/w;->a:Z

    .line 111
    const-string p0, "[download] blocked url="

    invoke-static {p0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    .line 112
    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "EmbeddedBrowser"

    invoke-static {p1, p0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/i;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 94
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMBEDDED_BROWSER_STORE_PRESENTATION_FAILED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 95
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    .line 96
    iget-object p0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    .line 97
    const-string v2, "mode="

    const-string v3, ";reason="

    .line 98
    invoke-static {v2, p2, v3, p1}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 99
    invoke-static {v0, v1, p0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-void
.end method

.method public static final a(Lte0;Landroid/view/View;)V
    .locals 0

    const-string p1, "$onClick"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    const-string p1, "this$0"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 147
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    move-result p1

    const/4 p3, 0x1

    if-ne p1, p3, :cond_0

    sget-object p1, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->v:Ljava/util/Set;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {p1, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->c:Lcom/vungle/ads/internal/embeddedbrowser/j0;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->a()V

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    const-string p1, "this$0"

    invoke-static {p0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result p1

    const/4 p2, 0x1

    if-ne p1, p2, :cond_0

    iget-object p0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->c:Lcom/vungle/ads/internal/embeddedbrowser/j0;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->a()V

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "com.vungle"

    invoke-static {p1, v0}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->detectAdClick(Landroid/content/Intent;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    const-string v0, "com.vungle"

    invoke-static {p1, v0}, Lcom/safedk/android/analytics/brandsafety/BrandSafetyUtils;->detectAdClick(Landroid/content/Intent;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final a(I)I
    .locals 1

    int-to-float p1, p1

    .line 93
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr p1, v0

    float-to-int p1, p1

    return p1
.end method

.method public final a(ILjava/lang/String;Lte0;)Landroid/widget/ImageView;
    .locals 2

    .line 69
    new-instance v0, Landroid/widget/ImageView;

    invoke-direct {v0, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 70
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 71
    sget-object p1, Landroid/widget/ImageView$ScaleType;->CENTER:Landroid/widget/ImageView$ScaleType;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 72
    invoke-virtual {v0, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 73
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "VungleEmbeddedBrowser"

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    const/4 p1, 0x1

    .line 74
    invoke-virtual {v0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 75
    invoke-virtual {v0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 76
    new-instance p1, Lpv;

    const/4 p2, 0x6

    invoke-direct {p1, p3, p2}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v0
.end method

.method public final a()Landroid/widget/LinearLayout;
    .locals 10

    .line 17
    new-instance v0, Landroid/widget/ImageView;

    invoke-direct {v0, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 18
    sget v1, Lcom/vungle/ads/R$drawable;->liftoff_eb_ic_error:I

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 19
    const-string v1, "VungleEmbeddedBrowserErrorIcon"

    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    const/4 v1, 0x2

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 21
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 22
    const-string v3, "Page not loading"

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/16 v3, 0x11

    .line 23
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setGravity(I)V

    const/high16 v4, 0x41600000    # 14.0f

    .line 24
    invoke-virtual {v2, v1, v4}, Landroid/widget/TextView;->setTextSize(IF)V

    const/high16 v5, -0x1000000

    .line 25
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 26
    const-string v6, "VungleEmbeddedBrowserErrorTitle"

    invoke-virtual {v2, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    new-instance v6, Landroid/widget/TextView;

    invoke-direct {v6, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 28
    const-string v7, "Try again"

    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    invoke-virtual {v6, v7}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 30
    invoke-virtual {v6, v3}, Landroid/widget/TextView;->setGravity(I)V

    const/4 v7, 0x1

    .line 31
    invoke-virtual {v6, v7}, Landroid/view/View;->setClickable(Z)V

    .line 32
    invoke-virtual {v6, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 33
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 34
    invoke-virtual {v6, v1, v4}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 35
    const-string v1, "sans-serif-medium"

    const/4 v4, 0x0

    invoke-static {v1, v4}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v1

    invoke-virtual {v6, v1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const/4 v1, -0x1

    .line 36
    invoke-virtual {v6, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 37
    new-instance v8, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v8}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    const v9, -0x98af5c

    .line 38
    invoke-virtual {v8, v9}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 39
    invoke-virtual {p0, v7}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v9

    invoke-virtual {v8, v9, v5}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    const/4 v5, 0x4

    .line 40
    invoke-virtual {p0, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v8, v5}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 41
    invoke-virtual {v6, v8}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 42
    const-string v5, "VungleEmbeddedBrowserTryAgain"

    invoke-virtual {v6, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 43
    new-instance v5, Lpv;

    const/4 v8, 0x5

    invoke-direct {v5, p0, v8}, Lpv;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v6, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    iput-object v6, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->i:Landroid/widget/TextView;

    .line 45
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 46
    invoke-virtual {v5, v7}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 47
    invoke-virtual {v5, v3}, Landroid/widget/LinearLayout;->setGravity(I)V

    const/16 v3, 0x8

    .line 48
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 49
    invoke-virtual {v5, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 50
    invoke-virtual {v5, v7}, Landroid/view/View;->setClickable(Z)V

    .line 51
    const-string v1, "VungleEmbeddedBrowserErrorView"

    invoke-virtual {v5, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    new-instance v1, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v3, 0x22

    invoke-virtual {p0, v3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v7

    invoke-virtual {p0, v3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v3

    invoke-direct {v1, v7, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 53
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 v3, 0x7

    .line 54
    invoke-virtual {p0, v3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v3

    iput v3, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 55
    invoke-virtual {v5, v2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 56
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/16 v2, 0x20

    .line 57
    invoke-virtual {p0, v2}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v2

    .line 58
    invoke-direct {v0, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/16 v1, 0xe

    .line 59
    invoke-virtual {p0, v1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 60
    invoke-virtual {v5, v6, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const/16 v0, 0x53

    .line 61
    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v0

    invoke-virtual {v6, v0}, Landroid/widget/TextView;->setMinWidth(I)V

    const/16 v0, 0xc

    .line 62
    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v1

    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v0

    invoke-virtual {v6, v1, v4, v0, v4}, Landroid/widget/TextView;->setPadding(IIII)V

    return-object v5
.end method

.method public final a(Landroid/webkit/WebView;)V
    .locals 2

    .line 144
    new-instance v0, LGb;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LGb;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 145
    new-instance v0, LxZ;

    invoke-direct {v0, p0}, LxZ;-><init>(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    return-void
.end method

.method public final a(Landroid/widget/LinearLayout;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Let2;->b(Landroid/view/Window;Z)V

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const/high16 v2, -0x80000000

    invoke-virtual {v0, v2}, Landroid/view/Window;->addFlags(I)V

    .line 3
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const v2, -0x60607

    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 5
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 6
    new-instance v2, LzX1;

    invoke-direct {v2, p1}, LzX1;-><init>(Landroid/view/View;)V

    .line 7
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x23

    if-lt v3, v4, :cond_0

    .line 8
    new-instance v3, LUt2;

    .line 9
    invoke-direct {v3, v0, v2}, LTt2;-><init>(Landroid/view/Window;LzX1;)V

    goto :goto_0

    :cond_0
    const/16 v4, 0x1e

    if-lt v3, v4, :cond_1

    .line 10
    new-instance v3, LTt2;

    invoke-direct {v3, v0, v2}, LTt2;-><init>(Landroid/view/Window;LzX1;)V

    goto :goto_0

    .line 11
    :cond_1
    new-instance v3, LRt2;

    .line 12
    invoke-direct {v3, v0, v2}, LRt2;-><init>(Landroid/view/Window;LzX1;)V

    :goto_0
    const/4 v0, 0x1

    .line 13
    invoke-virtual {v3, v0}, LVt2;->m(Z)V

    .line 14
    invoke-virtual {v3, v0}, LVt2;->l(Z)V

    .line 15
    new-instance v0, LyZ;

    invoke-direct {v0, v1}, LyZ;-><init>(I)V

    sget-object v1, Lxn2;->a:Ljava/util/WeakHashMap;

    .line 16
    invoke-static {p1, v0}, Lpn2;->m(Landroid/view/View;LLd1;)V

    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    .line 78
    :try_start_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    .line 79
    :goto_0
    instance-of v2, v1, LiI1;

    if-eqz v2, :cond_0

    move-object v1, v0

    .line 80
    :cond_0
    check-cast v1, Landroid/net/Uri;

    goto :goto_1

    :cond_1
    move-object v1, v0

    .line 81
    :goto_1
    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->g:Landroid/widget/TextView;

    if-eqz v2, :cond_5

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    const-string v1, ""

    :goto_2
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->n:Ljava/lang/String;

    if-nez v1, :cond_3

    goto :goto_3

    :cond_3
    if-eqz p1, :cond_4

    .line 83
    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->b(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_4

    .line 84
    invoke-static {p1, v1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->a(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_4

    const/4 p1, 0x0

    .line 85
    iput-boolean p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->m:Z

    .line 86
    iput-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->n:Ljava/lang/String;

    :cond_4
    :goto_3
    return-void

    .line 87
    :cond_5
    const-string p1, "domainLabel"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0
.end method

.method public final a(Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 5

    .line 148
    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->j:Ljava/lang/String;

    const/4 p1, 0x1

    .line 149
    iput-boolean p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->k:Z

    .line 150
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->h:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 151
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->i:Landroid/widget/TextView;

    if-eqz v0, :cond_3

    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 152
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz v0, :cond_2

    .line 153
    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMBEDDED_BROWSER_NAVIGATION_FAILED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->e()Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object v2

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v0

    .line 154
    const-string v3, "phase=main_frame"

    invoke-static {v3}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    if-eqz p2, :cond_0

    .line 155
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    const-string v4, ";error_code="

    .line 156
    invoke-static {p2, v4}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_1

    .line 157
    :cond_0
    const-string p2, ""

    .line 158
    :cond_1
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ";first_page="

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    iget-boolean p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->q:Z

    xor-int/2addr p1, p2

    .line 160
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 161
    invoke-static {v1, v2, v0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    :cond_2
    return-void

    .line 162
    :cond_3
    const-string p1, "tryAgainButton"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    .line 163
    :cond_4
    const-string p1, "errorView"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final a(ZZ)V
    .locals 4

    .line 168
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->e:Landroid/widget/ImageView;

    const-string v1, "backButton"

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 169
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->e:Landroid/widget/ImageView;

    if-eqz v0, :cond_4

    const v1, 0x3e99999a    # 0.3f

    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz p1, :cond_0

    move p1, v3

    goto :goto_0

    :cond_0
    move p1, v1

    :goto_0
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 170
    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->f:Landroid/widget/ImageView;

    const-string v0, "forwardButton"

    if-eqz p1, :cond_3

    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 171
    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->f:Landroid/widget/ImageView;

    if-eqz p1, :cond_2

    if-eqz p2, :cond_1

    move v1, v3

    :cond_1
    invoke-virtual {p1, v1}, Landroid/view/View;->setAlpha(F)V

    return-void

    :cond_2
    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    .line 172
    :cond_3
    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    .line 173
    :cond_4
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2

    .line 174
    :cond_5
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v2
.end method

.method public final a(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/e;)Z
    .locals 6

    const-string v0, "url"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "trigger"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 114
    :cond_0
    iget-boolean v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    .line 115
    sget-object v2, Lcom/vungle/ads/internal/embeddedbrowser/f;->a:Ljava/util/Set;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->c()Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object v2

    invoke-static {p0, p1, v2}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;)Z

    move-result v2

    goto :goto_0

    .line 116
    :cond_1
    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->c(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-static {p0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_2

    move v2, v3

    goto :goto_0

    :cond_2
    move v2, v1

    :goto_0
    if-nez v2, :cond_3

    return v1

    .line 117
    :cond_3
    sget-object v1, Lcom/vungle/ads/internal/embeddedbrowser/f;->a:Ljava/util/Set;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->c()Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object v1

    invoke-static {p1, v1}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 118
    sget-object v1, Lcom/vungle/ads/internal/embeddedbrowser/g;->c:Lcom/vungle/ads/internal/embeddedbrowser/g;

    goto :goto_1

    .line 119
    :cond_4
    sget-object v1, Lcom/vungle/ads/internal/embeddedbrowser/g;->b:Lcom/vungle/ads/internal/embeddedbrowser/g;

    .line 120
    :goto_1
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->e()Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object v2

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v4

    .line 121
    iget-boolean v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    .line 122
    invoke-static {v2, v4, p2, v1, v5}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/embeddedbrowser/e;Lcom/vungle/ads/internal/embeddedbrowser/g;Z)V

    .line 123
    sget-boolean p2, Lcom/vungle/ads/internal/util/w;->a:Z

    .line 124
    const-string p2, "[app] opened from the browser pageShown="

    invoke-static {p2}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    .line 125
    iget-boolean v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    .line 126
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, " url="

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "EmbeddedBrowser"

    invoke-static {p2, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 127
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->b()Lte0;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    .line 128
    :cond_5
    iget-boolean p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    if-nez p1, :cond_6

    .line 129
    const-string p1, "app_opened"

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->s:Ljava/lang/String;

    .line 130
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    :cond_6
    return v3
.end method

.method public final a(ZLjava/lang/String;)Z
    .locals 5

    const-string v0, "url"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 131
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 132
    :cond_0
    sget-object v2, Lcom/vungle/ads/internal/embeddedbrowser/f;->a:Ljava/util/Set;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->c()Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object v2

    invoke-virtual {v2}, Lcom/vungle/ads/internal/embeddedbrowser/x;->c()Ljava/util/Set;

    move-result-object v2

    invoke-static {p0, p2, v2}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;Ljava/lang/String;Ljava/util/Set;)Z

    move-result p2

    if-nez p2, :cond_1

    return v1

    .line 133
    :cond_1
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->e()Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object p2

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    sget-object v2, Lcom/vungle/ads/internal/embeddedbrowser/e;->e:Lcom/vungle/ads/internal/embeddedbrowser/e;

    .line 134
    sget-object v3, Lcom/vungle/ads/internal/embeddedbrowser/g;->b:Lcom/vungle/ads/internal/embeddedbrowser/g;

    .line 135
    iget-boolean v4, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    .line 136
    invoke-static {p2, v1, v2, v3, v4}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/embeddedbrowser/e;Lcom/vungle/ads/internal/embeddedbrowser/g;Z)V

    .line 137
    sget-boolean p2, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "[app] custom scheme opened an installed app userTap="

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, " pageShown="

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    iget-boolean v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    .line 139
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v1, "EmbeddedBrowser"

    invoke-static {v1, p2}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 140
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->b()Lte0;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    :cond_2
    if-eqz p1, :cond_3

    .line 141
    iget-boolean p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    if-nez p1, :cond_4

    .line 142
    :cond_3
    const-string p1, "app_opened"

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->s:Ljava/lang/String;

    .line 143
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    :cond_4
    const/4 p1, 0x1

    return p1
.end method

.method public final b(Ljava/lang/String;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->n:Ljava/lang/String;

    if-eqz v0, :cond_2

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->b(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "EmbeddedBrowser"

    const-string v0, "[close] blank page after the store, closing"

    invoke-static {p1, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 5
    const-string p1, "blank_after_store"

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->s:Ljava/lang/String;

    .line 6
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    return-void

    .line 7
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    move-result v1

    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoForward()Z

    move-result v0

    invoke-virtual {p0, v1, v0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(ZZ)V

    .line 8
    :cond_3
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->i:Landroid/widget/TextView;

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 9
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-nez v0, :cond_4

    goto :goto_1

    .line 10
    :cond_4
    iget-object v3, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->l:Ljava/lang/String;

    invoke-static {p1, v3}, Lcom/vungle/ads/internal/embeddedbrowser/u;->a(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 11
    iput-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->l:Ljava/lang/String;

    return-void

    .line 12
    :cond_5
    iget-boolean p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->q:Z

    if-nez p1, :cond_7

    iget-boolean p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->k:Z

    if-nez p1, :cond_7

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result p1

    if-eqz p1, :cond_6

    goto :goto_1

    .line 13
    :cond_6
    iput-boolean v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->q:Z

    .line 14
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->e()Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object p1

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->o:Lcom/vungle/ads/internal/n2;

    invoke-virtual {v1}, Lcom/vungle/ads/internal/n2;->c()J

    move-result-wide v1

    invoke-static {p1, v0, v1, v2}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;J)V

    :cond_7
    :goto_1
    return-void

    .line 15
    :cond_8
    const-string p1, "tryAgainButton"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    return v0
.end method

.method public final c()V
    .locals 3

    .line 27
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->h:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const/16 v2, 0x8

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 28
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->i:Landroid/widget/TextView;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    return-void

    :cond_0
    const-string v0, "tryAgainButton"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    .line 29
    :cond_1
    const-string v0, "errorView"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final c(Ljava/lang/String;)Z
    .locals 8

    const-string v0, "url"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-nez v0, :cond_1

    goto/16 :goto_1

    .line 3
    :cond_1
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->c()Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object v2

    invoke-virtual {v2}, Lcom/vungle/ads/internal/embeddedbrowser/x;->b()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_1

    .line 4
    :cond_2
    invoke-static {p0, v2}, Lcom/vungle/ads/internal/presenter/d;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v2

    .line 5
    invoke-static {p0, v2}, Lcom/vungle/ads/internal/presenter/d;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v3

    const-string v4, "inline_install"

    const-wide/16 v5, 0x2

    if-nez v3, :cond_3

    .line 6
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    .line 7
    const-string v3, "message: play store not installed"

    invoke-static {v5, v6, v2, v3}, Lcom/vungle/ads/internal/presenter/d;->a(JLcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 8
    const-string v2, "play_not_installed"

    invoke-static {v0, v2, v4}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Lcom/vungle/ads/internal/embeddedbrowser/i;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    const/16 v3, 0x7d1

    .line 9
    :try_start_0
    invoke-static {p0, v2, v3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    sget-object v2, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    .line 10
    :goto_0
    invoke-static {v2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v3

    if-nez v3, :cond_4

    check-cast v2, LTi2;

    .line 11
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    .line 12
    invoke-static {v2}, Lcom/vungle/ads/internal/presenter/d;->a(Lcom/vungle/ads/internal/util/u;)V

    .line 13
    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_STORE_PRESENTED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 14
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->e()Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object v3

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v4

    .line 15
    const-string v5, "mode=inline_install"

    invoke-static {v2, v3, v4, v5}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 16
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->b()Lte0;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_2

    .line 17
    :cond_4
    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    .line 18
    const-string v7, "message: "

    invoke-static {v7}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    .line 19
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 20
    invoke-static {v5, v6, v2, v3}, Lcom/vungle/ads/internal/presenter/d;->a(JLcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 21
    const-string v2, "launch_failed"

    invoke-static {v0, v2, v4}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Lcom/vungle/ads/internal/embeddedbrowser/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    :goto_1
    invoke-virtual {p0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_5
    :goto_2
    move v0, v1

    goto :goto_3

    :cond_6
    const/4 v0, 0x0

    .line 23
    :goto_3
    sget-boolean v2, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "[store] match handled="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v3, " url="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "EmbeddedBrowser"

    invoke-static {v3, v2}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    if-eqz v0, :cond_7

    .line 24
    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->l:Ljava/lang/String;

    .line 25
    iput-boolean v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->m:Z

    const/4 p1, 0x0

    .line 26
    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->n:Ljava/lang/String;

    :cond_7
    return v0
.end method

.method public final d()V
    .locals 2

    .line 16
    new-instance v0, Lgf;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lgf;-><init>(Ljava/lang/Object;I)V

    .line 17
    iput-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->t:Ljava/lang/Object;

    .line 18
    invoke-static {p0}, LZH;->i(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)Landroid/window/OnBackInvokedDispatcher;

    move-result-object v1

    invoke-static {v1, v0}, LZH;->r(Landroid/window/OnBackInvokedDispatcher;Lgf;)V

    return-void
.end method

.method public final d(Ljava/lang/String;)Z
    .locals 5

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/f;->a:Ljava/util/Set;

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lcom/vungle/ads/internal/embeddedbrowser/i;->c()Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object v0

    if-nez v0, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-static {p1, v0}, Lcom/vungle/ads/internal/embeddedbrowser/f;->a(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;)Z

    move-result v0

    const-string v2, "EmbeddedBrowser"

    if-nez v0, :cond_1

    .line 2
    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "[store] matched URL is not a store URL, loading it in the browser"

    invoke-static {v2, p1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    return v1

    .line 3
    :cond_1
    invoke-static {p0, p1}, Lcom/vungle/ads/internal/presenter/d;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    .line 4
    invoke-static {p0, p1}, Lcom/vungle/ads/internal/presenter/d;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v0

    const-string v3, "app_store"

    if-nez v0, :cond_2

    .line 5
    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz p1, :cond_6

    const-string v0, "play_not_installed"

    invoke-static {p1, v0, v3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Lcom/vungle/ads/internal/embeddedbrowser/i;Ljava/lang/String;Ljava/lang/String;)V

    return v1

    .line 6
    :cond_2
    :try_start_0
    invoke-static {p0, p1}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    sget-object p1, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    .line 7
    :goto_0
    instance-of p1, p1, LiI1;

    xor-int/lit8 v0, p1, 0x1

    .line 8
    sget-boolean v1, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "[store] fallback to the Google Play App opened="

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    if-eqz p1, :cond_3

    .line 9
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz v1, :cond_3

    const-string v2, "launch_failed"

    invoke-static {v1, v2, v3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Lcom/vungle/ads/internal/embeddedbrowser/i;Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    if-nez p1, :cond_5

    .line 10
    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz p1, :cond_4

    .line 11
    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->e()Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object v1

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object p1

    sget-object v2, Lcom/vungle/ads/internal/embeddedbrowser/e;->f:Lcom/vungle/ads/internal/embeddedbrowser/e;

    .line 12
    sget-object v3, Lcom/vungle/ads/internal/embeddedbrowser/g;->c:Lcom/vungle/ads/internal/embeddedbrowser/g;

    .line 13
    iget-boolean v4, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d:Z

    .line 14
    invoke-static {v1, p1, v2, v3, v4}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/embeddedbrowser/e;Lcom/vungle/ads/internal/embeddedbrowser/g;Z)V

    .line 15
    :cond_4
    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->b()Lte0;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_5
    return v0

    :cond_6
    :goto_1
    return v1
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1, "me"    # Landroid/view/MotionEvent;

    const-string v0, "com.vungle"

    invoke-static {p0, v0, p1}, Lcom/safedk/android/analytics/brandsafety/DetectTouchUtils;->activityOnTouch(Landroid/app/Activity;Ljava/lang/String;Landroid/view/MotionEvent;)V

    invoke-super {p0, p1}, Landroid/app/Activity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method public final finish()V
    .locals 5

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->s:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "user"

    :cond_0
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    iget-boolean v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->r:Z

    if-nez v2, :cond_3

    iget-boolean v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->p:Z

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->r:Z

    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->o:Lcom/vungle/ads/internal/n2;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/n2;->d()V

    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->o:Lcom/vungle/ads/internal/n2;

    iget-object v3, v1, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object v1, v1, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    const-string v4, "reason="

    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v3, v1, v0}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/n2;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    :cond_3
    :goto_0
    invoke-super {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    const/16 p3, 0x7d1

    if-ne p1, p3, :cond_1

    iget-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-eqz p1, :cond_0

    iget-object p1, p1, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const-string p3, "onActivityResultCode="

    invoke-static {p2, p3}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    new-instance p3, Lcom/vungle/ads/internal/m2;

    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->INLINE_INSTALL_STATUS:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {p3, v0}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    const-wide/16 v0, 0x3

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p3, Lcom/vungle/ads/internal/m2;->c:Ljava/lang/Long;

    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    invoke-virtual {v0, p3, p1, p2}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public final onBackPressed()V
    .locals 3

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    return-void

    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onBackPressed()V

    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 11

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    invoke-static {}, Lcom/vungle/ads/internal/embeddedbrowser/o;->b()Lcom/vungle/ads/internal/embeddedbrowser/i;

    move-result-object p1

    const-string v1, "EmbeddedBrowser"

    if-nez p1, :cond_0

    sget-boolean p1, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p1, "no pending request, finishing"

    invoke-static {v1, p1}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    return-void

    :cond_0
    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    invoke-static {p0}, Lcom/vungle/ads/internal/embeddedbrowser/o;->a(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->d()I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/app/Activity;->setRequestedOrientation(I)V

    :try_start_0
    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->u:Lcom/vungle/ads/internal/embeddedbrowser/a;

    invoke-virtual {v0, p0}, Lcom/vungle/ads/internal/embeddedbrowser/a;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/webkit/WebView;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    iput-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    const-string v0, "VungleEmbeddedBrowserWebView"

    invoke-virtual {v2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/webkit/WebSettings;->setAllowContentAccess(Z)V

    invoke-virtual {v0, v3}, Landroid/webkit/WebSettings;->setAllowFileAccess(Z)V

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/j0;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->c()Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object v4

    invoke-direct {v0, v4, p0}, Lcom/vungle/ads/internal/embeddedbrowser/j0;-><init>(Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/i0;)V

    iput-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->c:Lcom/vungle/ads/internal/embeddedbrowser/j0;

    invoke-virtual {v2, v0}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    new-instance v0, Landroid/webkit/WebChromeClient;

    invoke-direct {v0}, Landroid/webkit/WebChromeClient;-><init>()V

    invoke-virtual {v2, v0}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    invoke-virtual {p0, v2}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Landroid/webkit/WebView;)V

    new-instance v0, LwZ;

    invoke-direct {v0, p0}, LwZ;-><init>(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V

    invoke-virtual {v2, v0}, Landroid/webkit/WebView;->setDownloadListener(Landroid/webkit/DownloadListener;)V

    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const v1, -0x60607

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    new-instance v4, Landroid/widget/LinearLayout;

    invoke-direct {v4, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v4, v3}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v5, 0x10

    invoke-virtual {v4, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    invoke-virtual {v4, v1}, Landroid/view/View;->setBackgroundColor(I)V

    const-string v1, "VungleEmbeddedBrowserNavigationBar"

    invoke-virtual {v4, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    sget v1, Lcom/vungle/ads/R$drawable;->liftoff_eb_ic_close:I

    new-instance v5, Lcom/vungle/ads/internal/embeddedbrowser/d;

    invoke-direct {v5, p0}, Lcom/vungle/ads/internal/embeddedbrowser/d;-><init>(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V

    const-string v6, "Close"

    invoke-virtual {p0, v1, v6, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(ILjava/lang/String;Lte0;)Landroid/widget/ImageView;

    move-result-object v1

    sget v5, Lcom/vungle/ads/R$drawable;->liftoff_eb_ic_back:I

    new-instance v6, Lcom/vungle/ads/internal/embeddedbrowser/b;

    invoke-direct {v6, v2}, Lcom/vungle/ads/internal/embeddedbrowser/b;-><init>(Landroid/webkit/WebView;)V

    const-string v7, "Back"

    invoke-virtual {p0, v5, v7, v6}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(ILjava/lang/String;Lte0;)Landroid/widget/ImageView;

    move-result-object v5

    iput-object v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->e:Landroid/widget/ImageView;

    sget v5, Lcom/vungle/ads/R$drawable;->liftoff_eb_ic_forward:I

    new-instance v6, Lcom/vungle/ads/internal/embeddedbrowser/c;

    invoke-direct {v6, v2}, Lcom/vungle/ads/internal/embeddedbrowser/c;-><init>(Landroid/webkit/WebView;)V

    const-string v7, "Forward"

    invoke-virtual {p0, v5, v7, v6}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(ILjava/lang/String;Lte0;)Landroid/widget/ImageView;

    move-result-object v5

    iput-object v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->f:Landroid/widget/ImageView;

    new-instance v5, Landroid/widget/TextView;

    invoke-direct {v5, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const v6, 0x800013

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setGravity(I)V

    invoke-virtual {v5}, Landroid/widget/TextView;->setSingleLine()V

    sget-object v6, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    const/4 v6, 0x2

    const/high16 v7, 0x41800000    # 16.0f

    invoke-virtual {v5, v6, v7}, Landroid/widget/TextView;->setTextSize(IF)V

    const-string v6, "sans-serif-medium"

    invoke-static {v6, v3}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v6

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    const/high16 v6, -0x1000000

    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setTextColor(I)V

    const-string v6, "VungleEmbeddedBrowserDomain"

    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iput-object v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->g:Landroid/widget/TextView;

    const/16 v5, 0x30

    invoke-virtual {p0, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v6

    invoke-virtual {p0, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v7

    invoke-virtual {v4, v1, v6, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->g:Landroid/widget/TextView;

    const-string v6, "domainLabel"

    const/4 v7, 0x0

    if-eqz v1, :cond_a

    new-instance v8, Landroid/widget/LinearLayout$LayoutParams;

    invoke-virtual {p0, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v9

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-direct {v8, v3, v9, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/4 v9, 0x4

    invoke-virtual {p0, v9}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v9

    invoke-virtual {v8, v9}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    invoke-virtual {v4, v1, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->e:Landroid/widget/ImageView;

    if-eqz v1, :cond_9

    invoke-virtual {p0, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v8

    invoke-virtual {p0, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v9

    invoke-virtual {v4, v1, v8, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->f:Landroid/widget/ImageView;

    if-eqz v1, :cond_8

    invoke-virtual {p0, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v8

    invoke-virtual {p0, v5}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v5

    invoke-virtual {v4, v1, v8, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a()Landroid/widget/LinearLayout;

    move-result-object v1

    iput-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->h:Landroid/widget/LinearLayout;

    new-instance v1, Landroid/widget/FrameLayout;

    invoke-direct {v1, p0}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    const/4 v5, -0x1

    invoke-virtual {v1, v5}, Landroid/view/View;->setBackgroundColor(I)V

    invoke-virtual {v1, v2, v5, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    iget-object v8, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->h:Landroid/widget/LinearLayout;

    if-eqz v8, :cond_7

    invoke-virtual {v1, v8, v5, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    const/16 v8, 0x32

    invoke-virtual {p0, v8}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(I)I

    move-result v8

    invoke-virtual {v0, v4, v5, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    new-instance v4, Landroid/widget/LinearLayout$LayoutParams;

    invoke-direct {v4, v5, v3, v10}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v0, v1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    invoke-virtual {p0, v0}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x21

    if-lt v1, v4, :cond_1

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->d()V

    :cond_1
    invoke-virtual {p0, v0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(Landroid/widget/LinearLayout;)V

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->f()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    :try_start_1
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    instance-of v1, v0, LiI1;

    if-eqz v1, :cond_2

    move-object v0, v7

    :cond_2
    check-cast v0, Landroid/net/Uri;

    goto :goto_1

    :cond_3
    move-object v0, v7

    :goto_1
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->g:Landroid/widget/TextView;

    if-eqz v1, :cond_6

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    const-string v0, ""

    :goto_2
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0, v3, v3}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a(ZZ)V

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->c:Lcom/vungle/ads/internal/embeddedbrowser/j0;

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->f()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/embeddedbrowser/j0;->a(Ljava/lang/String;)V

    :cond_5
    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->f()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    return-void

    :cond_6
    invoke-static {v6}, Lbz0;->d0(Ljava/lang/String;)V

    throw v7

    :cond_7
    const-string p1, "errorView"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v7

    :cond_8
    const-string p1, "forwardButton"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v7

    :cond_9
    const-string p1, "backButton"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v7

    :cond_a
    invoke-static {v6}, Lbz0;->d0(Ljava/lang/String;)V

    throw v7

    :catchall_1
    move-exception v0

    sget-boolean v2, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v2, "WebView unavailable"

    invoke-static {v1, v2, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMBEDDED_BROWSER_PRESENTATION_FAILED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->e()Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object v1

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    const-string v3, "reason=webview_unavailable"

    invoke-static {v0, v1, v2, v3}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->e()Lcom/vungle/ads/internal/embeddedbrowser/f0;

    move-result-object v0

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    const-string v2, "presentation_failed"

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->f()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->a()Lcom/vungle/ads/internal/util/u;

    move-result-object v6

    const/4 v8, 0x1

    const/16 v9, 0x10

    const/4 v3, 0x0

    const/4 v7, 0x0

    move-object v5, p0

    invoke-static/range {v3 .. v9}, Lcom/vungle/ads/internal/util/n;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;ZI)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p1}, Lcom/vungle/ads/internal/embeddedbrowser/i;->b()Lte0;

    move-result-object p1

    if-eqz p1, :cond_b

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_b
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    return-void
.end method

.method public final onDestroy()V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    const/4 v2, 0x0

    if-lt v0, v1, :cond_2

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->t:Ljava/lang/Object;

    invoke-static {v0}, LZH;->t(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, LR2;->l(Ljava/lang/Object;)Landroid/window/OnBackInvokedCallback;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-static {p0}, LZH;->i(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)Landroid/window/OnBackInvokedDispatcher;

    move-result-object v1

    invoke-static {v1, v0}, LR2;->w(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    :cond_1
    iput-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->t:Ljava/lang/Object;

    :cond_2
    invoke-static {p0}, Lcom/vungle/ads/internal/embeddedbrowser/o;->b(Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v3, v1, Landroid/view/ViewGroup;

    if-eqz v3, :cond_3

    check-cast v1, Landroid/view/ViewGroup;

    goto :goto_1

    :cond_3
    move-object v1, v2

    :goto_1
    if-eqz v1, :cond_4

    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_4
    invoke-virtual {v0}, Landroid/webkit/WebView;->destroy()V

    :cond_5
    iput-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    return-void
.end method

.method public final onPause()V
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/webkit/WebView;->onPause()V

    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    return-void
.end method

.method public final onResume()V
    .locals 4

    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/webkit/WebView;->onResume()V

    :cond_0
    iget-boolean v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->m:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_2

    :cond_1
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/webkit/WebView;->getUrl()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_2
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    invoke-static {v0}, Lcom/vungle/ads/internal/embeddedbrowser/u;->b(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_4

    iput-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->n:Ljava/lang/String;

    goto :goto_2

    :cond_4
    :goto_1
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "EmbeddedBrowser"

    const-string v1, "[close] blank page after the store, closing"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, "blank_after_store"

    iput-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->s:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->finish()V

    return-void

    :cond_5
    :goto_2
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->a:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-nez v0, :cond_6

    goto :goto_3

    :cond_6
    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->b:Landroid/webkit/WebView;

    if-eqz v2, :cond_8

    iget-boolean v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->p:Z

    if-eqz v2, :cond_7

    goto :goto_3

    :cond_7
    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->p:Z

    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;->o:Lcom/vungle/ads/internal/n2;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/n2;->e()V

    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_PRESENTED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    iget-object v3, v0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object v0, v0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    invoke-static {v2, v3, v0, v1}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    :cond_8
    :goto_3
    return-void
.end method
