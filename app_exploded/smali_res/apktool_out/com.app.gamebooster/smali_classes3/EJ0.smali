.class public final LEJ0;
.super LsJ0;
.source "SourceFile"


# instance fields
.field public final synthetic b:LHJ0;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LHJ0;Lkotlin/jvm/functions/Function2;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LEJ0;->b:LHJ0;

    iput-object p2, p0, LEJ0;->c:Lkotlin/jvm/functions/Function2;

    invoke-direct {p0, p3}, LsJ0;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 6

    iget-object v2, p0, LEJ0;->b:LHJ0;

    iget-object p2, v2, LHJ0;->h:LCJ0;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v0

    iput-object v0, p2, LCJ0;->a:LbJ0;

    invoke-interface {p1}, LcR;->getDensity()F

    move-result v0

    iput v0, p2, LCJ0;->b:F

    invoke-interface {p1}, LcR;->d0()F

    move-result v0

    iput v0, p2, LCJ0;->c:F

    invoke-interface {p1}, LTy0;->z()Z

    move-result p1

    iget-object v0, p0, LEJ0;->c:Lkotlin/jvm/functions/Function2;

    const/4 v1, 0x0

    if-nez p1, :cond_0

    iget-object p1, v2, LHJ0;->a:Landroidx/compose/ui/node/LayoutNode;

    iget-object p1, p1, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p1, :cond_0

    iput v1, v2, LHJ0;->e:I

    iget-object p1, v2, LHJ0;->i:LzJ0;

    new-instance p2, LqE;

    invoke-direct {p2, p3, p4}, LqE;-><init>(J)V

    invoke-interface {v0, p1, p2}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, LoX0;

    iget v3, v2, LHJ0;->e:I

    new-instance v0, LDJ0;

    const/4 v5, 0x0

    move-object v4, v1

    invoke-direct/range {v0 .. v5}, LDJ0;-><init>(LoX0;LHJ0;ILoX0;I)V

    return-object v0

    :cond_0
    iput v1, v2, LHJ0;->d:I

    new-instance p1, LqE;

    invoke-direct {p1, p3, p4}, LqE;-><init>(J)V

    invoke-interface {v0, p2, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, LoX0;

    iget v3, v2, LHJ0;->d:I

    new-instance v0, LDJ0;

    const/4 v5, 0x1

    move-object v4, v1

    invoke-direct/range {v0 .. v5}, LDJ0;-><init>(LoX0;LHJ0;ILoX0;I)V

    return-object v0
.end method
