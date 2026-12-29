.class public final Lcom/vungle/ads/internal/embeddedbrowser/k;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

.field public final synthetic c:Lcom/vungle/ads/internal/util/u;

.field public final synthetic d:Lcom/vungle/ads/internal/embeddedbrowser/x;

.field public final synthetic e:Landroid/content/Context;

.field public final synthetic f:Lte0;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/Object;Ljava/lang/String;Lte0;)V
    .locals 0

    iput-object p6, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iput-object p4, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->c:Lcom/vungle/ads/internal/util/u;

    iput-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->d:Lcom/vungle/ads/internal/embeddedbrowser/x;

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->e:Landroid/content/Context;

    iput-object p7, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->f:Lte0;

    iput-object p5, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->g:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final a(I)V
    .locals 1

    .line 52
    sget v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->f:I

    if-ne p0, v0, :cond_1

    sget-object p0, Lcom/vungle/ads/internal/embeddedbrowser/o;->c:Lcom/vungle/ads/internal/embeddedbrowser/i;

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    .line 53
    sput-object p0, Lcom/vungle/ads/internal/embeddedbrowser/o;->c:Lcom/vungle/ads/internal/embeddedbrowser/i;

    .line 54
    sput-object p0, Lcom/vungle/ads/internal/embeddedbrowser/o;->e:Ljava/lang/ref/WeakReference;

    const/4 p0, 0x0

    .line 55
    sput-boolean p0, Lcom/vungle/ads/internal/embeddedbrowser/o;->g:Z

    .line 56
    sget-boolean p0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p0, "EmbeddedBrowser"

    const-string v0, "embedded browser did not start within 5000ms, state reset"

    invoke-static {p0, v0}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_0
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
.method public final a()Ljava/lang/Boolean;
    .locals 12

    .line 1
    const-string v0, "[launch] embedded browser started url="

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->a:Ljava/lang/String;

    invoke-static {v1}, Lcom/vungle/ads/internal/embeddedbrowser/u;->e(Ljava/lang/String;)I

    move-result v1

    const-string v2, "EmbeddedBrowser"

    if-eqz v1, :cond_0

    .line 2
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    .line 3
    const-string v0, "[launch] landing url rejected ("

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 4
    invoke-static {v1}, Lcom/vungle/ads/internal/embeddedbrowser/t;->a(I)Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "), original click behavior: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->a:Ljava/lang/String;

    invoke-static {v3}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMBEDDED_BROWSER_INVALID_LANDING_URL:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object v3, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->c:Lcom/vungle/ads/internal/util/u;

    .line 7
    const-string v4, "reason="

    invoke-static {v4}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    .line 8
    invoke-static {v1}, Lcom/vungle/ads/internal/embeddedbrowser/t;->a(I)Ljava/lang/String;

    move-result-object v1

    .line 9
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 10
    invoke-static {v0, v2, v3, v1}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->c:Lcom/vungle/ads/internal/util/u;

    .line 12
    const-string v2, "invalid_landing_url"

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 13
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    .line 14
    :cond_0
    sget-object v1, Lcom/vungle/ads/internal/embeddedbrowser/o;->a:Lcom/vungle/ads/internal/embeddedbrowser/o;

    .line 15
    sget-boolean v1, Lcom/vungle/ads/internal/embeddedbrowser/o;->g:Z

    if-eqz v1, :cond_1

    .line 16
    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "browser already active, duplicate click consumed"

    invoke-static {v2, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 17
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    .line 18
    :cond_1
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->d:Lcom/vungle/ads/internal/embeddedbrowser/x;

    iget-object v3, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object v4, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->c:Lcom/vungle/ads/internal/util/u;

    invoke-static {v1, v3, v4}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;)V

    .line 19
    new-instance v5, Lcom/vungle/ads/internal/embeddedbrowser/i;

    .line 20
    iget-object v6, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->a:Ljava/lang/String;

    if-eqz v6, :cond_7

    .line 21
    iget-object v7, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->d:Lcom/vungle/ads/internal/embeddedbrowser/x;

    .line 22
    iget-object v8, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->c:Lcom/vungle/ads/internal/util/u;

    .line 23
    iget-object v9, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    .line 24
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->e:Landroid/content/Context;

    instance-of v3, v1, Landroid/app/Activity;

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    check-cast v1, Landroid/app/Activity;

    goto :goto_0

    :cond_2
    move-object v1, v4

    :goto_0
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroid/app/Activity;->getRequestedOrientation()I

    move-result v1

    :goto_1
    move v10, v1

    goto :goto_2

    :cond_3
    const/4 v1, -0x1

    goto :goto_1

    .line 25
    :goto_2
    iget-object v11, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->f:Lte0;

    .line 26
    invoke-direct/range {v5 .. v11}, Lcom/vungle/ads/internal/embeddedbrowser/i;-><init>(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/embeddedbrowser/f0;ILte0;)V

    .line 27
    sput-object v5, Lcom/vungle/ads/internal/embeddedbrowser/o;->c:Lcom/vungle/ads/internal/embeddedbrowser/i;

    const/4 v1, 0x1

    .line 28
    sput-boolean v1, Lcom/vungle/ads/internal/embeddedbrowser/o;->g:Z

    .line 29
    iget-object v3, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->g:Ljava/lang/Object;

    if-eqz v3, :cond_4

    new-instance v5, Ljava/lang/ref/WeakReference;

    invoke-direct {v5, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    goto :goto_3

    :cond_4
    move-object v5, v4

    .line 30
    :goto_3
    sput-object v5, Lcom/vungle/ads/internal/embeddedbrowser/o;->e:Ljava/lang/ref/WeakReference;

    .line 31
    new-instance v3, Landroid/content/Intent;

    iget-object v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->e:Landroid/content/Context;

    const-class v6, Lcom/vungle/ads/internal/embeddedbrowser/EmbeddedBrowserActivity;

    invoke-direct {v3, v5, v6}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->e:Landroid/content/Context;

    .line 32
    instance-of v5, v5, Landroid/app/Activity;

    if-nez v5, :cond_5

    const/high16 v5, 0x10000000

    invoke-virtual {v3, v5}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    :cond_5
    const/4 v5, 0x0

    .line 33
    :try_start_0
    iget-object v6, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->e:Landroid/content/Context;

    invoke-static {v6, v3}, Lcom/vungle/ads/internal/embeddedbrowser/k;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    .line 34
    sget-boolean v3, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->a:Ljava/lang/String;

    invoke-static {v0}, Lcom/vungle/ads/internal/embeddedbrowser/u;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " hasIiUrl="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->d:Lcom/vungle/ads/internal/embeddedbrowser/x;

    .line 35
    iget-object v0, v0, Lcom/vungle/ads/internal/embeddedbrowser/x;->b:Ljava/lang/String;

    if-eqz v0, :cond_6

    move v0, v1

    goto :goto_4

    :cond_6
    move v0, v5

    .line 36
    :goto_4
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    sget v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->f:I

    add-int/2addr v0, v1

    .line 38
    sput v0, Lcom/vungle/ads/internal/embeddedbrowser/o;->f:I

    .line 39
    invoke-static {}, Lcom/vungle/ads/internal/embeddedbrowser/o;->a()Landroid/os/Handler;

    move-result-object v3

    new-instance v6, LeA2;

    invoke-direct {v6, v0}, LeA2;-><init>(I)V

    const-wide/16 v7, 0x1388

    invoke-virtual {v3, v6, v7, v8}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v0

    .line 40
    sput-object v4, Lcom/vungle/ads/internal/embeddedbrowser/o;->c:Lcom/vungle/ads/internal/embeddedbrowser/i;

    .line 41
    sput-boolean v5, Lcom/vungle/ads/internal/embeddedbrowser/o;->g:Z

    .line 42
    sput-object v4, Lcom/vungle/ads/internal/embeddedbrowser/o;->e:Ljava/lang/ref/WeakReference;

    .line 43
    sget-boolean v1, Lcom/vungle/ads/internal/util/w;->a:Z

    .line 44
    const-string v1, "embedded browser could not be presented: "

    invoke-static {v1}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/vungle/ads/internal/util/v;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMBEDDED_BROWSER_PRESENTATION_FAILED:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->c:Lcom/vungle/ads/internal/util/u;

    .line 47
    const-string v3, "reason=unavailable_context"

    invoke-static {v0, v1, v2, v3}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 48
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->b:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/k;->c:Lcom/vungle/ads/internal/util/u;

    .line 49
    const-string v2, "presentation_failed"

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    move v1, v5

    .line 50
    :goto_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    .line 51
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/k;->a()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
