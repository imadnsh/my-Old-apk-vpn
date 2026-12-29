.class public final Lcom/ironsource/jc;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/b1;

.field private final b:Lcom/ironsource/M2;

.field private c:I


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/M2;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctioneer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/jc;->a:Lcom/ironsource/b1;

    iput-object p2, p0, Lcom/ironsource/jc;->b:Lcom/ironsource/M2;

    const/4 p1, 0x1

    iput p1, p0, Lcom/ironsource/jc;->c:I

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/jc;)Lcom/ironsource/b1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/jc;->a:Lcom/ironsource/b1;

    return-object p0
.end method

.method private final a(Lcom/ironsource/K2;)Ljava/lang/String;
    .locals 4

    .line 13
    invoke-virtual {p1}, Lcom/ironsource/K2;->o()Lorg/json/JSONObject;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    .line 14
    :cond_0
    const-string v2, "mra"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    return-object v1

    .line 15
    :cond_1
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_7

    .line 16
    const-string v2, "next"

    invoke-direct {p0, v0, v2}, Lcom/ironsource/jc;->a(Lorg/json/JSONObject;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    .line 17
    :cond_2
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_3

    return-object v1

    .line 18
    :cond_3
    const-string v2, "ctx"

    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Ljava/lang/String;

    if-eqz v2, :cond_4

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :cond_4
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_6

    .line 19
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_5

    goto :goto_1

    :cond_5
    return-object v0

    .line 20
    :cond_6
    :goto_1
    iget-object v0, p0, Lcom/ironsource/jc;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    .line 21
    invoke-virtual {p1}, Lcom/ironsource/K2;->m()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/ironsource/K2;->v()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    .line 22
    const-string v3, "invalid ctx"

    invoke-virtual {v0, v3, v2, p1}, Lcom/ironsource/Gg;->a(Ljava/lang/String;Ljava/lang/String;I)V

    return-object v1

    .line 23
    :cond_7
    :goto_2
    iget-object v0, p0, Lcom/ironsource/jc;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    .line 24
    invoke-virtual {p1}, Lcom/ironsource/K2;->m()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/ironsource/K2;->v()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    .line 25
    const-string v3, "invalid next"

    invoke-virtual {v0, v3, v2, p1}, Lcom/ironsource/Gg;->a(Ljava/lang/String;Ljava/lang/String;I)V

    return-object v1
.end method

.method private final a(Lcom/ironsource/N2;Lcom/ironsource/K2;)V
    .locals 1

    .line 7
    invoke-direct {p0, p2}, Lcom/ironsource/jc;->a(Lcom/ironsource/K2;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0, p1, p2, v0}, Lcom/ironsource/jc;->a(Lcom/ironsource/N2;Lcom/ironsource/K2;Ljava/lang/String;)V

    return-void

    .line 9
    :cond_0
    invoke-interface {p1, p2}, Lcom/ironsource/N2;->a(Lcom/ironsource/K2;)V

    return-void
.end method

.method private final a(Lcom/ironsource/N2;Lcom/ironsource/K2;Ljava/lang/String;)V
    .locals 1

    .line 10
    invoke-direct {p0, p2}, Lcom/ironsource/jc;->c(Lcom/ironsource/K2;)V

    .line 11
    iget v0, p0, Lcom/ironsource/jc;->c:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/ironsource/jc;->c:I

    .line 12
    invoke-virtual {p2}, Lcom/ironsource/K2;->s()Lcom/ironsource/x6;

    move-result-object p2

    invoke-direct {p0, p1, p3, p2}, Lcom/ironsource/jc;->a(Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;)V

    return-void
.end method

.method private final a(Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;)V
    .locals 2

    .line 4
    iget-object v0, p0, Lcom/ironsource/jc;->b:Lcom/ironsource/M2;

    .line 5
    new-instance v1, Lcom/ironsource/jc$a;

    invoke-direct {v1, p0, p1}, Lcom/ironsource/jc$a;-><init>(Lcom/ironsource/jc;Lcom/ironsource/N2;)V

    .line 6
    invoke-virtual {v0, v1, p2, p3}, Lcom/ironsource/M2;->a(Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/jc;Lcom/ironsource/N2;Lcom/ironsource/K2;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ironsource/jc;->a(Lcom/ironsource/N2;Lcom/ironsource/K2;)V

    return-void
.end method

.method private final a(Lorg/json/JSONObject;Ljava/lang/String;)Z
    .locals 3

    const/4 v0, 0x1

    .line 26
    invoke-virtual {p1, p2, v0}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p1, p2, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p1

    if-ne v1, p1, :cond_0

    return v0

    :cond_0
    return v2
.end method

.method private final b(Lcom/ironsource/K2;)Ljava/lang/Boolean;
    .locals 2

    invoke-virtual {p1}, Lcom/ironsource/K2;->s()Lcom/ironsource/x6;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/ironsource/A;->p()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {p1}, Lcom/ironsource/K2;->v()Ljava/util/List;

    move-result-object p1

    instance-of v1, p1, Ljava/util/Collection;

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ironsource/H2;

    invoke-virtual {v1}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 p1, 0x1

    goto :goto_1

    :cond_3
    :goto_0
    const/4 p1, 0x0

    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_4
    :goto_2
    const/4 p1, 0x0

    return-object p1
.end method

.method private final c(Lcom/ironsource/K2;)V
    .locals 10

    invoke-virtual {p1}, Lcom/ironsource/K2;->u()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/ironsource/jc;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v0

    invoke-virtual {p1}, Lcom/ironsource/K2;->t()I

    move-result v1

    invoke-virtual {p1}, Lcom/ironsource/K2;->u()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/ironsource/Gg;->a(ILjava/lang/String;)V

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/ironsource/jc;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->b()Lcom/ironsource/j2;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ironsource/K2;->p()J

    move-result-wide v2

    invoke-virtual {p1}, Lcom/ironsource/K2;->m()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lcom/ironsource/K2;->n()I

    move-result v5

    invoke-virtual {p1}, Lcom/ironsource/K2;->r()Lorg/json/JSONObject;

    move-result-object v6

    invoke-virtual/range {v1 .. v6}, Lcom/ironsource/j2;->a(JLjava/lang/String;ILorg/json/JSONObject;)V

    iget-object v0, p0, Lcom/ironsource/jc;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ironsource/K2;->p()J

    move-result-wide v2

    iget v4, p0, Lcom/ironsource/jc;->c:I

    invoke-virtual {p1}, Lcom/ironsource/K2;->m()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/ironsource/K2;->n()I

    move-result v6

    invoke-virtual {p1}, Lcom/ironsource/K2;->r()Lorg/json/JSONObject;

    move-result-object v7

    invoke-virtual {p1}, Lcom/ironsource/K2;->v()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    invoke-direct {p0, p1}, Lcom/ironsource/jc;->b(Lcom/ironsource/K2;)Ljava/lang/Boolean;

    move-result-object v9

    invoke-virtual/range {v1 .. v9}, Lcom/ironsource/Gg;->a(JILjava/lang/String;ILorg/json/JSONObject;ILjava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/N2;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v0}, Lcom/ironsource/jc;->a(Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;)V

    return-void
.end method
