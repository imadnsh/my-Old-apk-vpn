.class public final Lcc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic i:LlX1;

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Lqc;

.field public final synthetic l:LwB;


# direct methods
.method public constructor <init>(LlX1;Ljava/lang/Object;Lqc;LwB;)V
    .locals 0

    iput-object p1, p0, Lcc;->i:LlX1;

    iput-object p2, p0, Lcc;->j:Ljava/lang/Object;

    iput-object p3, p0, Lcc;->k:Lqc;

    iput-object p4, p0, Lcc;->l:LwB;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, LQc;

    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, p3, 0x8

    if-nez v0, :cond_0

    move-object v0, p2

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    move-object v0, p2

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr p3, v0

    :cond_2
    and-int/lit8 v0, p3, 0x13

    const/16 v1, 0x12

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_3

    move v0, v3

    goto :goto_2

    :cond_3
    move v0, v2

    :goto_2
    and-int/2addr p3, v3

    check-cast p2, LfC;

    invoke-virtual {p2, p3, v0}, LfC;->O(IZ)Z

    move-result p3

    if-eqz p3, :cond_7

    iget-object p3, p0, Lcc;->i:LlX1;

    invoke-virtual {p2, p3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p0, Lcc;->j:Ljava/lang/Object;

    invoke-virtual {p2, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    iget-object v3, p0, Lcc;->k:Lqc;

    invoke-virtual {p2, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v5, LWB;->a:LZ81;

    if-nez v0, :cond_4

    if-ne v4, v5, :cond_5

    :cond_4
    new-instance v4, Lc3;

    const/4 v0, 0x2

    invoke-direct {v4, p3, v1, v3, v0}, Lc3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p2, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-static {p1, v4, p2}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    iget-object p3, v3, Lqc;->c:LO31;

    const-string v0, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LRc;

    iget-object p1, p1, LRc;->a:LOl1;

    invoke-virtual {p3, v1, p1}, LO31;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v5, :cond_6

    new-instance p1, Ljc;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    check-cast p1, Ljc;

    iget-object p3, p0, Lcc;->l:LwB;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p3, p1, v1, p2, v0}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_7
    invoke-virtual {p2}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
