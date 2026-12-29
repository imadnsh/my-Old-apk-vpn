.class public final LCL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:Ljava/lang/Long;

.field public final synthetic j:J

.field public final synthetic k:I

.field public final synthetic l:Lkotlin/jvm/functions/Function1;

.field public final synthetic m:Lkotlin/jvm/functions/Function1;

.field public final synthetic n:Lgt;

.field public final synthetic o:LBx0;

.field public final synthetic p:LbL;

.field public final synthetic q:LjP1;

.field public final synthetic r:LTK;

.field public final synthetic s:I


# direct methods
.method public constructor <init>(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;I)V
    .locals 0

    iput-object p1, p0, LCL;->i:Ljava/lang/Long;

    iput-wide p2, p0, LCL;->j:J

    iput p4, p0, LCL;->k:I

    iput-object p5, p0, LCL;->l:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, LCL;->m:Lkotlin/jvm/functions/Function1;

    iput-object p7, p0, LCL;->n:Lgt;

    iput-object p8, p0, LCL;->o:LBx0;

    iput-object p9, p0, LCL;->p:LbL;

    iput-object p10, p0, LCL;->q:LjP1;

    iput-object p11, p0, LCL;->r:LTK;

    iput p12, p0, LCL;->s:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    move-object v11, p1

    check-cast v11, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LCL;->s:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LCg2;->r0(I)I

    move-result v12

    iget-object v0, p0, LCL;->i:Ljava/lang/Long;

    iget-wide v1, p0, LCL;->j:J

    iget v3, p0, LCL;->k:I

    iget-object v4, p0, LCL;->l:Lkotlin/jvm/functions/Function1;

    iget-object v5, p0, LCL;->m:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, LCL;->n:Lgt;

    iget-object v7, p0, LCL;->o:LBx0;

    iget-object v8, p0, LCL;->p:LbL;

    iget-object v9, p0, LCL;->q:LjP1;

    iget-object v10, p0, LCL;->r:LTK;

    invoke-static/range {v0 .. v12}, LNL;->k(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lgt;LBx0;LbL;LjP1;LTK;LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
