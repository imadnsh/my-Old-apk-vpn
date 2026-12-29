.class public final LAh1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:LBh1;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;

.field public final synthetic l:Z

.field public final synthetic m:Z

.field public final synthetic n:LPp2;

.field public final synthetic o:LSx0;

.field public final synthetic p:Z

.field public final synthetic q:Lkotlin/jvm/functions/Function2;

.field public final synthetic r:Lkotlin/jvm/functions/Function2;

.field public final synthetic s:Lkotlin/jvm/functions/Function2;

.field public final synthetic t:LF72;

.field public final synthetic u:Lrk1;

.field public final synthetic v:LwB;

.field public final synthetic w:I


# direct methods
.method public constructor <init>(LBh1;Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLPp2;LSx0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LF72;Lrk1;LwB;I)V
    .locals 0

    iput-object p1, p0, LAh1;->i:LBh1;

    iput-object p2, p0, LAh1;->j:Ljava/lang/String;

    iput-object p3, p0, LAh1;->k:Lkotlin/jvm/functions/Function2;

    iput-boolean p4, p0, LAh1;->l:Z

    iput-boolean p5, p0, LAh1;->m:Z

    iput-object p6, p0, LAh1;->n:LPp2;

    iput-object p7, p0, LAh1;->o:LSx0;

    iput-boolean p8, p0, LAh1;->p:Z

    iput-object p9, p0, LAh1;->q:Lkotlin/jvm/functions/Function2;

    iput-object p10, p0, LAh1;->r:Lkotlin/jvm/functions/Function2;

    iput-object p11, p0, LAh1;->s:Lkotlin/jvm/functions/Function2;

    iput-object p12, p0, LAh1;->t:LF72;

    iput-object p13, p0, LAh1;->u:Lrk1;

    iput-object p14, p0, LAh1;->v:LwB;

    iput p15, p0, LAh1;->w:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v15, p1

    check-cast v15, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    iget v1, v0, LAh1;->w:I

    or-int/lit8 v1, v1, 0x1

    invoke-static {v1}, LCg2;->r0(I)I

    move-result v16

    iget-object v1, v0, LAh1;->i:LBh1;

    iget-object v2, v0, LAh1;->j:Ljava/lang/String;

    iget-object v3, v0, LAh1;->k:Lkotlin/jvm/functions/Function2;

    iget-boolean v4, v0, LAh1;->l:Z

    iget-boolean v5, v0, LAh1;->m:Z

    iget-object v6, v0, LAh1;->n:LPp2;

    iget-object v7, v0, LAh1;->o:LSx0;

    iget-boolean v8, v0, LAh1;->p:Z

    iget-object v9, v0, LAh1;->q:Lkotlin/jvm/functions/Function2;

    iget-object v10, v0, LAh1;->r:Lkotlin/jvm/functions/Function2;

    iget-object v11, v0, LAh1;->s:Lkotlin/jvm/functions/Function2;

    iget-object v12, v0, LAh1;->t:LF72;

    iget-object v13, v0, LAh1;->u:Lrk1;

    iget-object v14, v0, LAh1;->v:LwB;

    invoke-virtual/range {v1 .. v16}, LBh1;->b(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLPp2;LSx0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;LF72;Lrk1;LwB;LXB;I)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
