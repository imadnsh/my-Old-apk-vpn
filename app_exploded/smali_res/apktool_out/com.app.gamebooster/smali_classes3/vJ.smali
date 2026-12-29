.class public final LvJ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKF0;


# instance fields
.field public final b:LKF0;

.field public final c:LKF0;


# direct methods
.method public constructor <init>(LKF0;LKF0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvJ;->b:LKF0;

    iput-object p2, p0, LvJ;->c:LKF0;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, LvJ;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, LvJ;

    iget-object v0, p0, LvJ;->b:LKF0;

    iget-object v2, p1, LvJ;->b:LKF0;

    invoke-interface {v0, v2}, LKF0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LvJ;->c:LKF0;

    iget-object p1, p1, LvJ;->c:LKF0;

    invoke-interface {v0, p1}, LKF0;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LvJ;->b:LKF0;

    invoke-interface {v0}, LKF0;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LvJ;->c:LKF0;

    invoke-interface {v1}, LKF0;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DataCacheKey{sourceKey="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LvJ;->b:LKF0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", signature="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvJ;->c:LKF0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final updateDiskCacheKey(Ljava/security/MessageDigest;)V
    .locals 1

    iget-object v0, p0, LvJ;->b:LKF0;

    invoke-interface {v0, p1}, LKF0;->updateDiskCacheKey(Ljava/security/MessageDigest;)V

    iget-object v0, p0, LvJ;->c:LKF0;

    invoke-interface {v0, p1}, LKF0;->updateDiskCacheKey(Ljava/security/MessageDigest;)V

    return-void
.end method
