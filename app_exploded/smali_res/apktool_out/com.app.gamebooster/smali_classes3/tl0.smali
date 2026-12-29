.class public final Ltl0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lym0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ltl0$a;
    }
.end annotation


# static fields
.field public static final synthetic g:I


# instance fields
.field public final a:Lzm0;

.field public final b:LCo0;

.field public final c:LpD;

.field public final d:LOm0;

.field public final e:Ltm0;

.field public f:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ltl0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ltl0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lzm0;LCo0;LpD;Lkp0;LOm0;Ltm0;)V
    .locals 1

    const-string v0, "_connectionFactory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_prefs"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "_installIdService"

    invoke-static {p5, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "_fidEnv"

    invoke-static {p6, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ltl0;->a:Lzm0;

    iput-object p2, p0, Ltl0;->b:LCo0;

    iput-object p3, p0, Ltl0;->c:LpD;

    iput-object p5, p0, Ltl0;->d:LOm0;

    iput-object p6, p0, Ltl0;->e:Ltm0;

    return-void
.end method

.method public static final a(Ltl0;Ljava/lang/String;Ljava/net/URL;Lorg/json/JSONObject;Ljava/util/Map;)V
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    move-object v0, p0

    check-cast v0, Ljava/lang/Iterable;

    const/4 v4, 0x0

    const/16 v5, 0x3f

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p0

    if-nez p1, :cond_0

    const-string p1, "GET"

    :cond_0
    const/4 p4, 0x0

    if-eqz p3, :cond_1

    sget-object v0, LNz0;->a:LNz0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3}, LNz0;->g(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object p3

    goto :goto_0

    :cond_1
    move-object p3, p4

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "HttpClient: Request Sent = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x20

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " - Body: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " - Headers: "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static final b(Ltl0;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;
    .locals 13

    move-object/from16 v0, p6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, v0, Lwl0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Lwl0;

    iget v2, v1, Lwl0;->i:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, Lwl0;->i:I

    goto :goto_0

    :cond_0
    new-instance v1, Lwl0;

    invoke-direct {v1, p0, v0}, Lwl0;-><init>(Ltl0;LyF;)V

    :goto_0
    iget-object v0, v1, Lwl0;->g:Ljava/lang/Object;

    sget-object v11, LTG;->a:LTG;

    iget v2, v1, Lwl0;->i:I

    const/4 v12, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v12, :cond_1

    iget-object v1, v1, Lwl0;->f:LYE1;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v9, LYE1;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lxl0;

    const/4 v10, 0x0

    move-object v3, p0

    move-object v4, p1

    move-object v7, p2

    move-object/from16 v6, p3

    move/from16 v5, p4

    move-object/from16 v8, p5

    invoke-direct/range {v2 .. v10}, Lxl0;-><init>(Ltl0;Ljava/lang/String;ILorg/json/JSONObject;Ljava/lang/String;LAg1;LYE1;LyF;)V

    invoke-static {v2}, LLV1;->L(Lkotlin/jvm/functions/Function1;)LzZ1;

    move-result-object v0

    iput-object v9, v1, Lwl0;->f:LYE1;

    iput v12, v1, Lwl0;->i:I

    invoke-virtual {v0, v1}, LnB0;->C(LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v11, :cond_3

    return-object v11

    :cond_3
    move-object v1, v9

    :goto_1
    iget-object v0, v1, LYE1;->a:Ljava/lang/Object;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final c(Ltl0;Ljava/net/HttpURLConnection;)Ljava/lang/Integer;
    .locals 2

    iget-object p0, p0, Ltl0;->c:LpD;

    const-string v0, "Retry-After"

    invoke-virtual {p1, v0}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const-string p1, "HttpClient: Response Retry-After: "

    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v0}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LmV1;->a()LQ01;

    move-result-object p0

    check-cast p0, LoD;

    invoke-virtual {p0}, LoD;->getHttpRetryAfterParseFailFallback()I

    move-result p0

    :goto_0
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p1

    const/16 v0, 0x1ad

    if-ne p1, v0, :cond_2

    invoke-virtual {p0}, LmV1;->a()LQ01;

    move-result-object p0

    check-cast p0, LoD;

    invoke-virtual {p0}, LoD;->getHttpRetryAfterParseFailFallback()I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_2
    return-object v1
.end method


# virtual methods
.method public final d(Ljava/lang/String;LAg1;LAF;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Ltl0;->c:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getHttpGetTimeout()I

    move-result v5

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v6, p2

    move-object v7, p3

    invoke-virtual/range {v1 .. v7}, Ltl0;->e(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p6

    instance-of v4, v3, Lul0;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Lul0;

    iget v5, v4, Lul0;->n:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Lul0;->n:I

    goto :goto_0

    :cond_0
    new-instance v4, Lul0;

    invoke-direct {v4, v1, v3}, Lul0;-><init>(Ltl0;LyF;)V

    :goto_0
    iget-object v3, v4, Lul0;->l:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, Lul0;->n:I

    const/4 v7, 0x1

    const/4 v8, 0x2

    const/4 v9, 0x0

    if-eqz v6, :cond_3

    if-eq v6, v7, :cond_2

    if-ne v6, v8, :cond_1

    iget-object v0, v4, Lul0;->f:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    :try_start_0
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v3

    :catchall_0
    move-exception v0

    move-object v5, v0

    goto/16 :goto_5

    :catch_0
    move-exception v0

    move-object v5, v0

    goto/16 :goto_6

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v0, v4, Lul0;->k:I

    iget-object v2, v4, Lul0;->j:LAg1;

    iget-object v6, v4, Lul0;->i:Lorg/json/JSONObject;

    iget-object v7, v4, Lul0;->h:Ljava/lang/String;

    iget-object v10, v4, Lul0;->g:Ljava/lang/String;

    iget-object v11, v4, Lul0;->f:Ljava/lang/Object;

    check-cast v11, Ltl0;

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    move v12, v0

    move-object v3, v6

    move-object v6, v2

    move-object v2, v7

    goto/16 :goto_1

    :cond_3
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz v2, :cond_4

    iget-object v3, v1, Ltl0;->c:LpD;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v6

    check-cast v6, LoD;

    invoke-virtual {v6}, LoD;->getConsentRequired()Ljava/lang/Boolean;

    move-result-object v6

    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v6, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LoD;

    invoke-virtual {v3}, LoD;->getConsentGiven()Ljava/lang/Boolean;

    move-result-object v3

    invoke-static {v3, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " `"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "` was called before the user provided privacy consent. Your application is set to require the user\'s privacy consent before the OneSignal SDK can be initialized. Please ensure the user has provided consent before calling this method. You can check the latest OneSignal consent status by calling OneSignal.privacyConsent"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v9}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v10, LBl0;

    const/16 v16, 0x18

    const/16 v17, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-direct/range {v10 .. v17}, LBl0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v10

    :cond_4
    iget-wide v10, v1, Ltl0;->f:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    sub-long/2addr v10, v12

    const-wide/16 v12, 0x0

    cmp-long v3, v10, v12

    if-lez v3, :cond_6

    iput-object v1, v4, Lul0;->f:Ljava/lang/Object;

    iput-object v0, v4, Lul0;->g:Ljava/lang/String;

    iput-object v2, v4, Lul0;->h:Ljava/lang/String;

    move-object/from16 v3, p3

    iput-object v3, v4, Lul0;->i:Lorg/json/JSONObject;

    move-object/from16 v6, p5

    iput-object v6, v4, Lul0;->j:LAg1;

    move/from16 v12, p4

    iput v12, v4, Lul0;->k:I

    iput v7, v4, Lul0;->n:I

    invoke-static {v10, v11, v4}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v5, :cond_5

    goto :goto_4

    :cond_5
    move-object v10, v0

    move-object v11, v1

    :goto_1
    move-object v15, v10

    move-object v14, v11

    :goto_2
    move-object/from16 v16, v2

    move-object/from16 v17, v3

    move-object/from16 v19, v6

    goto :goto_3

    :cond_6
    move-object/from16 v3, p3

    move/from16 v12, p4

    move-object/from16 v6, p5

    move-object v15, v0

    move-object v14, v1

    goto :goto_2

    :goto_3
    :try_start_1
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    add-int/lit16 v0, v12, 0x1388

    int-to-long v2, v0

    new-instance v13, Lvl0;

    const/16 v20, 0x0

    move/from16 v18, v12

    invoke-direct/range {v13 .. v20}, Lvl0;-><init>(Ltl0;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LyF;)V

    iput-object v15, v4, Lul0;->f:Ljava/lang/Object;

    iput-object v9, v4, Lul0;->g:Ljava/lang/String;

    iput-object v9, v4, Lul0;->h:Ljava/lang/String;

    iput-object v9, v4, Lul0;->i:Lorg/json/JSONObject;

    iput-object v9, v4, Lul0;->j:LAg1;

    iput v8, v4, Lul0;->n:I

    invoke-static {v2, v3, v13, v4}, LC90;->l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne v0, v5, :cond_7

    :goto_4
    return-object v5

    :cond_7
    return-object v0

    :catch_1
    move-exception v0

    move-object v5, v0

    move-object v2, v15

    goto :goto_6

    :goto_5
    new-instance v2, LBl0;

    const/16 v8, 0x18

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v9}, LBl0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v2

    :goto_6
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "HttpClient: Request timed out: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v2, LBl0;

    const/16 v8, 0x18

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v9}, LBl0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v2
.end method

.method public final f(Ljava/lang/String;Lorg/json/JSONObject;LAg1;LAF;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Ltl0;->c:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getHttpTimeout()I

    move-result v5

    const-string v3, "PATCH"

    move-object v1, p0

    move-object v2, p1

    move-object v4, p2

    move-object v6, p3

    move-object v7, p4

    invoke-virtual/range {v1 .. v7}, Ltl0;->e(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final g(Ljava/lang/String;Lorg/json/JSONObject;LAg1;LAF;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, Ltl0;->c:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getHttpTimeout()I

    move-result v5

    const-string v3, "POST"

    move-object v1, p0

    move-object v2, p1

    move-object v4, p2

    move-object v6, p3

    move-object v7, p4

    invoke-virtual/range {v1 .. v7}, Ltl0;->e(Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;ILAg1;LAF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
