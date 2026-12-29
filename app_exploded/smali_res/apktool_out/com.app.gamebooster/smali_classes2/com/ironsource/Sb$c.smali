.class public final Lcom/ironsource/Sb$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/Sb;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:I

.field private final d:I

.field private final e:D

.field private final f:Ljava/lang/String;

.field private final g:Lcom/ironsource/Sb$d;

.field private final h:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;IIDLjava/lang/String;Lcom/ironsource/Sb$d;Z)V
    .locals 1

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adNetwork"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "precision"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "status"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Sb$c;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/ironsource/Sb$c;->b:Ljava/lang/String;

    iput p3, p0, Lcom/ironsource/Sb$c;->c:I

    iput p4, p0, Lcom/ironsource/Sb$c;->d:I

    iput-wide p5, p0, Lcom/ironsource/Sb$c;->e:D

    iput-object p7, p0, Lcom/ironsource/Sb$c;->f:Ljava/lang/String;

    iput-object p8, p0, Lcom/ironsource/Sb$c;->g:Lcom/ironsource/Sb$d;

    iput-boolean p9, p0, Lcom/ironsource/Sb$c;->h:Z

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/Sb$c;Ljava/lang/String;Ljava/lang/String;IIDLjava/lang/String;Lcom/ironsource/Sb$d;ZILjava/lang/Object;)Lcom/ironsource/Sb$c;
    .locals 0

    and-int/lit8 p11, p10, 0x1

    if-eqz p11, :cond_0

    .line 3
    iget-object p1, p0, Lcom/ironsource/Sb$c;->a:Ljava/lang/String;

    :cond_0
    and-int/lit8 p11, p10, 0x2

    if-eqz p11, :cond_1

    iget-object p2, p0, Lcom/ironsource/Sb$c;->b:Ljava/lang/String;

    :cond_1
    and-int/lit8 p11, p10, 0x4

    if-eqz p11, :cond_2

    iget p3, p0, Lcom/ironsource/Sb$c;->c:I

    :cond_2
    and-int/lit8 p11, p10, 0x8

    if-eqz p11, :cond_3

    iget p4, p0, Lcom/ironsource/Sb$c;->d:I

    :cond_3
    and-int/lit8 p11, p10, 0x10

    if-eqz p11, :cond_4

    iget-wide p5, p0, Lcom/ironsource/Sb$c;->e:D

    :cond_4
    and-int/lit8 p11, p10, 0x20

    if-eqz p11, :cond_5

    iget-object p7, p0, Lcom/ironsource/Sb$c;->f:Ljava/lang/String;

    :cond_5
    and-int/lit8 p11, p10, 0x40

    if-eqz p11, :cond_6

    iget-object p8, p0, Lcom/ironsource/Sb$c;->g:Lcom/ironsource/Sb$d;

    :cond_6
    and-int/lit16 p10, p10, 0x80

    if-eqz p10, :cond_7

    iget-boolean p9, p0, Lcom/ironsource/Sb$c;->h:Z

    :cond_7
    move-object p10, p8

    move p11, p9

    move-object p9, p7

    move-wide p7, p5

    move p5, p3

    move p6, p4

    move-object p3, p1

    move-object p4, p2

    move-object p2, p0

    invoke-virtual/range {p2 .. p11}, Lcom/ironsource/Sb$c;->a(Ljava/lang/String;Ljava/lang/String;IIDLjava/lang/String;Lcom/ironsource/Sb$d;Z)Lcom/ironsource/Sb$c;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;IIDLjava/lang/String;Lcom/ironsource/Sb$d;Z)Lcom/ironsource/Sb$c;
    .locals 11

    .line 2
    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adNetwork"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "precision"

    move-object/from16 v8, p7

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "status"

    move-object/from16 v9, p8

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/ironsource/Sb$c;

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p4

    move-wide/from16 v6, p5

    move/from16 v10, p9

    invoke-direct/range {v1 .. v10}, Lcom/ironsource/Sb$c;-><init>(Ljava/lang/String;Ljava/lang/String;IIDLjava/lang/String;Lcom/ironsource/Sb$d;Z)V

    return-object v1
.end method

.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/Sb$c;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Sb$c;->b:Ljava/lang/String;

    return-object v0
.end method

.method public final c()I
    .locals 1

    iget v0, p0, Lcom/ironsource/Sb$c;->c:I

    return v0
