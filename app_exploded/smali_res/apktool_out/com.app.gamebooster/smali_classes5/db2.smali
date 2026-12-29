.class public final Ldb2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lo31;

.field public final synthetic j:LF7;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(Lo31;LF7;Z)V
    .locals 0

    iput-object p1, p0, Ldb2;->i:Lo31;

    iput-object p2, p0, Ldb2;->j:LF7;

    iput-boolean p3, p0, Ldb2;->k:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    and-int/lit8 p2, p2, 0x3

    const/4 v0, 0x2

    if-ne p2, v0, :cond_1

    move-object p2, p1

    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->R()V

    goto/16 :goto_4

    :cond_1
    :goto_0
    move-object v5, p1

    check-cast v5, LfC;

    const p1, 0x5c360fd6

    invoke-virtual {v5, p1}, LfC;->Y(I)V

    iget-object p1, p0, Ldb2;->i:Lo31;

    iget p2, p1, Lo31;->b:I

    const/4 v0, 0x0

    move v7, v0

    :goto_1
    sget-object v1, Le11;->a:Le11;

    iget-object v2, p0, Ldb2;->j:LF7;

    if-ge v7, p2, :cond_6

    iget-object v3, v2, LF7;->a:Lxb2;

    invoke-interface {v3}, Lxb2;->g()Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v3, v2, LF7;->a:Lxb2;

    invoke-interface {v3}, Lxb2;->c()I

    move-result v3

    const/4 v4, 0x1

    if-ne v3, v4, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1, v7}, Lo31;->c(I)I

    move-result v3

    rem-int/lit8 v3, v3, 0xc

    goto :goto_3

    :cond_3
    :goto_2
    invoke-virtual {p1, v7}, Lo31;->c(I)I

    move-result v3

    :goto_3
    invoke-virtual {v5, v7}, LfC;->d(I)Z

    move-result v4

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v4, :cond_4

    sget-object v4, LWB;->a:LZ81;

    if-ne v6, v4, :cond_5

    :cond_4
    new-instance v6, Lt8;

    const/16 v4, 0x8

    invoke-direct {v6, v7, v4}, Lt8;-><init>(II)V

    invoke-virtual {v5, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v6, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v0, v6}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    const/4 v6, 0x0

    iget-boolean v4, p0, Ldb2;->k:Z

    invoke-static/range {v1 .. v6}, Lvb2;->m(Lh11;LF7;IZLXB;I)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_6
    invoke-virtual {v5, v0}, LfC;->p(Z)V

    iget-object p1, v2, LF7;->a:Lxb2;

    invoke-interface {p1}, Lxb2;->c()I

    move-result p1

    if-nez p1, :cond_7

    iget-object p1, v2, LF7;->a:Lxb2;

    invoke-interface {p1}, Lxb2;->g()Z

    move-result p1

    if-eqz p1, :cond_7

    sget-object p1, LgJ0;->b:LgJ0;

    invoke-static {v1, p1}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object p1

    sget p2, LAb2;->a:F

    invoke-static {p1, p2}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object p1

    sget-object p2, LTJ1;->a:LSJ1;

    sget-wide v0, Lzz;->f:J

    invoke-static {p1, v0, v1, p2}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p1

    sget p2, Lvb2;->b:F

    new-instance v0, Lcb2;

    iget-boolean v1, p0, Ldb2;->k:Z

    invoke-direct {v0, v2, v1}, Lcb2;-><init>(LF7;Z)V

    const v1, -0xc3f235d

    invoke-static {v1, v0, v5}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v1, 0x1b0

    invoke-static {p1, p2, v0, v5, v1}, Lvb2;->l(Lh11;FLwB;LXB;I)V

    :cond_7
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
