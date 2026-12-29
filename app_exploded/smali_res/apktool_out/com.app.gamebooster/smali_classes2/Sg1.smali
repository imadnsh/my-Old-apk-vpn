.class public final LSg1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZn0;


# instance fields
.field public final a:Lym0;


# direct methods
.method public constructor <init>(Lym0;)V
    .locals 1

    const-string v0, "_http"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSg1;->a:Lym0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;LPg1;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p7, LRg1;

    if-eqz v0, :cond_0

    move-object v0, p7

    check-cast v0, LRg1;

    iget v1, v0, LRg1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LRg1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, LRg1;

    invoke-direct {v0, p0, p7}, LRg1;-><init>(LSg1;LyF;)V

    :goto_0
    iget-object p7, v0, LRg1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LRg1;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p7}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p7}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p7, Lorg/json/JSONObject;

    invoke-direct {p7}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "app_id"

    invoke-virtual {p7, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    const-string p7, "onesignal_id"

    invoke-virtual {p1, p7, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2}, Lorg/json/JSONObject;-><init>()V

    const-string p7, "id"

    invoke-virtual {p2, p7, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p2

    const-string p3, "type"

    invoke-virtual {p2, p3, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p2

    const-string p3, "subscription"

    invoke-virtual {p1, p3, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p5, :cond_3

    const-string p2, "direct"

    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    invoke-virtual {p1, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_3
    iget-object p2, p6, LPg1;->b:Lorg/json/JSONArray;

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Lorg/json/JSONArray;->length()I

    move-result p2

    if-lez p2, :cond_4

    const-string p2, "notification_ids"

    iget-object p3, p6, LPg1;->b:Lorg/json/JSONArray;

    invoke-virtual {p1, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_4
    iget-object p2, p6, LPg1;->c:Ljava/lang/String;

    invoke-virtual {p1, p7, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    iget p2, p6, LPg1;->f:F

    const/4 p3, 0x0

    cmpl-float p3, p2, p3

    if-lez p3, :cond_5

    new-instance p3, Ljava/lang/Float;

    invoke-direct {p3, p2}, Ljava/lang/Float;-><init>(F)V

    const-string p2, "weight"

    invoke-virtual {p1, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_5
    iget-wide p2, p6, LPg1;->d:J

    const-wide/16 p4, 0x0

    cmp-long p7, p2, p4

    if-lez p7, :cond_6

    const-string p7, "timestamp"

    invoke-virtual {p1, p7, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    :cond_6
    iget-wide p2, p6, LPg1;->e:J

    cmp-long p4, p2, p4

    if-lez p4, :cond_7

    const-string p4, "session_time"

    invoke-virtual {p1, p4, p2, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    :cond_7
    iput v3, v0, LRg1;->h:I

    iget-object p2, p0, LSg1;->a:Lym0;

    const-string p3, "outcomes/measure"

    invoke-static {p2, p3, p1, v0}, LFB1;->u0(Lym0;Ljava/lang/String;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;

    move-result-object p7

    if-ne p7, v1, :cond_8

    return-object v1

    :cond_8
    :goto_1
    check-cast p7, LBl0;

    invoke-virtual {p7}, LBl0;->a()Z

    move-result p1

    if-eqz p1, :cond_9

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_9
    new-instance p1, Lcom/onesignal/common/exceptions/BackendException;

    iget p2, p7, LBl0;->a:I

    iget-object p3, p7, LBl0;->b:Ljava/lang/String;

    iget-object p4, p7, LBl0;->c:Ljava/lang/Integer;

    invoke-direct {p1, p2, p3, p4}, Lcom/onesignal/common/exceptions/BackendException;-><init>(ILjava/lang/String;Ljava/lang/Integer;)V

    throw p1
.end method
