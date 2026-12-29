.class public final Lmh1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LQg1;

.field public final synthetic g:Loh1;


# direct methods
.method public constructor <init>(LQg1;Loh1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQg1;",
            "Loh1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lmh1;->f:LQg1;

    iput-object p2, p0, Lmh1;->g:Loh1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lmh1;

    iget-object v0, p0, Lmh1;->f:LQg1;

    iget-object v1, p0, Lmh1;->g:Loh1;

    invoke-direct {p1, v0, v1, p2}, Lmh1;-><init>(LQg1;Loh1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lmh1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lmh1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lmh1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lorg/json/JSONArray;

    invoke-direct {p1}, Lorg/json/JSONArray;-><init>()V

    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    sget-object v1, Lpv0;->UNATTRIBUTED:Lpv0;

    iget-object v2, p0, Lmh1;->f:LQg1;

    iget-object v3, v2, LQg1;->b:Lph1;

    if-eqz v3, :cond_2

    iget-object v3, v3, Lph1;->a:Lqh1;

    if-eqz v3, :cond_2

    iget-object v4, v3, Lqh1;->a:Lorg/json/JSONArray;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v5

    if-lez v5, :cond_0

    sget-object p1, Lpv0;->DIRECT:Lpv0;

    move-object v7, v4

    move-object v4, p1

    move-object p1, v7

    goto :goto_0

    :cond_0
    move-object v4, v1

    :goto_0
    iget-object v3, v3, Lqh1;->b:Lorg/json/JSONArray;

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    move-result v5

    if-lez v5, :cond_1

    sget-object v1, Lpv0;->DIRECT:Lpv0;

    move-object v0, v3

    :cond_1
    move-object v3, v1

    move-object v1, v4

    goto :goto_1

    :cond_2
    move-object v3, v1

    :goto_1
    iget-object v4, v2, LQg1;->b:Lph1;

    if-eqz v4, :cond_4

    iget-object v4, v4, Lph1;->b:Lqh1;

    if-eqz v4, :cond_4

    iget-object v5, v4, Lqh1;->a:Lorg/json/JSONArray;

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v6

    if-lez v6, :cond_3

    sget-object v1, Lpv0;->INDIRECT:Lpv0;

    move-object p1, v5

    :cond_3
    iget-object v4, v4, Lqh1;->b:Lorg/json/JSONArray;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v5

    if-lez v5, :cond_4

    sget-object v3, Lpv0;->INDIRECT:Lpv0;

    move-object v0, v4

    :cond_4
    new-instance v4, Landroid/content/ContentValues;

    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    const-string v5, "notification_ids"

    invoke-virtual {p1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, v5, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "iam_ids"

    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    const-string v5, "toLowerCase(...)"

    invoke-static {v0, v1, p1, v0, v5}, LxM;->i(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "notification_influence_type"

    invoke-virtual {v4, v1, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "iam_influence_type"

    invoke-virtual {v4, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "name"

    iget-object v0, v2, LQg1;->a:Ljava/lang/String;

    invoke-virtual {v4, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget p1, v2, LQg1;->c:F

    new-instance v0, Ljava/lang/Float;

    invoke-direct {v0, p1}, Ljava/lang/Float;-><init>(F)V

    const-string p1, "weight"

    invoke-virtual {v4, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Float;)V

    iget-wide v0, v2, LQg1;->e:J

    new-instance p1, Ljava/lang/Long;

    invoke-direct {p1, v0, v1}, Ljava/lang/Long;-><init>(J)V

    const-string v0, "timestamp"

    invoke-virtual {v4, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    iget-wide v0, v2, LQg1;->d:J

    new-instance p1, Ljava/lang/Long;

    invoke-direct {p1, v0, v1}, Ljava/lang/Long;-><init>(J)V

    const-string v0, "session_time"

    invoke-virtual {v4, v0, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    iget-object p1, p0, Lmh1;->g:Loh1;

    iget-object p1, p1, Loh1;->a:Lkm0;

    check-cast p1, LLK;

    invoke-virtual {p1}, LLK;->a()LEc1;

    move-result-object p1

    const-string v0, "outcome"

    invoke-virtual {p1, v0, v4}, LEc1;->h(Ljava/lang/String;Landroid/content/ContentValues;)V

    return-object v4
.end method
