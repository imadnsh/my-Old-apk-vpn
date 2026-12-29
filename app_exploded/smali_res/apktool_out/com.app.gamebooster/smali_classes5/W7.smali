.class public final LW7;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Lte0;

.field public final synthetic j:LwB;

.field public final synthetic k:Lh11;

.field public final synthetic l:Lkotlin/jvm/functions/Function2;

.field public final synthetic m:Lkotlin/jvm/functions/Function2;

.field public final synthetic n:Lkotlin/jvm/functions/Function2;

.field public final synthetic o:LAS1;

.field public final synthetic p:J

.field public final synthetic q:J

.field public final synthetic r:J

.field public final synthetic s:J

.field public final synthetic t:F

.field public final synthetic u:LCT;


# direct methods
.method public constructor <init>(Lte0;LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JJJJFLCT;I)V
    .locals 0

    iput-object p1, p0, LW7;->i:Lte0;

    iput-object p2, p0, LW7;->j:LwB;

    iput-object p3, p0, LW7;->k:Lh11;

    iput-object p4, p0, LW7;->l:Lkotlin/jvm/functions/Function2;

    iput-object p5, p0, LW7;->m:Lkotlin/jvm/functions/Function2;

    iput-object p6, p0, LW7;->n:Lkotlin/jvm/functions/Function2;

    iput-object p7, p0, LW7;->o:LAS1;

    iput-wide p8, p0, LW7;->p:J

    iput-wide p10, p0, LW7;->q:J

    iput-wide p12, p0, LW7;->r:J

    iput-wide p14, p0, LW7;->s:J

    move/from16 p1, p16

    iput p1, p0, LW7;->t:F

    move-object/from16 p1, p17

    iput-object p1, p0, LW7;->u:LCT;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v18, p1

    check-cast v18, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    const/16 v1, 0x31

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v19

    iget-object v1, v0, LW7;->i:Lte0;

    iget-object v2, v0, LW7;->j:LwB;

    iget-object v3, v0, LW7;->k:Lh11;

    iget-object v4, v0, LW7;->l:Lkotlin/jvm/functions/Function2;

    iget-object v5, v0, LW7;->m:Lkotlin/jvm/functions/Function2;

    iget-object v6, v0, LW7;->n:Lkotlin/jvm/functions/Function2;

    iget-object v7, v0, LW7;->o:LAS1;

    iget-wide v8, v0, LW7;->p:J

    iget-wide v10, v0, LW7;->q:J

    iget-wide v12, v0, LW7;->r:J

    iget-wide v14, v0, LW7;->s:J

    move-object/from16 v16, v1

    iget v1, v0, LW7;->t:F

    move/from16 v17, v1

    iget-object v1, v0, LW7;->u:LCT;

    move/from16 v20, v17

    move-object/from16 v17, v1

    move-object/from16 v1, v16

    move/from16 v16, v20

    invoke-static/range {v1 .. v19}, Lth0;->a(Lte0;LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JJJJFLCT;LXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
