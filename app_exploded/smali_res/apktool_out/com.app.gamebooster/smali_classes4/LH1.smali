.class public final LLH1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKF0;


# static fields
.field public static final j:LXU0;


# instance fields
.field public final b:LtK0;

.field public final c:LKF0;

.field public final d:LKF0;

.field public final e:I

.field public final f:I

.field public final g:Ljava/lang/Class;

.field public final h:LBg1;

.field public final i:LId2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LXU0;

    const-wide/16 v1, 0x32

    invoke-direct {v0, v1, v2}, LXU0;-><init>(J)V

    sput-object v0, LLH1;->j:LXU0;

    return-void
.end method

.method public constructor <init>(LtK0;LKF0;LKF0;IILId2;Ljava/lang/Class;LBg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LLH1;->b:LtK0;

    iput-object p2, p0, LLH1;->c:LKF0;

    iput-object p3, p0, LLH1;->d:LKF0;

    iput p4, p0, LLH1;->e:I

    iput p5, p0, LLH1;->f:I

    iput-object p6, p0, LLH1;->i:LId2;

    iput-object p7, p0, LLH1;->g:Ljava/lang/Class;

    iput-object p8, p0, LLH1;->h:LBg1;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, LLH1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, LLH1;

    iget v0, p0, LLH1;->f:I

    iget v2, p1, LLH1;->f:I

    if-ne v0, v2, :cond_0

    iget v0, p0, LLH1;->e:I

    iget v2, p1, LLH1;->e:I

    if-ne v0, v2, :cond_0

    iget-object v0, p0, LLH1;->i:LId2;

    iget-object v2, p1, LLH1;->i:LId2;

    invoke-static {v0, v2}, Lfl2;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LLH1;->g:Ljava/lang/Class;

    iget-object v2, p1, LLH1;->g:Ljava/lang/Class;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LLH1;->c:LKF0;

    iget-object v2, p1, LLH1;->c:LKF0;

    invoke-interface {v0, v2}, LKF0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LLH1;->d:LKF0;

    iget-object v2, p1, LLH1;->d:LKF0;

    invoke-interface {v0, v2}, LKF0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LLH1;->h:LBg1;

    iget-object p1, p1, LLH1;->h:LBg1;

    invoke-virtual {v0, p1}, LBg1;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, LLH1;->c:LKF0;

    invoke-interface {v0}, LKF0;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LLH1;->d:LKF0;

    invoke-interface {v1}, LKF0;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, LLH1;->e:I

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, LLH1;->f:I

    add-int/2addr v1, v0

    iget-object v0, p0, LLH1;->i:LId2;

    if-eqz v0, :cond_0

    mul-int/lit8 v1, v1, 0x1f

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v1, v0

    :cond_0
    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, LLH1;->g:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LLH1;->h:LBg1;

    iget-object v1, v1, LBg1;->b:LVs;

    invoke-virtual {v1}, LVs;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ResourceCacheKey{sourceKey="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LLH1;->c:LKF0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", signature="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LLH1;->d:LKF0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", width="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LLH1;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", height="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LLH1;->f:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", decodedResourceClass="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LLH1;->g:Ljava/lang/Class;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", transformation=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LLH1;->i:LId2;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\', options="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LLH1;->h:LBg1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final updateDiskCacheKey(Ljava/security/MessageDigest;)V
    .locals 5

    iget-object v0, p0, LLH1;->b:LtK0;

    const-class v1, [B

    monitor-enter v0

    :try_start_0
    iget-object v2, v0, LtK0;->d:Ljava/lang/Object;

    check-cast v2, LUU0;

    iget-object v3, v2, LA;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayDeque;

    invoke-virtual {v3}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lpq1;

    if-nez v3, :cond_0

    invoke-virtual {v2}, LUU0;->F0()Lpq1;

    move-result-object v3

    :cond_0
    check-cast v3, LTU0;

    const/16 v2, 0x8

    iput v2, v3, LTU0;->b:I

    iput-object v1, v3, LTU0;->c:Ljava/lang/Class;

    invoke-virtual {v0, v3, v1}, LtK0;->i(LTU0;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    check-cast v1, [B

    invoke-static {v1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v0

    iget v2, p0, LLH1;->e:I

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    iget v2, p0, LLH1;->f:I

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    iget-object v0, p0, LLH1;->d:LKF0;

    invoke-interface {v0, p1}, LKF0;->updateDiskCacheKey(Ljava/security/MessageDigest;)V

    iget-object v0, p0, LLH1;->c:LKF0;

    invoke-interface {v0, p1}, LKF0;->updateDiskCacheKey(Ljava/security/MessageDigest;)V

    invoke-virtual {p1, v1}, Ljava/security/MessageDigest;->update([B)V

    iget-object v0, p0, LLH1;->i:LId2;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, LKF0;->updateDiskCacheKey(Ljava/security/MessageDigest;)V

    :cond_1
    iget-object v0, p0, LLH1;->h:LBg1;

    invoke-virtual {v0, p1}, LBg1;->updateDiskCacheKey(Ljava/security/MessageDigest;)V

    sget-object v0, LLH1;->j:LXU0;

    iget-object v2, p0, LLH1;->g:Ljava/lang/Class;

    invoke-virtual {v0, v2}, LXU0;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [B

    if-nez v3, :cond_2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    sget-object v4, LKF0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v3

    invoke-virtual {v0, v2, v3}, LXU0;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    invoke-virtual {p1, v3}, Ljava/security/MessageDigest;->update([B)V

    iget-object p1, p0, LLH1;->b:LtK0;

    invoke-virtual {p1, v1}, LtK0;->k(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
