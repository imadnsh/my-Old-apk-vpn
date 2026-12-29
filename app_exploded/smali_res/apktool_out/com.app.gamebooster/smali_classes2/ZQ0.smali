.class public final LZQ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lbn0;
.implements Lep0;


# instance fields
.field public final a:LWl0;

.field public final b:LZm0;

.field public final c:Lan0;

.field public final d:LcR0;

.field public final e:LCo0;

.field public f:Z


# direct methods
.method public constructor <init>(LWl0;LZm0;Lan0;LcR0;LCo0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_capturer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_locationController"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_locationPermissionController"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_prefs"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZQ0;->a:LWl0;

    iput-object p2, p0, LZQ0;->b:LZm0;

    iput-object p3, p0, LZQ0;->c:Lan0;

    iput-object p4, p0, LZQ0;->d:LcR0;

    iput-object p5, p0, LZQ0;->e:LCo0;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    check-cast p5, Llr1;

    const-string p2, "OneSignal"

    const-string p3, "OS_LOCATION_SHARED"

    invoke-virtual {p5, p2, p3, p1}, Llr1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, LZQ0;->f:Z

    return-void
.end method

.method public static final d(LZQ0;LAF;)Ljava/lang/Object;
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, LYQ0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LYQ0;

    iget v1, v0, LYQ0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LYQ0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LYQ0;

    invoke-direct {v0, p0, p1}, LYQ0;-><init>(LZQ0;LyF;)V

    :goto_0
    iget-object p1, v0, LYQ0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LYQ0;->h:I

    const/4 v3, 0x0

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v5, :cond_1

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, p0, LZQ0;->f:Z

    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    const-string p1, "LocationManager.startGetLocation()"

    invoke-static {p1, v3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    :try_start_1
    iget-object p0, p0, LZQ0;->c:Lan0;

    iput v5, v0, LYQ0;->h:I

    invoke-interface {p0, v0}, Lan0;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-nez p0, :cond_5

    const-string p0, "LocationManager.startGetLocation: not possible, no location dependency found"

    invoke-static {p0, v3}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_5
    :goto_2
    return-object v4

    :goto_3
    const-string p1, "LocationManager.startGetLocation: Location permission exists but there was an error initializing: "

    invoke-static {p1, p0}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v4
.end method


# virtual methods
.method public final a(Z)V
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LocationManager.setIsShared(value: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v2, p0, LZQ0;->e:LCo0;

    check-cast v2, Llr1;

    const-string v3, "OneSignal"

    const-string v4, "OS_LOCATION_SHARED"

    invoke-virtual {v2, v0, v3, v4}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    iput-boolean p1, p0, LZQ0;->f:Z

    if-eqz p1, :cond_0

    new-instance p1, LUQ0;

    invoke-direct {p1, p0, v1}, LUQ0;-><init>(LZQ0;LyF;)V

    const/4 v0, 0x1

    invoke-static {p1, v0}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :cond_0
    return-void
.end method

.method public final b(LyF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p1, LVQ0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LVQ0;

    iget v1, v0, LVQ0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LVQ0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LVQ0;

    invoke-direct {v0, p0, p1}, LVQ0;-><init>(LZQ0;LyF;)V

    :goto_0
    iget-object p1, v0, LVQ0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LVQ0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, LVQ0;->f:LTE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LfS0;->DEBUG:LfS0;

    const-string v2, "LocationManager.requestPermission()"

    invoke-static {p1, v2}, LPS0;->d(LfS0;Ljava/lang/String;)V

    new-instance p1, LTE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sget-object v2, LlV0;->a:Lqj0;

    new-instance v4, LWQ0;

    const/4 v5, 0x0

    invoke-direct {v4, p0, p1, v5}, LWQ0;-><init>(LZQ0;LTE1;LyF;)V

    iput-object p1, v0, LVQ0;->f:LTE1;

    iput v3, v0, LVQ0;->i:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p1

    :goto_1
    iget-boolean p1, v0, LTE1;->a:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final c()Z
    .locals 1

    iget-boolean v0, p0, LZQ0;->f:Z

    return v0
.end method

.method public final start()V
    .locals 2

    iget-object v0, p0, LZQ0;->d:LcR0;

    iget-object v0, v0, LcR0;->d:LF20;

    invoke-virtual {v0, p0}, LF20;->i(Ljava/lang/Object;)V

    sget-object v0, LnR0;->a:LnR0;

    iget-object v1, p0, LZQ0;->a:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v1, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v1, v0}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {v1, v0}, LeM;->n(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    new-instance v0, LXQ0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LXQ0;-><init>(LZQ0;LyF;)V

    const/4 v1, 0x1

    invoke-static {v0, v1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method
