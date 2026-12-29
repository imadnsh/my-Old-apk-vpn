.class public final LOl1;
.super Lq02;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;
.implements LZW1;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LOl1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:LbX1;

.field public c:LaX1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LNl1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LNl1;-><init>(I)V

    sput-object v0, LOl1;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;LbX1;)V
    .locals 3

    invoke-direct {p0}, Lq02;-><init>()V

    iput-object p2, p0, LOl1;->b:LbX1;

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object p2

    new-instance v0, LaX1;

    invoke-virtual {p2}, LOW1;->g()J

    move-result-wide v1

    invoke-direct {v0, v1, v2, p1}, LaX1;-><init>(JLjava/lang/Object;)V

    instance-of p2, p2, LJh0;

    if-nez p2, :cond_0

    new-instance p2, LaX1;

    const/4 v1, 0x1

    int-to-long v1, v1

    invoke-direct {p2, v1, v2, p1}, LaX1;-><init>(JLjava/lang/Object;)V

    iput-object p2, v0, Lr02;->b:Lr02;

    :cond_0
    iput-object v0, p0, LOl1;->c:LaX1;

    return-void
.end method


# virtual methods
.method public final b(Lr02;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LaX1;

    iput-object p1, p0, LOl1;->c:LaX1;

    return-void
.end method

.method public final c()LbX1;
    .locals 1

    iget-object v0, p0, LOl1;->b:LbX1;

    return-object v0
.end method

.method public final d()Lr02;
    .locals 1

    iget-object v0, p0, LOl1;->c:LaX1;

    return-object v0
.end method

.method public final describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final f(Lr02;Lr02;Lr02;)Lr02;
    .locals 1

    check-cast p1, LaX1;

    move-object p1, p2

    check-cast p1, LaX1;

    check-cast p3, LaX1;

    iget-object p1, p1, LaX1;->c:Ljava/lang/Object;

    iget-object p3, p3, LaX1;->c:Ljava/lang/Object;

    iget-object v0, p0, LOl1;->b:LbX1;

    invoke-interface {v0, p1, p3}, LbX1;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    return-object p2

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LOl1;->c:LaX1;

    invoke-static {v0, p0}, LVW1;->t(Lr02;Lp02;)Lr02;

    move-result-object v0

    check-cast v0, LaX1;

    iget-object v0, v0, LaX1;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final setValue(Ljava/lang/Object;)V
    .locals 4

    iget-object v0, p0, LOl1;->c:LaX1;

    invoke-static {v0}, LVW1;->h(Lr02;)Lr02;

    move-result-object v0

    check-cast v0, LaX1;

    iget-object v1, p0, LOl1;->b:LbX1;

    iget-object v2, v0, LaX1;->c:Ljava/lang/Object;

    invoke-interface {v1, v2, p1}, LbX1;->l(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, LOl1;->c:LaX1;

    sget-object v2, LVW1;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v3

    invoke-static {v1, p0, v3, v0}, LVW1;->o(Lr02;Lq02;LOW1;Lr02;)Lr02;

    move-result-object v0

    check-cast v0, LaX1;

    iput-object p1, v0, LaX1;->c:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    invoke-static {v3, p0}, LVW1;->n(LOW1;Lp02;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1

    :cond_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LOl1;->c:LaX1;

    invoke-static {v0}, LVW1;->h(Lr02;)Lr02;

    move-result-object v0

    check-cast v0, LaX1;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "MutableState(value="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, LaX1;->c:Ljava/lang/Object;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")@"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    invoke-virtual {p0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeValue(Ljava/lang/Object;)V

    sget-object p2, LY81;->g:LY81;

    iget-object v0, p0, LOl1;->b:LbX1;

    invoke-static {v0, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p2, 0x0

    goto :goto_0

    :cond_0
    sget-object p2, LU81;->l:LU81;

    invoke-static {v0, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const/4 p2, 0x1

    goto :goto_0

    :cond_1
    sget-object p2, LeZ;->h:LeZ;

    invoke-static {v0, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    const/4 p2, 0x2

    :goto_0
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Only known types of MutableState\'s SnapshotMutationPolicy are supported"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
