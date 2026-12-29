.class public final Lbb1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJn0;


# instance fields
.field public final a:LFn0;


# direct methods
.method public constructor <init>(LFn0;)V
    .locals 1

    const-string v0, "_lifecycleService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbb1;->a:LFn0;

    return-void
.end method


# virtual methods
.method public final a(Landroid/app/Activity;Landroid/content/Intent;LUa1;)Ljava/lang/Object;
    .locals 3

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    sget-object v0, Lca1;->a:Lca1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    invoke-static {v0}, Lca1;->b(Landroid/os/Bundle;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 p2, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p2

    sget-object v0, LNz0;->a:LNz0;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, LNz0;->a(Landroid/os/Bundle;)Lorg/json/JSONObject;

    move-result-object p2

    const-string v0, "actionId"

    :try_start_0
    sget-object v1, Lta1;->a:Lta1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lorg/json/JSONObject;

    const-string v2, "custom"

    invoke-virtual {p2, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_0
    if-nez p2, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p0, p1, p2, p3}, Lbb1;->b(Landroid/app/Activity;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_4

    return-object p1

    :cond_4
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(Landroid/app/Activity;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p3, Lab1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lab1;

    iget v1, v0, Lab1;->k:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lab1;->k:I

    goto :goto_0

    :cond_0
    new-instance v0, Lab1;

    invoke-direct {v0, p0, p3}, Lab1;-><init>(Lbb1;LyF;)V

    :goto_0
    iget-object p3, v0, Lab1;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lab1;->k:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    return-object v3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object p2, v0, Lab1;->h:Lorg/json/JSONObject;

    iget-object p1, v0, Lab1;->g:Landroid/app/Activity;

    iget-object v2, v0, Lab1;->f:Lbb1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, Lab1;->f:Lbb1;

    iput-object p1, v0, Lab1;->g:Landroid/app/Activity;

    iput-object p2, v0, Lab1;->h:Lorg/json/JSONObject;

    iput v5, v0, Lab1;->k:I

    iget-object p3, p0, Lbb1;->a:LFn0;

    check-cast p3, Lva1;

    invoke-virtual {p3, p1, p2, v0}, Lva1;->b(Landroid/app/Activity;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    goto :goto_2

    :cond_4
    move-object v2, p0

    :goto_1
    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-nez p3, :cond_5

    goto :goto_3

    :cond_5
    iget-object p3, v2, Lbb1;->a:LFn0;

    sget-object v2, LNz0;->a:LNz0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lorg/json/JSONArray;

    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {v2, p2}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object p2

    const-string v2, "put(...)"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x0

    iput-object v2, v0, Lab1;->f:Lbb1;

    iput-object v2, v0, Lab1;->g:Landroid/app/Activity;

    iput-object v2, v0, Lab1;->h:Lorg/json/JSONObject;

    iput v4, v0, Lab1;->k:I

    check-cast p3, Lva1;

    invoke-virtual {p3, p1, p2, v0}, Lva1;->d(Landroid/app/Activity;Lorg/json/JSONArray;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    :goto_2
    return-object v1

    :cond_6
    :goto_3
    return-object v3
.end method