.end method

.method public final d()I
    .locals 1

    iget v0, p0, Lcom/ironsource/Sb$c;->d:I

    return v0
.end method

.method public final e()D
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/Sb$c;->e:D

    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ironsource/Sb$c;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ironsource/Sb$c;

    iget-object v1, p0, Lcom/ironsource/Sb$c;->a:Ljava/lang/String;

    iget-object v3, p1, Lcom/ironsource/Sb$c;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ironsource/Sb$c;->b:Ljava/lang/String;

    iget-object v3, p1, Lcom/ironsource/Sb$c;->b:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget v1, p0, Lcom/ironsource/Sb$c;->c:I

    iget v3, p1, Lcom/ironsource/Sb$c;->c:I

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget v1, p0, Lcom/ironsource/Sb$c;->d:I

    iget v3, p1, Lcom/ironsource/Sb$c;->d:I

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-wide v3, p0, Lcom/ironsource/Sb$c;->e:D

    iget-wide v5, p1, Lcom/ironsource/Sb$c;->e:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/ironsource/Sb$c;->f:Ljava/lang/String;

    iget-object v3, p1, Lcom/ironsource/Sb$c;->f:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/ironsource/Sb$c;->g:Lcom/ironsource/Sb$d;

    iget-object v3, p1, Lcom/ironsource/Sb$c;->g:Lcom/ironsource/Sb$d;

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget-boolean v1, p0, Lcom/ironsource/Sb$c;->h:Z

    iget-boolean p1, p1, Lcom/ironsource/Sb$c;->h:Z

    if-eq v1, p1, :cond_9

    return v2

    :cond_9
    return v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Sb$c;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final g()Lcom/ironsource/Sb$d;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Sb$c;->g:Lcom/ironsource/Sb$d;

    return-object v0
.end method

.method public final h()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/Sb$c;->h:Z

    return v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/ironsource/Sb$c;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/ironsource/Sb$c;->b:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget v2, p0, Lcom/ironsource/Sb$c;->c:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lcom/ironsource/Sb$c;->d:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-wide v2, p0, Lcom/ironsource/Sb$c;->e:D

    invoke-static {v0, v1, v2, v3}, Lt92;->b(IID)I

    move-result v0

    iget-object v2, p0, Lcom/ironsource/Sb$c;->f:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v2, p0, Lcom/ironsource/Sb$c;->g:Lcom/ironsource/Sb$d;

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-boolean v0, p0, Lcom/ironsource/Sb$c;->h:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    add-int/2addr v0, v2

    return v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Sb$c;->b:Ljava/lang/String;

    return-object v0
.end method

.method public final j()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/Sb$c;->h:Z

    return v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Sb$c;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final l()I
    .locals 1

    iget v0, p0, Lcom/ironsource/Sb$c;->d:I

    return v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Sb$c;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final n()D
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/Sb$c;->e:D

    return-wide v0
.end method

.method public final o()I
    .locals 1

    iget v0, p0, Lcom/ironsource/Sb$c;->c:I

    return v0
.end method

.method public final p()Lcom/ironsource/Sb$d;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Sb$c;->g:Lcom/ironsource/Sb$d;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 12

    iget-object v0, p0, Lcom/ironsource/Sb$c;->a:Ljava/lang/String;

    iget-object v1, p0, Lcom/ironsource/Sb$c;->b:Ljava/lang/String;

    iget v2, p0, Lcom/ironsource/Sb$c;->c:I

    iget v3, p0, Lcom/ironsource/Sb$c;->d:I

    iget-wide v4, p0, Lcom/ironsource/Sb$c;->e:D

    iget-object v6, p0, Lcom/ironsource/Sb$c;->f:Ljava/lang/String;

    iget-object v7, p0, Lcom/ironsource/Sb$c;->g:Lcom/ironsource/Sb$d;

    iget-boolean v8, p0, Lcom/ironsource/Sb$c;->h:Z

    const-string v9, ", adNetwork="

    const-string v10, ", showOrderIndex="

    const-string v11, "InstanceState(instanceId="

    invoke-static {v11, v0, v9, v1, v10}, Lt92;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", loadOrderIndex="

    const-string v9, ", revenue="

    invoke-static {v2, v3, v1, v9, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", precision="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", status="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", delivered="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
