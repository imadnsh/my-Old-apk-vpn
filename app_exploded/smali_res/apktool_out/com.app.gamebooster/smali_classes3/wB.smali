.class public final LwB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;
.implements LHe0;
.implements LIe0;
.implements LJe0;
.implements LKe0;
.implements LLe0;
.implements LMe0;
.implements LNe0;
.implements Lue0;
.implements Lve0;
.implements Lwe0;
.implements Lxe0;
.implements Lye0;
.implements Lze0;
.implements LAe0;
.implements LBe0;
.implements LCe0;
.implements LEe0;
.implements LFe0;


# instance fields
.field public final a:I

.field public final b:Z

.field public c:Ljava/lang/Object;

.field public d:LND1;

.field public e:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/lang/Object;ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p3, p0, LwB;->a:I

    iput-boolean p2, p0, LwB;->b:Z

    iput-object p1, p0, LwB;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(LXB;I)Ljava/lang/Object;
    .locals 8

    check-cast p1, LfC;

    iget v0, p0, LwB;->a:I

    invoke-virtual {p1, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p0, p1}, LwB;->h(LXB;)V

    invoke-virtual {p1, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-static {v1, v2}, LFB1;->P(II)I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0, v2}, LFB1;->P(II)I

    move-result v0

    :goto_0
    or-int/2addr p2, v0

    iget-object v0, p0, LwB;->c:Ljava/lang/Object;

    const-string v2, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v0}, LCg2;->p(ILjava/lang/Object;)V

    check-cast v0, Lkotlin/jvm/functions/Function2;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_1

    new-instance v0, LvB;

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v1, 0x2

    const-class v3, LwB;

    const-string v4, "invoke"

    const-string v5, "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;"

    move-object v2, p0

    invoke-direct/range {v0 .. v7}, LvB;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    iput-object v0, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1
    return-object p2
.end method

.method public final b(Ljava/lang/Object;LXB;I)Ljava/lang/Object;
    .locals 3

    check-cast p2, LfC;

    iget v0, p0, LwB;->a:I

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p0, p2}, LwB;->h(LXB;)V

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-static {v0, v1}, LFB1;->P(II)I

    move-result v0

    goto :goto_0

    :cond_0
    invoke-static {v1, v1}, LFB1;->P(II)I

    move-result v0

    :goto_0
    or-int/2addr v0, p3

    iget-object v1, p0, LwB;->c:Ljava/lang/Object;

    const-string v2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x3

    invoke-static {v2, v1}, LCg2;->p(ILjava/lang/Object;)V

    check-cast v1, LHe0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, p1, p2, v0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_1

    new-instance v1, Lyd;

    const/4 v2, 0x2

    invoke-direct {v1, p0, p1, p3, v2}, Lyd;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v1, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1
    return-object v0
.end method

