.class public final LHL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LBx0;

.field public final synthetic j:LHK0;

.field public final synthetic k:LSG;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/lang/String;

.field public final synthetic n:I

.field public final synthetic o:I

.field public final synthetic p:Lkotlin/jvm/functions/Function1;

.field public final synthetic q:LjP1;

.field public final synthetic r:LTK;


# direct methods
.method public constructor <init>(LBx0;LHK0;LSG;Ljava/lang/String;Ljava/lang/String;IILkotlin/jvm/functions/Function1;LjP1;LTK;)V
    .locals 0

    iput-object p1, p0, LHL;->i:LBx0;

    iput-object p2, p0, LHL;->j:LHK0;

    iput-object p3, p0, LHL;->k:LSG;

    iput-object p4, p0, LHL;->l:Ljava/lang/String;

    iput-object p5, p0, LHL;->m:Ljava/lang/String;

    iput p6, p0, LHL;->n:I

    iput p7, p0, LHL;->o:I

    iput-object p8, p0, LHL;->p:Lkotlin/jvm/functions/Function1;

    iput-object p9, p0, LHL;->q:LjP1;

    iput-object p10, p0, LHL;->r:LTK;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    check-cast p1, LoK0;

    const-string v0, "<this>"

    iget-object v1, p0, LHL;->i:LBx0;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, v1, Ljava/util/Collection;

    if-eqz v0, :cond_0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v0

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, Lzx0;->a()LAx0;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    iget-boolean v2, v0, LAx0;->c:Z

    if-eqz v2, :cond_2

    invoke-virtual {v0}, LAx0;->next()Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    if-ltz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, LUv2;->o0()V

    const/4 p1, 0x0

    throw p1

    :cond_2
    move v0, v1

    :goto_1
    new-instance v1, LGL;

    iget-object v10, p0, LHL;->q:LjP1;

    iget-object v11, p0, LHL;->r:LTK;

    iget-object v2, p0, LHL;->i:LBx0;

    iget-object v3, p0, LHL;->j:LHK0;

    iget-object v4, p0, LHL;->k:LSG;

    iget-object v5, p0, LHL;->l:Ljava/lang/String;

    iget-object v6, p0, LHL;->m:Ljava/lang/String;

    iget v7, p0, LHL;->n:I

    iget v8, p0, LHL;->o:I

    iget-object v9, p0, LHL;->p:Lkotlin/jvm/functions/Function1;

    invoke-direct/range {v1 .. v11}, LGL;-><init>(LBx0;LHK0;LSG;Ljava/lang/String;Ljava/lang/String;IILkotlin/jvm/functions/Function1;LjP1;LTK;)V

    new-instance v2, LwB;

    const/4 v3, 0x1

    const v4, 0x3e06a802

    invoke-direct {v2, v1, v3, v4}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sget-object v1, LC10;->n:LC10;

    iget-object p1, p1, LoK0;->g:LH9;

    new-instance v3, LnK0;

    sget-object v4, LoK0;->h:LIG;

    invoke-direct {v3, v4, v1, v2}, LnK0;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;LwB;)V

    invoke-virtual {p1, v0, v3}, LH9;->a(ILxL0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
