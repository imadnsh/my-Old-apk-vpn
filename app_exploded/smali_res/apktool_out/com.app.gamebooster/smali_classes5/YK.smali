.class public final LYK;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LAS1;

.field public final synthetic j:LTK;

.field public final synthetic k:F

.field public final synthetic l:LwB;

.field public final synthetic m:Lkotlin/jvm/functions/Function2;

.field public final synthetic n:LwB;


# direct methods
.method public constructor <init>(LAS1;LTK;FLwB;Lkotlin/jvm/functions/Function2;LwB;)V
    .locals 0

    iput-object p1, p0, LYK;->i:LAS1;

    iput-object p2, p0, LYK;->j:LTK;

    iput p3, p0, LYK;->k:F

    iput-object p4, p0, LYK;->l:LwB;

    iput-object p5, p0, LYK;->m:Lkotlin/jvm/functions/Function2;

    iput-object p6, p0, LYK;->n:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    move-object v6, p1

    check-cast v6, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    and-int/lit8 p1, p1, 0x3

    const/4 p2, 0x2

    if-ne p1, p2, :cond_1

    move-object p1, v6

    check-cast p1, LfC;

    invoke-virtual {p1}, LfC;->A()Z

    move-result p2

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    sget p1, LOL;->b:F

    invoke-static {p1}, Landroidx/compose/foundation/layout/b;->k(F)Lh11;

    move-result-object p1

    const/4 p2, 0x0

    sget v0, LOL;->a:F

    const/4 v1, 0x1

    invoke-static {p1, p2, v0, v1}, Landroidx/compose/foundation/layout/b;->g(Lh11;FFI)Lh11;

    move-result-object v0

    iget-object p1, p0, LYK;->j:LTK;

    iget-wide v2, p1, LTK;->a:J

    new-instance p1, Ld3;

    iget-object p2, p0, LYK;->n:LwB;

    const/4 v1, 0x3

    iget-object v4, p0, LYK;->l:LwB;

    iget-object v5, p0, LYK;->m:Lkotlin/jvm/functions/Function2;

    invoke-direct {p1, v4, v5, p2, v1}, Ld3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const p2, -0x65b2947b

    invoke-static {p2, p1, v6}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v5

    const v7, 0xc00006

    iget-object v1, p0, LYK;->i:LAS1;

    iget v4, p0, LYK;->k:F

    invoke-static/range {v0 .. v7}, LG32;->a(Lh11;LAS1;JFLwB;LXB;I)V

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
