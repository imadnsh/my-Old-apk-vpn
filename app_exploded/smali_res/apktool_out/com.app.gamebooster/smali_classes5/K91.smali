.class public final LK91;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lvn0;


# instance fields
.field public final a:Lym0;


# direct methods
.method public constructor <init>(Lym0;)V
    .locals 1

    const-string v0, "_httpClient"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LK91;->a:Lym0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p5, LI91;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, LI91;

    iget v1, v0, LI91;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LI91;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LI91;

    invoke-direct {v0, p0, p5}, LI91;-><init>(LK91;LyF;)V

    :goto_0
    iget-object p5, v0, LI91;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LI91;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p5, Lorg/json/JSONObject;

    invoke-direct {p5}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "app_id"

    invoke-virtual {p5, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "player_id"

    invoke-virtual {p5, p1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "opened"

    invoke-virtual {p5, p1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string p1, "device_type"

    invoke-virtual {p4}, Llm0;->a()I

    move-result p3

    invoke-virtual {p5, p1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string p1, "notifications/"

    invoke-static {p1, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput v3, v0, LI91;->h:I

    iget-object p2, p0, LK91;->a:Lym0;

    invoke-static {p2, p1, p5, v0}, LFB1;->v0(Lym0;Ljava/lang/String;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p5

    if-ne p5, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p5, LBl0;

    invoke-virtual {p5}, LBl0;->a()Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_4
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget p2, p5, LBl0;->a:I

    iget-object p3, p5, LBl0;->b:Ljava/lang/String;

    iget-object p4, p5, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, p2, p3, p4}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p5, LJ91;

    if-eqz v0, :cond_0

    move-object v0, p5

    check-cast v0, LJ91;

    iget v1, v0, LJ91;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LJ91;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LJ91;

    invoke-direct {v0, p0, p5}, LJ91;-><init>(LK91;LyF;)V

    :goto_0
    iget-object p5, v0, LJ91;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LJ91;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p5}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p5, Lorg/json/JSONObject;

    invoke-direct {p5}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "app_id"

    invoke-virtual {p5, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    const-string p5, "player_id"

    invoke-virtual {p1, p5, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    const-string p3, "device_type"

    invoke-virtual {p4}, Llm0;->a()I

    move-result p4

    invoke-virtual {p1, p3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object p1

    const-string p3, "put(...)"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "notifications/"

    const-string p4, "/report_received"

    invoke-static {p3, p2, p4}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iput v3, v0, LJ91;->h:I

    iget-object p3, p0, LK91;->a:Lym0;

    invoke-static {p3, p2, p1, v0}, LFB1;->v0(Lym0;Ljava/lang/String;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p5

    if-ne p5, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p5, LBl0;

    invoke-virtual {p5}, LBl0;->a()Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_4
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget p2, p5, LBl0;->a:I

    iget-object p3, p5, LBl0;->b:Ljava/lang/String;

    iget-object p4, p5, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, p2, p3, p4}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method
