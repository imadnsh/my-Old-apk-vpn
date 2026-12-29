.class public final LsL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LBx0;

.field public final synthetic j:Lgt;

.field public final synthetic k:Ljt;

.field public final synthetic l:Lkotlin/jvm/functions/Function1;

.field public final synthetic m:Let;

.field public final synthetic n:Ljava/lang/Long;

.field public final synthetic o:LbL;

.field public final synthetic p:LjP1;

.field public final synthetic q:LTK;


# direct methods
.method public constructor <init>(LBx0;Lgt;Ljt;Lkotlin/jvm/functions/Function1;Let;Ljava/lang/Long;LbL;LjP1;LTK;)V
    .locals 0

    iput-object p1, p0, LsL;->i:LBx0;

    iput-object p2, p0, LsL;->j:Lgt;

    iput-object p3, p0, LsL;->k:Ljt;

    iput-object p4, p0, LsL;->l:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, LsL;->m:Let;

    iput-object p6, p0, LsL;->n:Ljava/lang/Long;

    iput-object p7, p0, LsL;->o:LbL;

    iput-object p8, p0, LsL;->p:LjP1;

    iput-object p9, p0, LsL;->q:LTK;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    check-cast p1, LqM0;

    sget v0, LNL;->a:F

    iget-object v0, p0, LsL;->i:LBx0;

    iget v1, v0, Lzx0;->b:I

    iget v0, v0, Lzx0;->a:I

    sub-int/2addr v1, v0

    const/4 v0, 0x1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0xc

    new-instance v2, LrL;

    iget-object v9, p0, LsL;->p:LjP1;

    iget-object v10, p0, LsL;->q:LTK;

    iget-object v3, p0, LsL;->j:Lgt;

    iget-object v4, p0, LsL;->k:Ljt;

    iget-object v5, p0, LsL;->l:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, LsL;->m:Let;

    iget-object v7, p0, LsL;->n:Ljava/lang/Long;

    iget-object v8, p0, LsL;->o:LbL;

    invoke-direct/range {v2 .. v10}, LrL;-><init>(Lgt;Ljt;Lkotlin/jvm/functions/Function1;Let;Ljava/lang/Long;LbL;LjP1;LTK;)V

    new-instance v3, LwB;

    const v4, 0x43cde265

    invoke-direct {v3, v2, v0, v4}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-static {p1, v1, v3}, LqM0;->n(LqM0;ILwB;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
