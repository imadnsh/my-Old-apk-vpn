.class public final LEh1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic A:LAS1;

.field public final synthetic i:Lh11;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:LcR;

.field public final synthetic l:Z

.field public final synthetic m:LF72;

.field public final synthetic n:LB82;

.field public final synthetic o:Lkotlin/jvm/functions/Function1;

.field public final synthetic p:Z

.field public final synthetic q:LF92;

.field public final synthetic r:LDG0;

.field public final synthetic s:LdG0;

.field public final synthetic t:Z

.field public final synthetic u:I

.field public final synthetic v:I

.field public final synthetic w:LPp2;

.field public final synthetic x:Ls31;

.field public final synthetic y:Lkotlin/jvm/functions/Function2;

.field public final synthetic z:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(Lh11;Lkotlin/jvm/functions/Function2;LcR;ZLF72;LB82;Lkotlin/jvm/functions/Function1;ZLF92;LDG0;LdG0;ZIILPp2;Ls31;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;)V
    .locals 0

    iput-object p1, p0, LEh1;->i:Lh11;

    iput-object p2, p0, LEh1;->j:Lkotlin/jvm/functions/Function2;

    iput-object p3, p0, LEh1;->k:LcR;

    iput-boolean p4, p0, LEh1;->l:Z

    iput-object p5, p0, LEh1;->m:LF72;

    iput-object p6, p0, LEh1;->n:LB82;

    iput-object p7, p0, LEh1;->o:Lkotlin/jvm/functions/Function1;

    iput-boolean p8, p0, LEh1;->p:Z

    iput-object p9, p0, LEh1;->q:LF92;

    iput-object p10, p0, LEh1;->r:LDG0;

    iput-object p11, p0, LEh1;->s:LdG0;

    iput-boolean p12, p0, LEh1;->t:Z

    iput p13, p0, LEh1;->u:I

    iput p14, p0, LEh1;->v:I

    iput-object p15, p0, LEh1;->w:LPp2;

    move-object/from16 p1, p16

    iput-object p1, p0, LEh1;->x:Ls31;

    move-object/from16 p1, p17

    iput-object p1, p0, LEh1;->y:Lkotlin/jvm/functions/Function2;

    move-object/from16 p1, p18

    iput-object p1, p0, LEh1;->z:Lkotlin/jvm/functions/Function2;

    move-object/from16 p1, p19

    iput-object p1, p0, LEh1;->A:LAS1;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, LfC;->R()V

    goto/16 :goto_2

    :cond_1
    :goto_0
    iget-object v2, v0, LEh1;->j:Lkotlin/jvm/functions/Function2;

    sget-object v3, Le11;->a:Le11;

    if-eqz v2, :cond_2

    sget-object v2, LqL;->L:LqL;

    const/4 v4, 0x1

    invoke-static {v3, v4, v2}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v5

    iget-object v2, v0, LEh1;->k:LcR;

    sget-wide v3, LIh1;->b:J

    invoke-interface {v2, v3, v4}, LcR;->n(J)F

    move-result v7

    const/4 v9, 0x0

    const/16 v10, 0xd

    const/4 v6, 0x0

    const/4 v8, 0x0

    invoke-static/range {v5 .. v10}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v3

    :cond_2
    iget-object v2, v0, LEh1;->i:Lh11;

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    const v3, 0x7f1300b9

    invoke-static {v1, v3}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v3

    sget v4, LS72;->b:F

    iget-boolean v4, v0, LEh1;->l:Z

    if-eqz v4, :cond_3

    new-instance v4, La7;

    const/16 v5, 0x8

    invoke-direct {v4, v3, v5}, La7;-><init>(Ljava/lang/String;I)V

    const/4 v3, 0x0

    invoke-static {v2, v3, v4}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    :cond_3
    sget v3, LBh1;->c:F

    sget v4, LBh1;->b:F

    invoke-static {v2, v3, v4}, Landroidx/compose/foundation/layout/b;->a(Lh11;FF)Lh11;

    move-result-object v3

    new-instance v14, LAX1;

    iget-object v2, v0, LEh1;->m:LF72;

    iget-boolean v4, v0, LEh1;->l:Z

    if-eqz v4, :cond_4

    iget-wide v5, v2, LF72;->j:J

    goto :goto_1

    :cond_4
    iget-wide v5, v2, LF72;->i:J

    :goto_1
    invoke-direct {v14, v5, v6}, LAX1;-><init>(J)V

    new-instance v15, LDh1;

    iget-object v5, v0, LEh1;->z:Lkotlin/jvm/functions/Function2;

    iget-object v6, v0, LEh1;->A:LAS1;

    iget-object v7, v0, LEh1;->n:LB82;

    iget-boolean v8, v0, LEh1;->p:Z

    iget-boolean v9, v0, LEh1;->t:Z

    iget-object v11, v0, LEh1;->w:LPp2;

    iget-object v13, v0, LEh1;->x:Ls31;

    iget-object v10, v0, LEh1;->j:Lkotlin/jvm/functions/Function2;

    iget-object v12, v0, LEh1;->y:Lkotlin/jvm/functions/Function2;

    move-object/from16 v25, v2

    move/from16 v21, v4

    move-object/from16 v24, v5

    move-object/from16 v26, v6

    move-object/from16 v16, v7

    move/from16 v17, v8

    move/from16 v18, v9

    move-object/from16 v22, v10

    move-object/from16 v19, v11

    move-object/from16 v23, v12

    move-object/from16 v20, v13

    invoke-direct/range {v15 .. v26}, LDh1;-><init>(LB82;ZZLPp2;Ls31;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LF72;LAS1;)V

    const v2, -0x2d23ebe6

    invoke-static {v2, v15, v1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v15

    move/from16 v4, v17

    const/16 v17, 0x0

    move/from16 v8, v18

    const/16 v18, 0x1000

    iget-object v2, v0, LEh1;->o:Lkotlin/jvm/functions/Function1;

    iget-object v5, v0, LEh1;->q:LF92;

    iget-object v6, v0, LEh1;->r:LDG0;

    iget-object v7, v0, LEh1;->s:LdG0;

    iget v9, v0, LEh1;->u:I

    iget v10, v0, LEh1;->v:I

    const/4 v12, 0x0

    move-object/from16 v11, v16

    move-object/from16 v16, v1

    move-object v1, v11

    move-object/from16 v11, v19

    invoke-static/range {v1 .. v18}, Len;->a(LB82;Lkotlin/jvm/functions/Function1;Lh11;ZLF92;LDG0;LdG0;ZIILPp2;Lkotlin/jvm/functions/Function1;Ls31;LAX1;LwB;LXB;II)V

    :goto_2
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
