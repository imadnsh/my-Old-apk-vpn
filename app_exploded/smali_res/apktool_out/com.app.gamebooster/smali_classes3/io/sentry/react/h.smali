.class public final Lio/sentry/react/h;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final h:Lio/sentry/android/core/T;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final b:Lio/sentry/android/core/A0;

.field public final c:Lio/sentry/android/core/T;

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lio/sentry/android/core/T;

    const-string v1, "RNSentryOnDrawReporterView"

    invoke-direct {v0, v1}, Lio/sentry/android/core/T;-><init>(Ljava/lang/Object;)V

    sput-object v0, Lio/sentry/react/h;->h:Lio/sentry/android/core/T;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lio/sentry/android/core/T;)V
    .locals 1

    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance v0, Lio/sentry/android/core/A0;

    invoke-direct {v0}, Lio/sentry/android/core/A0;-><init>()V

    iput-object v0, p0, Lio/sentry/react/h;->b:Lio/sentry/android/core/A0;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/react/h;->d:Z

    iput-boolean v0, p0, Lio/sentry/react/h;->e:Z

    iput-boolean v0, p0, Lio/sentry/react/h;->f:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/react/h;->g:Ljava/lang/String;

    iput-object p1, p0, Lio/sentry/react/h;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    iput-object p2, p0, Lio/sentry/react/h;->c:Lio/sentry/android/core/T;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    iget-object v0, p0, Lio/sentry/react/h;->g:Ljava/lang/String;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, Lio/sentry/react/h;->f:Z

    sget-object v1, Lio/sentry/react/h;->h:Lio/sentry/android/core/T;

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "[TimeToDisplay] Already recorded time to display for spanId: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v4, p0, Lio/sentry/react/h;->g:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3, v2}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_1
    iget-boolean v0, p0, Lio/sentry/react/h;->d:Z

    if-eqz v0, :cond_2

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "[TimeToDisplay] Register initial display event emitter."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3, v4}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    iget-boolean v0, p0, Lio/sentry/react/h;->e:Z

    if-eqz v0, :cond_7

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "[TimeToDisplay] Register full display event emitter."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3, v4}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    iget-object v0, p0, Lio/sentry/react/h;->c:Lio/sentry/android/core/T;

    if-nez v0, :cond_3

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "[TimeToDisplay] Won\'t emit next frame drawn event, buildInfo is null."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3, v2}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_3
    iget-object v3, p0, Lio/sentry/react/h;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    if-nez v3, :cond_4

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "[TimeToDisplay] Won\'t emit next frame drawn event, reactContext is null."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3, v2}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_4
    invoke-virtual {v3}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v3

    if-eqz v3, :cond_5

    goto :goto_1

    :cond_5
    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "[RNSentryActivityUtils] Given ReactApplicationContext has no activity attached, using CurrentActivityHolder as a fallback."

    new-array v5, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v3, v4, v5}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v3, Lio/sentry/android/core/T;->b:Lio/sentry/android/core/T;

    invoke-virtual {v3}, Lio/sentry/android/core/T;->a()Landroid/app/Activity;

    move-result-object v3

    :goto_1
    if-nez v3, :cond_6

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "[TimeToDisplay] Won\'t emit next frame drawn event, activity is null."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3, v2}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_6
    const/4 v1, 0x1

    iput-boolean v1, p0, Lio/sentry/react/h;->f:Z

    new-instance v1, Lio/sentry/android/core/t;

    const/16 v2, 0x11

    invoke-direct {v1, p0, v2}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    invoke-static {v3, v1, v0}, Lio/sentry/android/core/internal/util/h;->a(Landroid/app/Activity;Ljava/lang/Runnable;Lio/sentry/android/core/T;)V

    return-void

    :cond_7
    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "[TimeToDisplay] Not ready, missing displayType prop."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v3, v2}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1, "me"    # Landroid/view/MotionEvent;

    const-string v0, "io.sentry"

    invoke-static {v0, p0, p1}, Lcom/safedk/android/analytics/brandsafety/DetectTouchUtils;->viewOnTouch(Ljava/lang/String;Landroid/view/View;Landroid/view/MotionEvent;)V

    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method protected onMeasure(II)V
    .locals 1
    .param p1, "widthMeasureSpec"    # I
    .param p2, "heightMeasureSpec"    # I

    const-string v0, "io.sentry"

    const/4 v0, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0, v0}, Lio/sentry/react/h;->setMeasuredDimension(II)V

    return-void

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    return-void
.end method

.method public setFullDisplay(Z)V
    .locals 1

    iget-boolean v0, p0, Lio/sentry/react/h;->e:Z

    if-eq p1, v0, :cond_0

    iput-boolean p1, p0, Lio/sentry/react/h;->e:Z

    invoke-virtual {p0}, Lio/sentry/react/h;->a()V

    :cond_0
    return-void
.end method

.method public setInitialDisplay(Z)V
    .locals 1

    iget-boolean v0, p0, Lio/sentry/react/h;->d:Z

    if-eq p1, v0, :cond_0

    iput-boolean p1, p0, Lio/sentry/react/h;->d:Z

    invoke-virtual {p0}, Lio/sentry/react/h;->a()V

    :cond_0
    return-void
.end method

.method public setParentSpanId(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/react/h;->g:Ljava/lang/String;

    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, Lio/sentry/react/h;->g:Ljava/lang/String;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lio/sentry/react/h;->f:Z

    invoke-virtual {p0}, Lio/sentry/react/h;->a()V

    :cond_0
    return-void
.end method