.method public final c(Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;
    .locals 10

    move-object/from16 v8, p6

    check-cast v8, LfC;

    iget v0, p0, LwB;->a:I

    invoke-virtual {v8, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p0, v8}, LwB;->h(LXB;)V

    invoke-virtual {v8, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x6

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-static {v0, v2}, LFB1;->P(II)I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0, v2}, LFB1;->P(II)I

    move-result v0

    :goto_0
    or-int v0, p7, v0

    iget-object v2, p0, LwB;->c:Ljava/lang/Object;

    const-string v3, "null cannot be cast to non-null type kotlin.Function8<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v3, 0x8

    invoke-static {v3, v2}, LCg2;->p(ILjava/lang/Object;)V

    check-cast v2, LMe0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    move-object v7, p5

    invoke-interface/range {v2 .. v9}, LMe0;->k(Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LfC;Ljava/lang/Integer;)Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v8}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_1

    new-instance v0, LtB;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LtB;-><init>(LwB;Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1
    return-object v9
.end method

.method public final d(Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;
    .locals 3

    check-cast p3, LfC;

    iget v0, p0, LwB;->a:I

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p0, p3}, LwB;->h(LXB;)V

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    invoke-static {v1, v1}, LFB1;->P(II)I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0, v1}, LFB1;->P(II)I

    move-result v0

    :goto_0
    or-int/2addr v0, p4

    iget-object v1, p0, LwB;->c:Ljava/lang/Object;

    const-string v2, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x4

    invoke-static {v2, v1}, LCg2;->p(ILjava/lang/Object;)V

    check-cast v1, LIe0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v1, p1, p2, p3, v0}, LIe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_1

    new-instance v1, LKa;

    invoke-direct {v1, p0, p1, p2, p4}, LKa;-><init>(LwB;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v1, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1
    return-object v0
.end method

.method public final f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;
    .locals 10

    move-object v8, p4

    check-cast v8, LfC;

    iget v0, p0, LwB;->a:I

    invoke-virtual {v8, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p0, v8}, LwB;->h(LXB;)V

    invoke-virtual {v8, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x3

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-static {v0, v1}, LFB1;->P(II)I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0, v1}, LFB1;->P(II)I

    move-result v0

    :goto_0
    or-int/2addr v0, p5

    iget-object v1, p0, LwB;->c:Ljava/lang/Object;

    const-string v2, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"

    invoke-static {v1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x5

    invoke-static {v2, v1}, LCg2;->p(ILjava/lang/Object;)V

    move-object v4, v1

    check-cast v4, LJe0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    invoke-interface/range {v4 .. v9}, LJe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v8}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_1

    new-instance v0, LuB;

    const/4 v2, 0x0

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    move v1, p5

    invoke-direct/range {v0 .. v6}, LuB;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1
    return-object v9
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;
    .locals 9

    move-object v7, p5

    check-cast v7, LfC;

    iget v0, p0, LwB;->a:I

    invoke-virtual {v7, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p0, v7}, LwB;->h(LXB;)V

    invoke-virtual {v7, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x4

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-static {v0, v2}, LFB1;->P(II)I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {v0, v2}, LFB1;->P(II)I

    move-result v0

    :goto_0
    or-int/2addr v0, p6

    iget-object v2, p0, LwB;->c:Ljava/lang/Object;

    const-string v3, "null cannot be cast to non-null type kotlin.Function6<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x6

    invoke-static {v3, v2}, LCg2;->p(ILjava/lang/Object;)V

    check-cast v2, LKe0;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    invoke-interface/range {v2 .. v8}, LKe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v7}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_1

    new-instance v0, LsB;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move v6, p6

    invoke-direct/range {v0 .. v6}, LsB;-><init>(LwB;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1
    return-object v8
.end method

.method public final h(LXB;)V
    .locals 4

    iget-boolean v0, p0, LwB;->b:Z

    if-eqz v0, :cond_4

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->x()LND1;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, v0, LND1;->b:I

    or-int/lit8 p1, p1, 0x1

    iput p1, v0, LND1;->b:I

    iget-object p1, p0, LwB;->d:LND1;

    invoke-static {p1, v0}, LFB1;->z0(LND1;LND1;)Z

    move-result p1

    if-eqz p1, :cond_0

    iput-object v0, p0, LwB;->d:LND1;

    return-void

    :cond_0
    iget-object p1, p0, LwB;->e:Ljava/util/ArrayList;

    if-nez p1, :cond_1

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LwB;->e:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_3

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LND1;

    invoke-static {v3, v0}, LFB1;->z0(LND1;LND1;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {p1, v2, v0}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    return-void
.end method

.method public final i(LGe0;)V
    .locals 5

    iget-object v0, p0, LwB;->c:Ljava/lang/Object;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LwB;->c:Ljava/lang/Object;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iput-object p1, p0, LwB;->c:Ljava/lang/Object;

    if-nez v0, :cond_5

    iget-boolean p1, p0, LwB;->b:Z

    if-eqz p1, :cond_5

    iget-object p1, p0, LwB;->d:LND1;

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    iget-object v2, p1, LND1;->a:LLC;

    if-eqz v2, :cond_1

    invoke-virtual {v2, p1, v0}, LLC;->r(LND1;Ljava/lang/Object;)Llz0;

    :cond_1
    iput-object v0, p0, LwB;->d:LND1;

    :cond_2
    iget-object p1, p0, LwB;->e:Ljava/util/ArrayList;

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v2

    :goto_1
    if-ge v1, v2, :cond_4

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LND1;

    iget-object v4, v3, LND1;->a:LLC;

    if-eqz v4, :cond_3

    invoke-virtual {v4, v3, v0}, LLC;->r(LND1;Ljava/lang/Object;)Llz0;

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    :cond_5
    return-void
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, LwB;->a(LXB;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p2, LXB;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    move-result p3

    invoke-virtual {p0, p1, p2, p3}, LwB;->b(Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 3
    check-cast p3, LXB;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result p4

    invoke-virtual {p0, p1, p2, p3, p4}, LwB;->d(Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 4
    move-object v4, p4

    check-cast v4, LXB;

    check-cast p5, Ljava/lang/Number;

    invoke-virtual {p5}, Ljava/lang/Number;->intValue()I

    move-result v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-virtual/range {v0 .. v5}, LwB;->f(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 5
    move-object v5, p5

    check-cast v5, LXB;

    check-cast p6, Ljava/lang/Number;

    invoke-virtual {p6}, Ljava/lang/Number;->intValue()I

    move-result v6

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v6}, LwB;->g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic k(Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LfC;Ljava/lang/Integer;)Ljava/lang/Object;
    .locals 8

    invoke-virtual {p7}, Ljava/lang/Number;->intValue()I

    move-result v7

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v7}, LwB;->c(Ljava/lang/Object;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;LXB;I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
