.class public final Lcom/ironsource/K2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/H;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/lang/String;

.field private final d:Lcom/ironsource/H2;

.field private final e:Lorg/json/JSONObject;

.field private final f:Lorg/json/JSONObject;

.field private final g:I

.field private final h:J

.field private final i:I

.field private final j:Ljava/lang/String;

.field private final k:Lcom/ironsource/x6;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;Lcom/ironsource/x6;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/H;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/ironsource/H2;",
            "Lorg/json/JSONObject;",
            "Lorg/json/JSONObject;",
            "IJI",
            "Ljava/lang/String;",
            "Lcom/ironsource/x6;",
            ")V"
        }
    .end annotation

    const-string v0, "waterfall"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInstancePayloads"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionId"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/K2;->a:Ljava/util/List;

    .line 3
    iput-object p2, p0, Lcom/ironsource/K2;->b:Ljava/util/Map;

    .line 4
    iput-object p3, p0, Lcom/ironsource/K2;->c:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/ironsource/K2;->d:Lcom/ironsource/H2;

    .line 6
    iput-object p5, p0, Lcom/ironsource/K2;->e:Lorg/json/JSONObject;

    .line 7
    iput-object p6, p0, Lcom/ironsource/K2;->f:Lorg/json/JSONObject;

    .line 8
    iput p7, p0, Lcom/ironsource/K2;->g:I

    .line 9
    iput-wide p8, p0, Lcom/ironsource/K2;->h:J

    .line 10
    iput p10, p0, Lcom/ironsource/K2;->i:I

    .line 11
    iput-object p11, p0, Lcom/ironsource/K2;->j:Ljava/lang/String;

    .line 12
    iput-object p12, p0, Lcom/ironsource/K2;->k:Lcom/ironsource/x6;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;Lcom/ironsource/x6;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 14

    move/from16 v0, p13

    and-int/lit16 v0, v0, 0x400

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v13, v0

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-wide/from16 v9, p8

    move/from16 v11, p10

    move-object/from16 v12, p11

    goto :goto_1

    :cond_0
    move-object/from16 v13, p12

    goto :goto_0

    .line 13
    :goto_1
    invoke-direct/range {v1 .. v13}, Lcom/ironsource/K2;-><init>(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;Lcom/ironsource/x6;)V

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/K2;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;Lcom/ironsource/x6;ILjava/lang/Object;)Lcom/ironsource/K2;
    .locals 0

    and-int/lit8 p14, p13, 0x1

    if-eqz p14, :cond_0

    .line 3
    iget-object p1, p0, Lcom/ironsource/K2;->a:Ljava/util/List;

    :cond_0
    and-int/lit8 p14, p13, 0x2

    if-eqz p14, :cond_1

    iget-object p2, p0, Lcom/ironsource/K2;->b:Ljava/util/Map;

    :cond_1
    and-int/lit8 p14, p13, 0x4

    if-eqz p14, :cond_2

    iget-object p3, p0, Lcom/ironsource/K2;->c:Ljava/lang/String;

    :cond_2
    and-int/lit8 p14, p13, 0x8

    if-eqz p14, :cond_3

    iget-object p4, p0, Lcom/ironsource/K2;->d:Lcom/ironsource/H2;

    :cond_3
    and-int/lit8 p14, p13, 0x10

    if-eqz p14, :cond_4

    iget-object p5, p0, Lcom/ironsource/K2;->e:Lorg/json/JSONObject;

    :cond_4
    and-int/lit8 p14, p13, 0x20

    if-eqz p14, :cond_5

    iget-object p6, p0, Lcom/ironsource/K2;->f:Lorg/json/JSONObject;

    :cond_5
    and-int/lit8 p14, p13, 0x40

    if-eqz p14, :cond_6

    iget p7, p0, Lcom/ironsource/K2;->g:I

    :cond_6
    and-int/lit16 p14, p13, 0x80

    if-eqz p14, :cond_7

    iget-wide p8, p0, Lcom/ironsource/K2;->h:J

    :cond_7
    and-int/lit16 p14, p13, 0x100

    if-eqz p14, :cond_8

    iget p10, p0, Lcom/ironsource/K2;->i:I

    :cond_8
    and-int/lit16 p14, p13, 0x200

    if-eqz p14, :cond_9

    iget-object p11, p0, Lcom/ironsource/K2;->j:Ljava/lang/String;

    :cond_9
    and-int/lit16 p13, p13, 0x400

    if-eqz p13, :cond_a

    iget-object p12, p0, Lcom/ironsource/K2;->k:Lcom/ironsource/x6;

    :cond_a
    move-object p13, p11

    move-object p14, p12

    move p12, p10

    move-wide p10, p8

    move-object p8, p6

    move p9, p7

    move-object p6, p4

    move-object p7, p5

    move-object p4, p2

    move-object p5, p3

    move-object p2, p0

    move-object p3, p1

    invoke-virtual/range {p2 .. p14}, Lcom/ironsource/K2;->a(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;Lcom/ironsource/x6;)Lcom/ironsource/K2;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;Lcom/ironsource/x6;)Lcom/ironsource/K2;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/H;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/ironsource/H2;",
            "Lorg/json/JSONObject;",
            "Lorg/json/JSONObject;",
            "IJI",
            "Ljava/lang/String;",
            "Lcom/ironsource/x6;",
            ")",
            "Lcom/ironsource/K2;"
        }
    .end annotation

    .line 2
    const-string v0, "waterfall"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInstancePayloads"

    move-object/from16 v3, p2

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionId"

    move-object/from16 v4, p3

    invoke-static {v4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/ironsource/K2;

    move-object v2, p1

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-wide/from16 v9, p8

    move/from16 v11, p10

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    invoke-direct/range {v1 .. v13}, Lcom/ironsource/K2;-><init>(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Lcom/ironsource/H2;Lorg/json/JSONObject;Lorg/json/JSONObject;IJILjava/lang/String;Lcom/ironsource/x6;)V

    return-object v1
.end method

.method public final a()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ironsource/K2;->a:Ljava/util/List;

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->j:Ljava/lang/String;

    return-object v0
.end method

.method public final c()Lcom/ironsource/x6;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->k:Lcom/ironsource/x6;

    return-object v0
.end method

.method public final d()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/H;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/K2;->b:Ljava/util/Map;

    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->c:Ljava/lang/String;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ironsource/K2;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ironsource/K2;

    iget-object v1, p0, Lcom/ironsource/K2;->a:Ljava/util/List;

    iget-object v3, p1, Lcom/ironsource/K2;->a:Ljava/util/List;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ironsource/K2;->b:Ljava/util/Map;

    iget-object v3, p1, Lcom/ironsource/K2;->b:Ljava/util/Map;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/ironsource/K2;->c:Ljava/lang/String;

    iget-object v3, p1, Lcom/ironsource/K2;->c:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/ironsource/K2;->d:Lcom/ironsource/H2;

    iget-object v3, p1, Lcom/ironsource/K2;->d:Lcom/ironsource/H2;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/ironsource/K2;->e:Lorg/json/JSONObject;

    iget-object v3, p1, Lcom/ironsource/K2;->e:Lorg/json/JSONObject;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ironsource/K2;->f:Lorg/json/JSONObject;

    iget-object v3, p1, Lcom/ironsource/K2;->f:Lorg/json/JSONObject;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget v1, p0, Lcom/ironsource/K2;->g:I

    iget v3, p1, Lcom/ironsource/K2;->g:I

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget-wide v3, p0, Lcom/ironsource/K2;->h:J

    iget-wide v5, p1, Lcom/ironsource/K2;->h:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_9

    return v2

    :cond_9
    iget v1, p0, Lcom/ironsource/K2;->i:I

    iget v3, p1, Lcom/ironsource/K2;->i:I

    if-eq v1, v3, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lcom/ironsource/K2;->j:Ljava/lang/String;

    iget-object v3, p1, Lcom/ironsource/K2;->j:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/ironsource/K2;->k:Lcom/ironsource/x6;

    iget-object p1, p1, Lcom/ironsource/K2;->k:Lcom/ironsource/x6;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_c

    return v2

    :cond_c
    return v0
.end method

.method public final f()Lcom/ironsource/H2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->d:Lcom/ironsource/H2;

    return-object v0
.end method

.method public final g()Lorg/json/JSONObject;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->e:Lorg/json/JSONObject;

    return-object v0
.end method

.method public final h()Lorg/json/JSONObject;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->f:Lorg/json/JSONObject;

    return-object v0
.end method

.method public hashCode()I
    .locals 6

    iget-object v0, p0, Lcom/ironsource/K2;->a:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ironsource/K2;->b:Ljava/util/Map;

    invoke-static {v0, v1, v2}, LLz;->e(IILjava/util/Map;)I

    move-result v0

    iget-object v2, p0, Lcom/ironsource/K2;->c:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ironsource/K2;->d:Lcom/ironsource/H2;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_0
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ironsource/K2;->e:Lorg/json/JSONObject;

    if-nez v2, :cond_1

    move v2, v3

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ironsource/K2;->f:Lorg/json/JSONObject;

    if-nez v2, :cond_2

    move v2, v3

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v2, p0, Lcom/ironsource/K2;->g:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-wide v4, p0, Lcom/ironsource/K2;->h:J

    invoke-static {v0, v1, v4, v5}, LMm1;->f(IIJ)I

    move-result v0

    iget v2, p0, Lcom/ironsource/K2;->i:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-object v2, p0, Lcom/ironsource/K2;->j:Ljava/lang/String;

    if-nez v2, :cond_3

    move v2, v3

    goto :goto_3

    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_3
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v1, p0, Lcom/ironsource/K2;->k:Lcom/ironsource/x6;

    if-nez v1, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_4
    add-int/2addr v0, v3

    return v0
.end method

.method public final i()I
    .locals 1

    iget v0, p0, Lcom/ironsource/K2;->g:I

    return v0
.end method

.method public final j()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/K2;->h:J

    return-wide v0
.end method

.method public final k()I
    .locals 1

    iget v0, p0, Lcom/ironsource/K2;->i:I

    return v0
.end method

.method public final l()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/H;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/K2;->b:Ljava/util/Map;

    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final n()I
    .locals 1

    iget v0, p0, Lcom/ironsource/K2;->g:I

    return v0
.end method

.method public final o()Lorg/json/JSONObject;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->f:Lorg/json/JSONObject;

    return-object v0
.end method

.method public final p()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/K2;->h:J

    return-wide v0
.end method

.method public final q()Lcom/ironsource/H2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->d:Lcom/ironsource/H2;

    return-object v0
.end method

.method public final r()Lorg/json/JSONObject;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->e:Lorg/json/JSONObject;

    return-object v0
.end method

.method public final s()Lcom/ironsource/x6;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->k:Lcom/ironsource/x6;

    return-object v0
.end method

.method public final t()I
    .locals 1

    iget v0, p0, Lcom/ironsource/K2;->i:I

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 14

    iget-object v0, p0, Lcom/ironsource/K2;->a:Ljava/util/List;

    iget-object v1, p0, Lcom/ironsource/K2;->b:Ljava/util/Map;

    iget-object v2, p0, Lcom/ironsource/K2;->c:Ljava/lang/String;

    iget-object v3, p0, Lcom/ironsource/K2;->d:Lcom/ironsource/H2;

    iget-object v4, p0, Lcom/ironsource/K2;->e:Lorg/json/JSONObject;

    iget-object v5, p0, Lcom/ironsource/K2;->f:Lorg/json/JSONObject;

    iget v6, p0, Lcom/ironsource/K2;->g:I

    iget-wide v7, p0, Lcom/ironsource/K2;->h:J

    iget v9, p0, Lcom/ironsource/K2;->i:I

    iget-object v10, p0, Lcom/ironsource/K2;->j:Ljava/lang/String;

    iget-object v11, p0, Lcom/ironsource/K2;->k:Lcom/ironsource/x6;

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "AuctionSuccessResult(waterfall="

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", adInstancePayloads="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", auctionId="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", genericNotifications="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", genericParams="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", configurations="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", auctionTrial="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", elapsedTime="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", troubleshootErrorCode="

    const-string v1, ", troubleshootErrorMessage="

    invoke-static {v9, v0, v1, v10, v12}, LMA2;->m(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v0, ", preloadedInstance="

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/K2;->j:Ljava/lang/String;

    return-object v0
.end method

.method public final v()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/ironsource/H2;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/K2;->a:Ljava/util/List;

    return-object v0
.end method
