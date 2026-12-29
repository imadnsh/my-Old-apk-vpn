.class public final synthetic LkG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:LwB;

.field public final synthetic b:LeN0;

.field public final synthetic c:LF92;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Le82;

.field public final synthetic g:LB82;

.field public final synthetic h:LPp2;

.field public final synthetic i:Lh11;

.field public final synthetic j:Lh11;

.field public final synthetic k:Lh11;

.field public final synthetic l:Lh11;

.field public final synthetic m:Lxq;

.field public final synthetic n:Lq82;

.field public final synthetic o:Z

.field public final synthetic p:Lkotlin/jvm/functions/Function1;

.field public final synthetic q:Lvd1;

.field public final synthetic r:LcR;


# direct methods
.method public synthetic constructor <init>(LwB;LeN0;LF92;IILe82;LB82;LPp2;Lh11;Lh11;Lh11;Lh11;Lxq;Lq82;ZLkotlin/jvm/functions/Function1;Lvd1;LcR;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LkG;->a:LwB;

    iput-object p2, p0, LkG;->b:LeN0;

    iput-object p3, p0, LkG;->c:LF92;

    iput p4, p0, LkG;->d:I

    iput p5, p0, LkG;->e:I

    iput-object p6, p0, LkG;->f:Le82;

    iput-object p7, p0, LkG;->g:LB82;

    iput-object p8, p0, LkG;->h:LPp2;

    iput-object p9, p0, LkG;->i:Lh11;

    iput-object p10, p0, LkG;->j:Lh11;

    iput-object p11, p0, LkG;->k:Lh11;

    iput-object p12, p0, LkG;->l:Lh11;

    iput-object p13, p0, LkG;->m:Lxq;

    iput-object p14, p0, LkG;->n:Lq82;

    iput-boolean p15, p0, LkG;->o:Z

    move-object/from16 p1, p16

    iput-object p1, p0, LkG;->p:Lkotlin/jvm/functions/Function1;

    move-object/from16 p1, p17

    iput-object p1, p0, LkG;->q:Lvd1;

    move-object/from16 p1, p18

    iput-object p1, p0, LkG;->r:LcR;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eq v3, v4, :cond_0

    move v3, v5

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    and-int/2addr v2, v5

    check-cast v1, LfC;

    invoke-virtual {v1, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v3, LeG;

    iget-object v4, v0, LkG;->b:LeN0;

    iget-object v5, v0, LkG;->c:LF92;

    iget v6, v0, LkG;->d:I

    iget v7, v0, LkG;->e:I

    iget-object v8, v0, LkG;->f:Le82;

    iget-object v9, v0, LkG;->g:LB82;

    iget-object v10, v0, LkG;->h:LPp2;

    iget-object v11, v0, LkG;->i:Lh11;

    iget-object v12, v0, LkG;->j:Lh11;

    iget-object v13, v0, LkG;->k:Lh11;

    iget-object v14, v0, LkG;->l:Lh11;

    iget-object v15, v0, LkG;->m:Lxq;

    iget-object v2, v0, LkG;->n:Lq82;

    move-object/from16 v16, v2

    iget-boolean v2, v0, LkG;->o:Z

    move/from16 v17, v2

    iget-object v2, v0, LkG;->p:Lkotlin/jvm/functions/Function1;

    move-object/from16 v18, v2

    iget-object v2, v0, LkG;->q:Lvd1;

    move-object/from16 v19, v2

    iget-object v2, v0, LkG;->r:LcR;

    move-object/from16 v20, v2

    invoke-direct/range {v3 .. v20}, LeG;-><init>(LeN0;LF92;IILe82;LB82;LPp2;Lh11;Lh11;Lh11;Lh11;Lxq;Lq82;ZLkotlin/jvm/functions/Function1;Lvd1;LcR;)V

    const v2, -0x2a4ac0e

    invoke-static {v2, v3, v1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    const/4 v3, 0x6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-object v4, v0, LkG;->a:LwB;

    invoke-virtual {v4, v2, v1, v3}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, LfC;->R()V

    :goto_1
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
