.class public final LVr2$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LVr2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:LVr2;


# direct methods
.method public constructor <init>(LVr2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, LVr2$b;->a:LVr2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lorg/json/JSONObject;)V
    .locals 3

    const-string v0, "body"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v0, "id"

    invoke-static {v0, p1}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LVr2$b;->a:LVr2;

    const-string v2, "close"

    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    iput-boolean v2, v1, LVr2;->p:Z

    iget-object v1, p0, LVr2$b;->a:LVr2;

    iget-object v1, v1, LVr2;->a:LYs0;

    iget-boolean v1, v1, LYs0;->k:Z

    if-eqz v1, :cond_0

    new-instance v0, Lbt0;

    iget-object v1, p0, LVr2$b;->a:LVr2;

    iget-object v1, v1, LVr2;->f:LIm0;

    invoke-direct {v0, p1, v1}, Lbt0;-><init>(Lorg/json/JSONObject;LIm0;)V

    iget-object p1, p0, LVr2$b;->a:LVr2;

    iget-object v1, p1, LVr2;->d:LEm0;

    iget-object p1, p1, LVr2;->a:LYs0;

    check-cast v1, LRl0;

    new-instance v2, LLl0;

    invoke-direct {v2, p1, v0}, LLl0;-><init>(LYs0;Lbt0;)V

    invoke-virtual {v1, v2}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    :cond_0
    if-eqz v0, :cond_1

    new-instance v0, Lbt0;

    iget-object v1, p0, LVr2$b;->a:LVr2;

    iget-object v1, v1, LVr2;->f:LIm0;

    invoke-direct {v0, p1, v1}, Lbt0;-><init>(Lorg/json/JSONObject;LIm0;)V

    iget-object p1, p0, LVr2$b;->a:LVr2;

    iget-object v1, p1, LVr2;->d:LEm0;

    iget-object p1, p1, LVr2;->a:LYs0;

    check-cast v1, LRl0;

    new-instance v2, LKl0;

    invoke-direct {v2, p1, v0}, LKl0;-><init>(LYs0;Lbt0;)V

    invoke-virtual {v1, v2}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :cond_1
    :goto_0
    iget-object p1, p0, LVr2$b;->a:LVr2;

    iget-boolean p1, p1, LVr2;->p:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, LVr2$b;->a:LVr2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LXr2;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LXr2;-><init>(LVr2;LyF;)V

    const/4 p1, 0x0

    invoke-static {v0, p1}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    :cond_2
    return-void
.end method

