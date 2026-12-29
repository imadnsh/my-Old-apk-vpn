.class public final Lcom/ironsource/I1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:J

.field private final b:I

.field private final c:Ljava/lang/String;

.field private final d:I

.field private final e:Z

.field private final f:Ljava/lang/String;

.field private final g:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(JILjava/lang/String;IZLjava/lang/String;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JI",
            "Ljava/lang/String;",
            "IZ",
            "Ljava/lang/String;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "description"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "processName"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "readMainThreadStack"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/ironsource/I1;->a:J

    iput p3, p0, Lcom/ironsource/I1;->b:I

    iput-object p4, p0, Lcom/ironsource/I1;->c:Ljava/lang/String;

    iput p5, p0, Lcom/ironsource/I1;->d:I

    iput-boolean p6, p0, Lcom/ironsource/I1;->e:Z

    iput-object p7, p0, Lcom/ironsource/I1;->f:Ljava/lang/String;

    iput-object p8, p0, Lcom/ironsource/I1;->g:Lte0;

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/I1;JILjava/lang/String;IZLjava/lang/String;Lte0;ILjava/lang/Object;)Lcom/ironsource/I1;
    .locals 9

    and-int/lit8 v0, p9, 0x1

    if-eqz v0, :cond_0

    .line 3
    iget-wide p1, p0, Lcom/ironsource/I1;->a:J

    :cond_0
    move-wide v1, p1

    and-int/lit8 p1, p9, 0x2

    if-eqz p1, :cond_1

    iget p3, p0, Lcom/ironsource/I1;->b:I

    :cond_1
    move v3, p3

    and-int/lit8 p1, p9, 0x4

    if-eqz p1, :cond_2

    iget-object p4, p0, Lcom/ironsource/I1;->c:Ljava/lang/String;

    :cond_2
    move-object v4, p4

    and-int/lit8 p1, p9, 0x8

    if-eqz p1, :cond_3

    iget p5, p0, Lcom/ironsource/I1;->d:I

    :cond_3
    move v5, p5

    and-int/lit8 p1, p9, 0x10

    if-eqz p1, :cond_4

    iget-boolean p6, p0, Lcom/ironsource/I1;->e:Z

    :cond_4
    move v6, p6

    and-int/lit8 p1, p9, 0x20

    if-eqz p1, :cond_5

    iget-object p1, p0, Lcom/ironsource/I1;->f:Ljava/lang/String;

    move-object v7, p1

    goto :goto_0

    :cond_5
    move-object/from16 v7, p7

    :goto_0
    and-int/lit8 p1, p9, 0x40

    if-eqz p1, :cond_6

    iget-object p1, p0, Lcom/ironsource/I1;->g:Lte0;

    move-object v8, p1

    :goto_1
    move-object v0, p0

    goto :goto_2

    :cond_6
    move-object/from16 v8, p8

    goto :goto_1

    :goto_2
    invoke-virtual/range {v0 .. v8}, Lcom/ironsource/I1;->a(JILjava/lang/String;IZLjava/lang/String;Lte0;)Lcom/ironsource/I1;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ironsource/I1;->a:J

    return-wide v0
.end method

.method public final a(JILjava/lang/String;IZLjava/lang/String;Lte0;)Lcom/ironsource/I1;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JI",
            "Ljava/lang/String;",
            "IZ",
            "Ljava/lang/String;",
            "Lte0;",
            ")",
            "Lcom/ironsource/I1;"
        }
    .end annotation

    .line 2
    const-string v0, "description"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "processName"

    move-object/from16 v8, p7

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "readMainThreadStack"

    move-object/from16 v9, p8

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/ironsource/I1;

    move-wide v2, p1

    move v4, p3

    move-object v5, p4

    move v6, p5

    move/from16 v7, p6

    invoke-direct/range {v1 .. v9}, Lcom/ironsource/I1;-><init>(JILjava/lang/String;IZLjava/lang/String;Lte0;)V

    return-object v1
.end method

.method public final b()I
    .locals 1

    iget v0, p0, Lcom/ironsource/I1;->b:I

    return v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/I1;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final d()I
    .locals 1

    iget v0, p0, Lcom/ironsource/I1;->d:I

    return v0
.end method

.method public final e()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/I1;->e:Z

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 0

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/I1;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final g()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/I1;->g:Lte0;

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/I1;->c:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final i()I
    .locals 1

    iget v0, p0, Lcom/ironsource/I1;->b:I

    return v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/I1;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final k()Lte0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lte0;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/I1;->g:Lte0;

    return-object v0
.end method

.method public final l()I
    .locals 1

    iget v0, p0, Lcom/ironsource/I1;->d:I

    return v0
.end method

.method public final m()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/I1;->a:J

    return-wide v0
.end method

.method public final n()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/I1;->e:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 10

    iget-wide v0, p0, Lcom/ironsource/I1;->a:J

    iget v2, p0, Lcom/ironsource/I1;->b:I

    iget-object v3, p0, Lcom/ironsource/I1;->c:Ljava/lang/String;

    iget v4, p0, Lcom/ironsource/I1;->d:I

    iget-boolean v5, p0, Lcom/ironsource/I1;->e:Z

    iget-object v6, p0, Lcom/ironsource/I1;->f:Ljava/lang/String;

    iget-object v7, p0, Lcom/ironsource/I1;->g:Lte0;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "AnrExitRecord(timestampMillis="

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ", importance="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", description="

    const-string v1, ", reason="

    invoke-static {v4, v0, v3, v1, v8}, LxM;->s(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v0, ", isAnrReason="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", processName="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", readMainThreadStack="

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
