.class public final LXo;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LnJ0;
.implements LOP1;


# instance fields
.field public a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, LXo;->a:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final J(LYP1;)V
    .locals 6

    const/4 v0, 0x2

    invoke-static {p0, v0}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v0

    iget-boolean v1, v0, Lk91;->F:Z

    if-nez v1, :cond_2

    sget-object v1, LCg2;->c:LBI1;

    if-nez v1, :cond_0

    new-instance v1, LBI1;

    invoke-direct {v1}, LBI1;-><init>()V

    sput-object v1, LCg2;->c:LBI1;

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LBI1;->a()V

    :goto_0
    sget-object v1, LCg2;->c:LBI1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    iget-object v2, v2, Landroidx/compose/ui/node/LayoutNode;->z:LcR;

    iput-object v2, v1, LBI1;->q:LcR;

    iget-wide v2, v0, Leo1;->c:J

    invoke-static {v2, v3}, LH02;->c0(J)J

    move-result-wide v2

    iput-wide v2, v1, LBI1;->p:J

    invoke-static {}, LeM;->J()LOW1;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LOW1;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v2

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    invoke-static {v0}, LeM;->c0(LOW1;)LOW1;

    move-result-object v3

    :try_start_0
    iget-object v4, p0, LXo;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {v4, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    iget-object v0, v1, LBI1;->m:LAS1;

    iget-boolean v1, v1, LBI1;->n:Z

    goto :goto_2

    :catchall_0
    move-exception p1

    invoke-static {v0, v3, v2}, LeM;->m0(LOW1;LOW1;Lkotlin/jvm/functions/Function1;)V

    throw p1

    :cond_2
    iget-object v1, v0, Lk91;->D:LAS1;

    iget-boolean v0, v0, Lk91;->E:Z

    move-object v5, v1

    move v1, v0

    move-object v0, v5

    :goto_2
    if-nez v1, :cond_3

    return-void

    :cond_3
    invoke-static {p1, v0}, LWP1;->f(LYP1;LAS1;)V

    return-void
.end method

.method public final a()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final getShouldAutoInvalidate()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final measure-3p2s80s(LpX0;LiX0;J)LoX0;
    .locals 2

    invoke-interface {p2, p3, p4}, LiX0;->P(J)Leo1;

    move-result-object p2

    iget p3, p2, Leo1;->a:I

    iget p4, p2, Leo1;->b:I

    new-instance v0, Le3;

    const/16 v1, 0xa

    invoke-direct {v0, v1, p2, p0}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    sget-object p2, Lt00;->a:Lt00;

    invoke-interface {p1, p3, p4, p2, v0}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object p1

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "BlockGraphicsLayerModifier(block="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LXo;->a:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
