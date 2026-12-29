.class final Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1;->invoke(LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $alignment:Lp7;

.field final synthetic $hasGreedyChild:Z


# direct methods
.method public constructor <init>(ZLp7;)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2;->$hasGreedyChild:Z

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2;->$alignment:Lp7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic maxIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, LnX0;->maxIntrinsicHeight(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic maxIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, LnX0;->maxIntrinsicWidth(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LpX0;",
            "Ljava/util/List<",
            "+",
            "LiX0;",
            ">;J)",
            "LoX0;"
        }
    .end annotation

    const-string v0, "$this$Layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "measurables"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p3, p4}, LqE;->e(J)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-nez v0, :cond_6

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2;->$hasGreedyChild:Z

    if-eqz v0, :cond_0

    invoke-static {p3, p4}, LqE;->c(J)Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_6

    :cond_0
    move-object v0, p2

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-nez v3, :cond_1

    move-object v3, v2

    goto :goto_3

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LiX0;

    :try_start_0
    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v4

    invoke-interface {v3, v4}, LSy0;->E(I)I

    move-result v3
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move v3, v1

    :goto_0
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LiX0;

    :try_start_1
    invoke-static {p3, p4}, LqE;->h(J)I

    move-result v5

    invoke-interface {v4, v5}, LSy0;->E(I)I

    move-result v4
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move v4, v1

    :goto_2
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v5

    if-gez v5, :cond_2

    move-object v3, v4

    goto :goto_1

    :cond_3
    :goto_3
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v0

    if-lez v0, :cond_4

    goto :goto_4

    :cond_4
    move-object v3, v2

    :goto_4
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {p3, p4}, LqE;->i(J)I

    move-result v3

    invoke-static {p3, p4}, LqE;->g(J)I

    move-result v4

    invoke-static {v0, v3, v4}, Lfk0;->r(III)I

    move-result v0

    :goto_5
    move v8, v0

    goto :goto_7

    :cond_5
    invoke-static {p3, p4}, LqE;->g(J)I

    move-result v0

    goto :goto_5

    :cond_6
    :goto_6
    invoke-static {p3, p4}, LqE;->g(J)I

    move-result v0

    goto :goto_5

    :goto_7
    const/4 v7, 0x0

    const/4 v9, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-wide v3, p3

    invoke-static/range {v3 .. v9}, LqE;->a(JIIIII)J

    move-result-wide p3

    check-cast p2, Ljava/lang/Iterable;

    move-wide v5, v3

    new-instance v4, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p2, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_8
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LiX0;

    invoke-interface {v0, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_7
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-nez p3, :cond_8

    move-object p3, v2

    goto :goto_a

    :cond_8
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Leo1;

    iget p3, p3, Leo1;->a:I

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    :cond_9
    :goto_9
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_a

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Leo1;

    iget p4, p4, Leo1;->a:I

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v0

    if-gez v0, :cond_9

    move-object p3, p4

    goto :goto_9

    :cond_a
    :goto_a
    if-eqz p3, :cond_b

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p2

    goto :goto_b

    :cond_b
    move p2, v1

    :goto_b
    invoke-static {v5, v6}, LqE;->j(J)I

    move-result p3

    invoke-static {v5, v6}, LqE;->h(J)I

    move-result p4

    invoke-static {p2, p3, p4}, Lfk0;->r(III)I

    move-result p2

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-nez p4, :cond_c

    goto :goto_d

    :cond_c
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Leo1;

    iget p4, p4, Leo1;->b:I

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    :goto_c
    move-object v2, p4

    :cond_d
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_e

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Leo1;

    iget p4, p4, Leo1;->b:I

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    invoke-virtual {v2, p4}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v0

    if-gez v0, :cond_d

    goto :goto_c

    :cond_e
    :goto_d
    if-eqz v2, :cond_f

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_f
    invoke-static {v5, v6}, LqE;->i(J)I

    move-result p3

    invoke-static {v5, v6}, LqE;->g(J)I

    move-result p4

    invoke-static {v1, p3, p4}, Lfk0;->r(III)I

    move-result v7

    new-instance v3, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2;->$alignment:Lp7;

    move-object v8, p1

    move v6, p2

    invoke-direct/range {v3 .. v8}, Lcom/adapty/ui/internal/ui/element/ZStackElement$toComposable$1$2$measure$1;-><init>(Ljava/util/List;Lp7;IILpX0;)V

    sget-object p1, Lt00;->a:Lt00;

    invoke-interface {v8, v6, v7, p1, v3}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic minIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, LnX0;->minIntrinsicHeight(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method

.method public bridge synthetic minIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 0

    invoke-super {p0, p1, p2, p3}, LnX0;->minIntrinsicWidth(LTy0;Ljava/util/List;I)I

    move-result p1

    return p1
.end method
