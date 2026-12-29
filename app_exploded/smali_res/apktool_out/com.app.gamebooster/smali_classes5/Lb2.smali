.class public final LLb2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:J

.field public final d:LqP1;


# direct methods
.method public constructor <init>()V
    .locals 8

    sget-object v0, LZX;->b:LYX;

    sget-object v0, LdY;->e:LdY;

    const/16 v1, 0x2d

    invoke-static {v1, v0}, LY51;->T(ILdY;)J

    move-result-wide v1

    const/4 v3, 0x5

    invoke-static {v3, v0}, LY51;->T(ILdY;)J

    move-result-wide v4

    invoke-static {v3, v0}, LY51;->T(ILdY;)J

    move-result-wide v6

    sget-object v0, LwN;->m:LqP1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide v1, p0, LLb2;->a:J

    iput-wide v4, p0, LLb2;->b:J

    iput-wide v6, p0, LLb2;->c:J

    iput-object v0, p0, LLb2;->d:LqP1;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    if-ne p0, p1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, p1, LLb2;

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, LLb2;

    iget-wide v0, p0, LLb2;->a:J

    iget-wide v2, p1, LLb2;->a:J

    invoke-static {v0, v1, v2, v3}, LZX;->e(JJ)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    iget-wide v0, p0, LLb2;->b:J

    iget-wide v2, p1, LLb2;->b:J

    invoke-static {v0, v1, v2, v3}, LZX;->e(JJ)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget-wide v0, p0, LLb2;->c:J

    iget-wide v2, p1, LLb2;->c:J

    invoke-static {v0, v1, v2, v3}, LZX;->e(JJ)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_0

    :cond_4
    iget-object v0, p0, LLb2;->d:LqP1;

    iget-object p1, p1, LLb2;->d:LqP1;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_5
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public final hashCode()I
    .locals 4

    sget-object v0, LZX;->b:LYX;

    iget-wide v0, p0, LLb2;->a:J

    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-wide v2, p0, LLb2;->b:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-wide v2, p0, LLb2;->c:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-object v1, p0, LLb2;->d:LqP1;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "TimeoutOptions(initialTimeout="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, LLb2;->a:J

    invoke-static {v1, v2}, LZX;->l(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", additionalTime="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LLb2;->b:J

    invoke-static {v1, v2}, LZX;->l(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", idleTimeout="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LLb2;->c:J

    invoke-static {v1, v2}, LZX;->l(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", timeSource="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LLb2;->d:LqP1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
