.class public final Lkt0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lam0;


# instance fields
.field public final a:LCm0;

.field public final b:LWl0;

.field public final c:LBn0;

.field public final d:Lun0;

.field public final e:LFn0;

.field public final f:Lsu0;

.field public final g:Lkp0;


# direct methods
.method public constructor <init>(LCm0;LWl0;LBn0;Lun0;LFn0;Lsu0;Lkp0;)V
    .locals 1

    const-string v0, "_iamDisplayer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_applicationService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationDisplayer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationActivityOpener"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationLifeCycle"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_state"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lkt0;->a:LCm0;

    iput-object p2, p0, Lkt0;->b:LWl0;

    iput-object p3, p0, Lkt0;->c:LBn0;

    iput-object p4, p0, Lkt0;->d:Lun0;

    iput-object p5, p0, Lkt0;->e:LFn0;

    iput-object p6, p0, Lkt0;->f:Lsu0;

    iput-object p7, p0, Lkt0;->g:Lkp0;

    return-void
.end method

.method public static c(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 2

    :try_start_0
    sget-object v0, Lta1;->a:Lta1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "jsonObject"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lorg/json/JSONObject;

    const-string v1, "custom"

    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    const-string p0, "a"

    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p0

    if-eqz p0, :cond_1

    const-string v0, "os_in_app_message_preview_id"

    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :catch_0
    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final a(Landroid/app/Activity;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p3, Lit0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lit0;

    iget v1, v0, Lit0;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lit0;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lit0;

    invoke-direct {v0, p0, p3}, Lit0;-><init>(Lkt0;LyF;)V

    :goto_0
    iget-object p3, v0, Lit0;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lit0;->j:I

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Lit0;->f:Lkt0;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Lit0;->g:Ljava/lang/String;

    iget-object p2, v0, Lit0;->f:Lkt0;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    move-object p3, p1

    move-object p1, p2

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p2}, Lkt0;->c(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object p3

    if-nez p3, :cond_4

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_4
    new-instance v2, Lorg/json/JSONArray;

    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v2, p2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object p2

    const-string v2, "put(...)"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p0, v0, Lit0;->f:Lkt0;

    iput-object p3, v0, Lit0;->g:Ljava/lang/String;

    iput v5, v0, Lit0;->j:I

    iget-object v2, p0, Lkt0;->d:Lun0;

    check-cast v2, Lva1;

    invoke-virtual {v2, p1, p2, v0}, Lva1;->e(Landroid/app/Activity;Lorg/json/JSONArray;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    goto :goto_2

    :cond_5
    move-object p1, p0

    :goto_1
    iget-object p2, p1, Lkt0;->f:Lsu0;

    iput-object p3, p2, Lsu0;->b:Ljava/lang/String;

    iget-object p2, p1, Lkt0;->a:LCm0;

    iput-object p1, v0, Lit0;->f:Lkt0;

    iput-object v3, v0, Lit0;->g:Ljava/lang/String;

    iput v4, v0, Lit0;->j:I

    check-cast p2, LPs0;

    invoke-virtual {p2, p3, v0}, LPs0;->c(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    :goto_3
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_7

    iget-object p1, p1, Lkt0;->f:Lsu0;

    iput-object v3, p1, Lsu0;->b:Ljava/lang/String;

    :cond_7
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public final b(Lorg/json/JSONObject;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, Ljt0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Ljt0;

    iget v1, v0, Ljt0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Ljt0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Ljt0;

    invoke-direct {v0, p0, p2}, Ljt0;-><init>(Lkt0;LyF;)V

    :goto_0
    iget-object p2, v0, Ljt0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Ljt0;->i:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p1, v0, Ljt0;->f:Lkt0;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {p1}, Lkt0;->c(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_4

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_4
    iget-object v2, p0, Lkt0;->b:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v2}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v2

    if-eqz v2, :cond_6

    iget-object p1, p0, Lkt0;->f:Lsu0;

    iput-object p2, p1, Lsu0;->b:Ljava/lang/String;

    iput-object p0, v0, Ljt0;->f:Lkt0;

    iput v4, v0, Ljt0;->i:I

    iget-object p1, p0, Lkt0;->a:LCm0;

    check-cast p1, LPs0;

    invoke-virtual {p1, p2, v0}, LPs0;->c(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    goto :goto_2

    :cond_5
    move-object p1, p0

    :goto_1
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-nez p2, :cond_7

    iget-object p1, p1, Lkt0;->f:Lsu0;

    const/4 p2, 0x0

    iput-object p2, p1, Lsu0;->b:Ljava/lang/String;

    goto :goto_3

    :cond_6
    new-instance p2, Lda1;

    iget-object v2, p0, Lkt0;->g:Lkp0;

    invoke-direct {p2, p1, v2}, Lda1;-><init>(Lorg/json/JSONObject;Lkp0;)V

    iput v3, v0, Ljt0;->i:I

    iget-object p1, p0, Lkt0;->c:LBn0;

    check-cast p1, Lba1;

    sget-object v2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-virtual {v3}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v3

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    invoke-virtual {p1, p2, v0}, Lba1;->g(Lda1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_2
    return-object v1

    :cond_7
    :goto_3
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1

    :cond_8
    new-instance p1, Lcom/onesignal/common/exceptions/MainThreadException;

    const-string p2, "Process for showing a notification should never been done on Main Thread!"

    invoke-direct {p1, p2}, Lcom/onesignal/common/exceptions/MainThreadException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final e()V
    .locals 1

    iget-object v0, p0, Lkt0;->e:LFn0;

    check-cast v0, Lva1;

    iget-object v0, v0, Lva1;->j:Ltt;

    iput-object p0, v0, Ltt;->a:Lkt0;

    return-void
.end method
