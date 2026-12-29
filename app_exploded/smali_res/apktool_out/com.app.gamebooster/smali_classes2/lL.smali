.class public final LlL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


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

.field public final synthetic r:I


# direct methods
.method public constructor <init>(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;I)V
    .locals 0

    iput-object p1, p0, LlL;->i:Ljava/lang/Long;

    iput-wide p2, p0, LlL;->j:J

    iput-object p4, p0, LlL;->k:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, LlL;->l:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, LlL;->m:Lgt;

    iput-object p7, p0, LlL;->n:LBx0;

    iput-object p8, p0, LlL;->o:LbL;

    iput-object p9, p0, LlL;->p:LjP1;

    iput-object p10, p0, LlL;->q:LTK;

    iput p11, p0, LlL;->r:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    move-object v10, p1

    check-cast v10, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LlL;->r:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v11

    iget-object v0, p0, LlL;->i:Ljava/lang/Long;

    iget-wide v1, p0, LlL;->j:J

    iget-object v3, p0, LlL;->k:Lkotlin/jvm/functions/Function1;

    iget-object v4, p0, LlL;->l:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, LlL;->m:Lgt;

    iget-object v6, p0, LlL;->n:LBx0;

    iget-object v7, p0, LlL;->o:LbL;

    iget-object v8, p0, LlL;->p:LjP1;

    iget-object v9, p0, LlL;->q:LTK;

    invoke-static/range {v0 .. v11}, LNL;->j(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
