.class public final LBL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LIe0;


# instance fields
.field public final synthetic i:Ljava/lang/Long;

.field public final synthetic j:J

.field public final synthetic k:Lkotlin/jvm/functions/Function1;

.field public final synthetic l:Lkotlin/jvm/functions/Function1;

.field public final synthetic m:Lgt;

.field public final synthetic n:LBx0;

.field public final synthetic o:LbL;

.field public final synthetic p:LjP1;

.field public final synthetic q:LTK;


# direct methods
.method public constructor <init>(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;)V
    .locals 0

    iput-object p1, p0, LBL;->i:Ljava/lang/Long;

    iput-wide p2, p0, LBL;->j:J

    iput-object p4, p0, LBL;->k:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, LBL;->l:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, LBL;->m:Lgt;

    iput-object p7, p0, LBL;->n:LBx0;

    iput-object p8, p0, LBL;->o:LbL;

    iput-object p9, p0, LBL;->p:LjP1;

    iput-object p10, p0, LBL;->q:LTK;

    const/4 p1, 0x4

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lic;

    move-object/from16 v1, p2

    check-cast v1, LLU;

    iget v1, v1, LLU;->a:I

    move-object/from16 v2, p3

    check-cast v2, LXB;

    move-object/from16 v3, p4

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    const/4 v3, 0x0

    if-nez v1, :cond_0

    move-object v14, v2

    check-cast v14, LfC;

    const v1, -0x6f77b825

    invoke-virtual {v14, v1}, LfC;->Y(I)V

    iget-object v13, v0, LBL;->q:LTK;

    const/4 v15, 0x0

    iget-object v4, v0, LBL;->i:Ljava/lang/Long;

    iget-wide v5, v0, LBL;->j:J

    iget-object v7, v0, LBL;->k:Lkotlin/jvm/functions/Function1;

    iget-object v8, v0, LBL;->l:Lkotlin/jvm/functions/Function1;

    iget-object v9, v0, LBL;->m:Lgt;

    iget-object v10, v0, LBL;->n:LBx0;

    iget-object v11, v0, LBL;->o:LbL;

    iget-object v12, v0, LBL;->p:LjP1;

    invoke-static/range {v4 .. v15}, LNL;->j(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V

    invoke-virtual {v14, v3}, LfC;->p(Z)V

    goto :goto_0

    :cond_0
    const/4 v4, 0x1

    if-ne v1, v4, :cond_1

    move-object v12, v2

    check-cast v12, LfC;

    const v1, -0x6f776fac

    invoke-virtual {v12, v1}, LfC;->Y(I)V

    iget-object v11, v0, LBL;->q:LTK;

    const/4 v13, 0x0

    iget-object v5, v0, LBL;->i:Ljava/lang/Long;

    iget-object v6, v0, LBL;->k:Lkotlin/jvm/functions/Function1;

    iget-object v7, v0, LBL;->m:Lgt;

    iget-object v8, v0, LBL;->n:LBx0;

    iget-object v9, v0, LBL;->o:LbL;

    iget-object v10, v0, LBL;->p:LjP1;

    invoke-static/range {v5 .. v13}, LRK;->a(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V

    invoke-virtual {v12, v3}, LfC;->p(Z)V

    goto :goto_0

    :cond_1
    check-cast v2, LfC;

    const v1, -0x7f708543

    invoke-virtual {v2, v1}, LfC;->Y(I)V

    invoke-virtual {v2, v3}, LfC;->p(Z)V

    :goto_0
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
