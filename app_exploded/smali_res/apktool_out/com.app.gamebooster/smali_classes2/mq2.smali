.class public final Lmq2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lmq2;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:Ljava/util/List;

.field public final j:Ljava/lang/String;

.field public final k:Z

.field public final l:I

.field public final m:Z

.field public final n:I

.field public final o:I

.field public final p:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LuZ1;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LuZ1;-><init>(I)V

    sput-object v0, Lmq2;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IIIIIIIILjava/util/ArrayList;Ljava/lang/String;ZIZIILjava/lang/String;)V
    .locals 1

    const-string v0, "packages"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lmq2;->a:I

    iput p2, p0, Lmq2;->b:I

    iput p3, p0, Lmq2;->c:I

    iput p4, p0, Lmq2;->d:I

    iput p5, p0, Lmq2;->e:I

    iput p6, p0, Lmq2;->f:I

    iput p7, p0, Lmq2;->g:I

    iput p8, p0, Lmq2;->h:I

    iput-object p9, p0, Lmq2;->i:Ljava/util/List;

    iput-object p10, p0, Lmq2;->j:Ljava/lang/String;

    iput-boolean p11, p0, Lmq2;->k:Z

    iput p12, p0, Lmq2;->l:I

    iput-boolean p13, p0, Lmq2;->m:Z

    iput p14, p0, Lmq2;->n:I

    move/from16 p1, p15

    iput p1, p0, Lmq2;->o:I

    move-object/from16 p1, p16

    iput-object p1, p0, Lmq2;->p:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lmq2;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lmq2;

    iget v1, p0, Lmq2;->a:I

    iget v3, p1, Lmq2;->a:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lmq2;->b:I

    iget v3, p1, Lmq2;->b:I

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget v1, p0, Lmq2;->c:I

    iget v3, p1, Lmq2;->c:I

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget v1, p0, Lmq2;->d:I

    iget v3, p1, Lmq2;->d:I

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget v1, p0, Lmq2;->e:I

    iget v3, p1, Lmq2;->e:I

    if-eq v1, v3, :cond_6

    return v2

    :cond_6
    iget v1, p0, Lmq2;->f:I

    iget v3, p1, Lmq2;->f:I

    if-eq v1, v3, :cond_7

    return v2

    :cond_7
    iget v1, p0, Lmq2;->g:I

    iget v3, p1, Lmq2;->g:I

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget v1, p0, Lmq2;->h:I

    iget v3, p1, Lmq2;->h:I

    if-eq v1, v3, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lmq2;->i:Ljava/util/List;

    iget-object v3, p1, Lmq2;->i:Ljava/util/List;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lmq2;->j:Ljava/lang/String;

    iget-object v3, p1, Lmq2;->j:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-boolean v1, p0, Lmq2;->k:Z

    iget-boolean v3, p1, Lmq2;->k:Z

    if-eq v1, v3, :cond_c

    return v2

    :cond_c
    iget v1, p0, Lmq2;->l:I

    iget v3, p1, Lmq2;->l:I

    if-eq v1, v3, :cond_d

    return v2

    :cond_d
    iget-boolean v1, p0, Lmq2;->m:Z

    iget-boolean v3, p1, Lmq2;->m:Z

    if-eq v1, v3, :cond_e

    return v2

    :cond_e
    iget v1, p0, Lmq2;->n:I

    iget v3, p1, Lmq2;->n:I

    if-eq v1, v3, :cond_f

    return v2

    :cond_f
    iget v1, p0, Lmq2;->o:I

    iget v3, p1, Lmq2;->o:I

    if-eq v1, v3, :cond_10

    return v2

    :cond_10
    iget-object v1, p0, Lmq2;->p:Ljava/lang/String;

    iget-object p1, p1, Lmq2;->p:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_11

    return v2

    :cond_11
    return v0
.end method

.method public final hashCode()I
    .locals 4

    iget v0, p0, Lmq2;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, Lmq2;->b:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lmq2;->c:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lmq2;->d:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lmq2;->e:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lmq2;->f:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lmq2;->g:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, Lmq2;->h:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-object v2, p0, Lmq2;->i:Ljava/util/List;

    invoke-static {v0, v1, v2}, Lt92;->d(IILjava/util/List;)I

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, Lmq2;->j:Ljava/lang/String;

    if-nez v3, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_0
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-boolean v3, p0, Lmq2;->k:Z

    invoke-static {v0, v1, v3}, Lt92;->e(IIZ)I

    move-result v0

    iget v3, p0, Lmq2;->l:I

    invoke-static {v3, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-boolean v3, p0, Lmq2;->m:Z

    invoke-static {v0, v1, v3}, Lt92;->e(IIZ)I

    move-result v0

    iget v3, p0, Lmq2;->n:I

    invoke-static {v3, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v3, p0, Lmq2;->o:I

    invoke-static {v3, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-object v1, p0, Lmq2;->p:Ljava/lang/String;

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    const-string v0, ", regionId="

    const-string v1, ", finalServerContinent="

    iget v2, p0, Lmq2;->a:I

    const-string v3, "VpnSessionConfig(finalServerId="

    iget v4, p0, Lmq2;->b:I

    invoke-static {v2, v3, v4, v0, v1}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", pingType="

    const-string v2, ", pingExperiments="

    iget v3, p0, Lmq2;->c:I

    iget v4, p0, Lmq2;->d:I

    invoke-static {v3, v4, v1, v2, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v1, ", pingPackets="

    const-string v2, ", simultaneousPing="

    iget v3, p0, Lmq2;->e:I

    iget v4, p0, Lmq2;->f:I

    invoke-static {v3, v4, v1, v2, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v1, ", appId="

    const-string v2, ", packages="

    iget v3, p0, Lmq2;->g:I

    iget v4, p0, Lmq2;->h:I

    invoke-static {v3, v4, v1, v2, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    iget-object v1, p0, Lmq2;->i:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", dnsServers="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lmq2;->j:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", launcherRulesEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lmq2;->k:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", rateLimitPercent="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lmq2;->l:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", allowMultiBridgeRoute="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lmq2;->m:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", tcpRoutes="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lmq2;->n:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", udpRoutes="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lmq2;->o:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", proxyRules="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lmq2;->p:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 0

    const-string p2, "dest"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget p2, p0, Lmq2;->a:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->b:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->c:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->d:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->e:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->f:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->g:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->h:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-object p2, p0, Lmq2;->i:Ljava/util/List;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeStringList(Ljava/util/List;)V

    iget-object p2, p0, Lmq2;->j:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    iget-boolean p2, p0, Lmq2;->k:Z

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->l:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-boolean p2, p0, Lmq2;->m:Z

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->n:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget p2, p0, Lmq2;->o:I

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    iget-object p2, p0, Lmq2;->p:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    return-void
.end method
