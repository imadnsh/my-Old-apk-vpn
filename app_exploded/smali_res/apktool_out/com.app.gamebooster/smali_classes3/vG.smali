.class public final LvG;
.super Ll11;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ll11;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0081\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LvG;",
        "Ll11;",
        "LzG;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:LMd2;

.field public final b:LB82;

.field public final c:LeN0;

.field public final d:Z

.field public final e:Z

.field public final f:Lvd1;

.field public final g:Lq82;

.field public final h:LZr0;

.field public final i:LZa0;


# direct methods
.method public constructor <init>(LMd2;LB82;LeN0;ZZLvd1;Lq82;LZr0;LZa0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvG;->a:LMd2;

    iput-object p2, p0, LvG;->b:LB82;

    iput-object p3, p0, LvG;->c:LeN0;

    iput-boolean p4, p0, LvG;->d:Z

    iput-boolean p5, p0, LvG;->e:Z

    iput-object p6, p0, LvG;->f:Lvd1;

    iput-object p7, p0, LvG;->g:Lq82;

    iput-object p8, p0, LvG;->h:LZr0;

    iput-object p9, p0, LvG;->i:LZa0;

    return-void
.end method


# virtual methods
.method public final create()Lg11;
    .locals 4

    new-instance v0, LzG;

    invoke-direct {v0}, LLQ;-><init>()V

    iget-object v1, p0, LvG;->a:LMd2;

    iput-object v1, v0, LzG;->c:LMd2;

    iget-object v1, p0, LvG;->b:LB82;

    iput-object v1, v0, LzG;->d:LB82;

    iget-object v1, p0, LvG;->c:LeN0;

    iput-object v1, v0, LzG;->e:LeN0;

    iget-boolean v1, p0, LvG;->d:Z

    iput-boolean v1, v0, LzG;->f:Z

    iget-boolean v1, p0, LvG;->e:Z

    iput-boolean v1, v0, LzG;->g:Z

    iget-object v1, p0, LvG;->f:Lvd1;

    iput-object v1, v0, LzG;->h:Lvd1;

    iget-object v1, p0, LvG;->g:Lq82;

    iput-object v1, v0, LzG;->i:Lq82;

    iget-object v2, p0, LvG;->h:LZr0;

    iput-object v2, v0, LzG;->j:LZr0;

    iget-object v2, p0, LvG;->i:LZa0;

    iput-object v2, v0, LzG;->k:LZa0;

    new-instance v2, LwG;

    const/4 v3, 0x4

    invoke-direct {v2, v0, v3}, LwG;-><init>(LzG;I)V

    iput-object v2, v1, Lq82;->g:Lte0;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto/16 :goto_1

    :cond_0
    instance-of v0, p1, LvG;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, LvG;

    iget-object v0, p0, LvG;->a:LMd2;

    iget-object v1, p1, LvG;->a:LMd2;

    invoke-virtual {v0, v1}, LMd2;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-object v0, p0, LvG;->b:LB82;

    iget-object v1, p1, LvG;->b:LB82;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, p0, LvG;->c:LeN0;

    iget-object v1, p1, LvG;->c:LeN0;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    iget-boolean v0, p0, LvG;->d:Z

    iget-boolean v1, p1, LvG;->d:Z

    if-eq v0, v1, :cond_5

    goto :goto_0

    :cond_5
    iget-boolean v0, p0, LvG;->e:Z

    iget-boolean v1, p1, LvG;->e:Z

    if-eq v0, v1, :cond_6

    goto :goto_0

    :cond_6
    iget-object v0, p0, LvG;->f:Lvd1;

    iget-object v1, p1, LvG;->f:Lvd1;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_0

    :cond_7
    iget-object v0, p0, LvG;->g:Lq82;

    iget-object v1, p1, LvG;->g:Lq82;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_0

    :cond_8
    iget-object v0, p0, LvG;->h:LZr0;

    iget-object v1, p1, LvG;->h:LZr0;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_0

    :cond_9
    iget-object v0, p0, LvG;->i:LZa0;

    iget-object p1, p1, LvG;->i:LZa0;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_a

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_a
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LvG;->a:LMd2;

    invoke-virtual {v0}, LMd2;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LvG;->b:LB82;

    invoke-virtual {v2}, LB82;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LvG;->c:LeN0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-boolean v2, p0, LvG;->d:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-boolean v2, p0, LvG;->e:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-object v2, p0, LvG;->f:Lvd1;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LvG;->g:Lq82;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget-object v2, p0, LvG;->h:LZr0;

    invoke-virtual {v2}, LZr0;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, LvG;->i:LZa0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    return v0
.end method

.method public final inspectableProperties(Lcx0;)V
    .locals 0

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "CoreTextFieldSemanticsModifier(transformedText="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LvG;->a:LMd2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", value="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvG;->b:LB82;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", state="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvG;->c:LeN0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", readOnly=false, enabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LvG;->d:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", isPassword="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LvG;->e:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", offsetMapping="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvG;->f:Lvd1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", manager="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvG;->g:Lq82;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", imeOptions="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvG;->h:LZr0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", focusRequester="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvG;->i:LZa0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final update(Lg11;)V
    .locals 9

    check-cast p1, LzG;

    iget-boolean v0, p1, LzG;->f:Z

    iget-boolean v1, p1, LzG;->g:Z

    iget-object v2, p1, LzG;->j:LZr0;

    iget-object v3, p1, LzG;->i:Lq82;

    iget-object v4, p0, LvG;->a:LMd2;

    iput-object v4, p1, LzG;->c:LMd2;

    iget-object v4, p0, LvG;->b:LB82;

    iput-object v4, p1, LzG;->d:LB82;

    iget-object v5, p0, LvG;->c:LeN0;

    iput-object v5, p1, LzG;->e:LeN0;

    iget-boolean v5, p0, LvG;->d:Z

    iput-boolean v5, p1, LzG;->f:Z

    iget-object v6, p0, LvG;->f:Lvd1;

    iput-object v6, p1, LzG;->h:Lvd1;

    iget-object v6, p0, LvG;->g:Lq82;

    iput-object v6, p1, LzG;->i:Lq82;

    iget-object v7, p0, LvG;->h:LZr0;

    iput-object v7, p1, LzG;->j:LZr0;

    iget-object v8, p0, LvG;->i:LZa0;

    iput-object v8, p1, LzG;->k:LZa0;

    if-ne v5, v0, :cond_0

    if-ne v5, v0, :cond_0

    invoke-static {v7, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LvG;->e:Z

    if-ne v0, v1, :cond_0

    iget-wide v0, v4, LB82;->b:J

    invoke-static {v0, v1}, Lv92;->c(J)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->H()V

    :cond_1
    invoke-virtual {v6, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    new-instance v0, LwG;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LwG;-><init>(LzG;I)V

    iput-object v0, v6, Lq82;->g:Lte0;

    :cond_2
    return-void
.end method
