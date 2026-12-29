.class public final Llh1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loh1;

.field public final synthetic i:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/lang/String;Loh1;Ljava/util/List;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Liv0;",
            ">;",
            "Ljava/lang/String;",
            "Loh1;",
            "Ljava/util/List<",
            "Liv0;",
            ">;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Llh1;->f:Ljava/util/List;

    iput-object p2, p0, Llh1;->g:Ljava/lang/String;

    iput-object p3, p0, Llh1;->h:Loh1;

    iput-object p4, p0, Llh1;->i:Ljava/util/List;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, Llh1;

    iget-object v3, p0, Llh1;->h:Loh1;

    iget-object v4, p0, Llh1;->i:Ljava/util/List;

    iget-object v1, p0, Llh1;->f:Ljava/util/List;

    iget-object v2, p0, Llh1;->g:Ljava/lang/String;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Llh1;-><init>(Ljava/util/List;Ljava/lang/String;Loh1;Ljava/util/List;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Llh1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Llh1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Llh1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p0

    sget-object v0, LTG;->a:LTG;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    iget-object v0, v1, Llh1;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Liv0;

    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    iget-object v4, v2, Liv0;->c:Lorg/json/JSONArray;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v5, v2, Liv0;->b:Ljv0;

    if-nez v4, :cond_1

    goto :goto_0

    :cond_1
    :try_start_1
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v6

    const/4 v7, 0x0

    move v8, v7

    :goto_1
    if-ge v8, v6, :cond_2

    invoke-virtual {v4, v8}, Lorg/json/JSONArray;->getString(I)Ljava/lang/String;

    move-result-object v9

    new-array v12, v7, [Ljava/lang/String;

    const-string v13, "channel_influence_id = ? AND channel_type = ? AND name = ?"

    invoke-virtual {v5}, Ljv0;->toString()Ljava/lang/String;

    move-result-object v10

    iget-object v11, v1, Llh1;->g:Ljava/lang/String;

    filled-new-array {v9, v10, v11}, [Ljava/lang/String;

    move-result-object v14

    iget-object v10, v1, Llh1;->h:Loh1;

    iget-object v10, v10, Loh1;->a:Lkm0;

    check-cast v10, LLK;

    invoke-virtual {v10}, LLK;->a()LEc1;

    move-result-object v10

    const-string v11, "cached_unique_outcome"

    const-string v16, "1"

    new-instance v15, Lkh1;

    invoke-direct {v15, v3, v9}, Lkh1;-><init>(Lorg/json/JSONArray;Ljava/lang/String;)V

    const/16 v18, 0x70

    move-object/from16 v17, v15

    const/4 v15, 0x0

    invoke-static/range {v10 .. v18}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-lez v4, :cond_0

    new-instance v4, Liv0;

    iget-object v6, v2, Liv0;->a:Lpv0;

    iget-object v2, v2, Liv0;->c:Lorg/json/JSONArray;

    invoke-direct {v4, v5, v6, v2}, Liv0;-><init>(Ljv0;Lpv0;Lorg/json/JSONArray;)V

    iput-object v3, v4, Liv0;->c:Lorg/json/JSONArray;

    iget-object v2, v1, Llh1;->i:Ljava/util/List;

    invoke-interface {v2, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :cond_3
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
