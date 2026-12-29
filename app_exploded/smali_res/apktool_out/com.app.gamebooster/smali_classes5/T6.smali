.class public final LT6;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LwB;

.field public final synthetic j:Lh11;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;

.field public final synthetic l:Lkotlin/jvm/functions/Function2;

.field public final synthetic m:LAS1;

.field public final synthetic n:J

.field public final synthetic o:F

.field public final synthetic p:J

.field public final synthetic q:J

.field public final synthetic r:J

.field public final synthetic s:J


# direct methods
.method public constructor <init>(LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JFJJJJI)V
    .locals 0

    iput-object p1, p0, LT6;->i:LwB;

    iput-object p2, p0, LT6;->j:Lh11;

    iput-object p3, p0, LT6;->k:Lkotlin/jvm/functions/Function2;

    iput-object p4, p0, LT6;->l:Lkotlin/jvm/functions/Function2;

    iput-object p5, p0, LT6;->m:LAS1;

    iput-wide p6, p0, LT6;->n:J

    iput p8, p0, LT6;->o:F

    iput-wide p9, p0, LT6;->p:J

    iput-wide p11, p0, LT6;->q:J

    iput-wide p13, p0, LT6;->r:J

    move-wide p1, p15

    iput-wide p1, p0, LT6;->s:J

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v17, p1

    check-cast v17, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    const/4 v1, 0x7

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v18

    iget-object v1, v0, LT6;->i:LwB;

    iget-object v2, v0, LT6;->j:Lh11;

    iget-object v3, v0, LT6;->k:Lkotlin/jvm/functions/Function2;

    iget-object v4, v0, LT6;->l:Lkotlin/jvm/functions/Function2;

    iget-object v5, v0, LT6;->m:LAS1;

    iget-wide v6, v0, LT6;->n:J

    iget v8, v0, LT6;->o:F

    iget-wide v9, v0, LT6;->p:J

    iget-wide v11, v0, LT6;->q:J

    iget-wide v13, v0, LT6;->r:J

    move-object v15, v1

    move-object/from16 v16, v2

    iget-wide v1, v0, LT6;->s:J

    move-wide/from16 v19, v1

    move-object v1, v15

    move-object/from16 v2, v16

    move-wide/from16 v15, v19

    invoke-static/range {v1 .. v18}, Ld7;->a(LwB;Lh11;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LAS1;JFJJJJLXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
