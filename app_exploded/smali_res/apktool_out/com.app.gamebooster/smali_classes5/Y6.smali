.class public final LY6;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;

.field public final synthetic k:LAS1;

.field public final synthetic l:J

.field public final synthetic m:F

.field public final synthetic n:J

.field public final synthetic o:J

.field public final synthetic p:J

.field public final synthetic q:Lkotlin/jvm/functions/Function2;

.field public final synthetic r:LwB;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JFJJJLkotlin/jvm/functions/Function2;LwB;)V
    .locals 0

    iput-object p1, p0, LY6;->i:Lkotlin/jvm/functions/Function2;

    iput-object p2, p0, LY6;->j:Lkotlin/jvm/functions/Function2;

    iput-object p3, p0, LY6;->k:LAS1;

    iput-wide p4, p0, LY6;->l:J

    iput p6, p0, LY6;->m:F

    iput-wide p7, p0, LY6;->n:J

    iput-wide p9, p0, LY6;->o:J

    iput-wide p11, p0, LY6;->p:J

    iput-object p13, p0, LY6;->q:Lkotlin/jvm/functions/Function2;

    iput-object p14, p0, LY6;->r:LwB;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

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

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v2, LX6;

    iget-object v3, v0, LY6;->r:LwB;

    const/4 v4, 0x1

    iget-object v5, v0, LY6;->q:Lkotlin/jvm/functions/Function2;

    invoke-direct {v2, v5, v3, v4}, LX6;-><init>(Lkotlin/jvm/functions/Function2;LwB;I)V

    const v3, 0x455a457c

    invoke-static {v3, v2, v1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v2

    sget v3, LDT;->a:I

    const/16 v3, 0x1a

    invoke-static {v1, v3}, LMz;->c(LXB;I)J

    move-result-wide v9

    iget-wide v3, v0, LY6;->p:J

    const/16 v18, 0x6

    move-object/from16 v17, v1

    move-object v1, v2

    const/4 v2, 0x0

    move-wide v15, v3

    iget-object v3, v0, LY6;->i:Lkotlin/jvm/functions/Function2;

    iget-object v4, v0, LY6;->j:Lkotlin/jvm/functions/Function2;

    iget-object v5, v0, LY6;->k:LAS1;

    iget-wide v6, v0, LY6;->l:J

    iget v8, v0, LY6;->m:F

    iget-wide v11, v0, LY6;->n:J

    iget-wide v13, v0, LY6;->o:J

    invoke-static/range {v1 .. v18}, Ld7;->a(LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JFJJJJLXB;I)V

    :goto_1
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