.method public final b(Lorg/json/JSONObject;)V
    .locals 6

    iget-object v0, p0, LVr2$b;->a:LVr2;

    iget-boolean v0, v0, LVr2;->m:Z

    if-eqz v0, :cond_0

    goto/16 :goto_4

    :cond_0
    const-string v0, "displayLocation"

    sget-object v1, LVr2$c;->FULL_SCREEN:LVr2$c;

    :try_start_0
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, ""

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "FULL_SCREEN"

    invoke-virtual {p1, v0, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "optString(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v2

    const-string v3, "getDefault(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "toUpperCase(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LVr2$c;->valueOf(Ljava/lang/String;)LVr2$c;

    move-result-object v1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_1
    :goto_0
    sget-object v0, LVr2$c;->FULL_SCREEN:LVr2$c;

    const/4 v2, -0x1

    if-ne v1, v0, :cond_2

    goto :goto_1

    :cond_2
    :try_start_1
    iget-object v0, p0, LVr2$b;->a:LVr2;

    iget-object v3, v0, LVr2;->b:Landroid/app/Activity;

    const-string v4, "pageMetaData"

    invoke-virtual {p1, v4}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v4

    const-string v5, "getJSONObject(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v3, v4}, LVr2;->f(Landroid/app/Activity;Lorg/json/JSONObject;)I

    move-result v2
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :goto_1
    :try_start_2
    const-string v0, "dragToDismissDisabled"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    move-result p1
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    const/4 p1, 0x0

    :goto_2
    iget-object v0, p0, LVr2$b;->a:LVr2;

    iget-object v3, v0, LVr2;->c:Lct0;

    iput-object v1, v3, Lct0;->e:LVr2$c;

    iput v2, v3, Lct0;->g:I

    iget-object v1, v0, LVr2;->l:Ljava/lang/Object;

    monitor-enter v1

    :try_start_3
    iget-boolean v2, v0, LVr2;->m:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v2, :cond_3

    monitor-exit v1

    goto :goto_4

    :cond_3
    :try_start_4
    iget-object v2, v0, LVr2;->h:LLc1;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-nez v2, :cond_4

    monitor-exit v1

    goto :goto_4

    :cond_4
    :try_start_5
    iget-object v3, v0, LVr2;->c:Lct0;

    iget v3, v3, Lct0;->g:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v0, LVr2;->k:Ljava/lang/Integer;

    sget-object v3, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    iget-object v4, v0, LVr2;->e:LWl0;

    check-cast v4, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v4, v4, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v5, "com.onesignal.inAppMessageHideGrayOverlay"

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, v5}, Lcom/onesignal/common/AndroidUtils;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    new-instance v4, Lst0;

    iget-object v5, v0, LVr2;->c:Lct0;

    invoke-direct {v4, v2, v5, p1, v3}, Lst0;-><init>(Landroid/webkit/WebView;Lct0;ZZ)V

    iput-object v4, v0, LVr2;->i:Lst0;

    new-instance p1, LZr2;

    invoke-direct {p1, v0, v0}, LZr2;-><init>(LVr2;LVr2;)V

    iput-object p1, v4, Lst0;->s:LZr2;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    monitor-exit v1

    iget-object p1, v0, LVr2;->e:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1, v0}, Lcom/onesignal/core/internal/application/impl/a;->a(LTl0;)V

    iget-object p1, v0, LVr2;->l:Ljava/lang/Object;

    monitor-enter p1

    :try_start_6
    iget-boolean v1, v0, LVr2;->m:Z

    if-eqz v1, :cond_5

    iget-object v1, v0, LVr2;->e:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v1, v0}, Lcom/onesignal/core/internal/application/impl/a;->f(LTl0;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_5
    :goto_3
    monitor-exit p1

    :goto_4
    return-void

    :goto_5
    monitor-exit p1

    throw v0

    :catchall_1
    move-exception p1

    monitor-exit v1

    throw p1
.end method

.method public final postMessage(Ljava/lang/String;)V
    .locals 3
    .annotation runtime Landroid/webkit/JavascriptInterface;
    .end annotation

    const-string v0, "OSJavaScriptInterface:postMessage: "

    const-string v1, "message"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "type"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v1, "action_taken"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, LVr2$b;->a:LVr2;

    iget-object p1, p1, LVr2;->i:Lst0;

    if-eqz p1, :cond_2

    iget-boolean p1, p1, Lst0;->p:Z

    if-nez p1, :cond_2

    invoke-virtual {p0, v0}, LVr2$b;->a(Lorg/json/JSONObject;)V

    return-void

    :catch_0
    move-exception p1

    goto :goto_1

    :sswitch_1
    const-string v1, "rendering_complete"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {p0, v0}, LVr2$b;->b(Lorg/json/JSONObject;)V

    return-void

    :sswitch_2
    const-string v0, "resize"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    return-void

    :sswitch_3
    const-string v1, "page_change"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    new-instance p1, Lht0;

    invoke-direct {p1, v0}, Lht0;-><init>(Lorg/json/JSONObject;)V

    iget-object v0, p0, LVr2$b;->a:LVr2;

    iget-object v1, v0, LVr2;->d:LEm0;

    iget-object v0, v0, LVr2;->a:LYs0;

    check-cast v1, LRl0;

    new-instance v2, LMl0;

    invoke-direct {v2, v0, p1}, LMl0;-><init>(LYs0;Lht0;)V

    invoke-virtual {v1, v2}, LF20;->a(Lkotlin/jvm/functions/Function1;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    :goto_0
    return-void

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    return-void

    :sswitch_data_0
    .sparse-switch
        -0x587780a0 -> :sswitch_3
        -0x37b2634c -> :sswitch_2
        0x290198c -> :sswitch_1
        0x6e563d7e -> :sswitch_0
    .end sparse-switch
.end method
