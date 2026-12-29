.class public final LKl1;
.super Lq02;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable;
.implements Lm31;
.implements LZW1;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "LKl1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public b:LWW1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDX0;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LDX0;-><init>(I)V

    sput-object v0, LKl1;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(F)V
    .locals 4

    invoke-direct {p0}, Lq02;-><init>()V

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v0

    new-instance v1, LWW1;

    invoke-virtual {v0}, LOW1;->g()J

    move-result-wide v2

    invoke-direct {v1, v2, v3, p1}, LWW1;-><init>(JF)V

    instance-of v0, v0, LJh0;

    if-nez v0, :cond_0

    new-instance v0, LWW1;

    const/4 v2, 0x1

    int-to-long v2, v2

    invoke-direct {v0, v2, v3, p1}, LWW1;-><init>(JF)V

    iput-object v0, v1, Lr02;->b:Lr02;

    :cond_0
    iput-object v1, p0, LKl1;->b:LWW1;

    return-void
.end method


# virtual methods
.method public final b(Lr02;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LWW1;

    iput-object p1, p0, LKl1;->b:LWW1;

    return-void
.end method

.method public final c()LbX1;
    .locals 1

    sget-object v0, LU81;->l:LU81;

    return-object v0
.end method

.method public final d()Lr02;
    .locals 1

    iget-object v0, p0, LKl1;->b:LWW1;

    return-object v0
.end method

.method public final describeContents()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final f(Lr02;Lr02;Lr02;)Lr02;
    .locals 0

    move-object p1, p2

    check-cast p1, LWW1;

    check-cast p3, LWW1;

    iget p1, p1, LWW1;->c:F

    iget p3, p3, LWW1;->c:F

    cmpg-float p1, p1, p3

    if-nez p1, :cond_0

    return-object p2

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final h()F
    .locals 1

    iget-object v0, p0, LKl1;->b:LWW1;

    invoke-static {v0, p0}, LVW1;->t(Lr02;Lp02;)Lr02;

    move-result-object v0

    check-cast v0, LWW1;

    iget v0, v0, LWW1;->c:F

    return v0
.end method

.method public final i(F)V
    .locals 4

    iget-object v0, p0, LKl1;->b:LWW1;

    invoke-static {v0}, LVW1;->h(Lr02;)Lr02;

    move-result-object v0

    check-cast v0, LWW1;

    iget v1, v0, LWW1;->c:F

    cmpg-float v1, v1, p1

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, LKl1;->b:LWW1;

    sget-object v2, LVW1;->c:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v3

    invoke-static {v1, p0, v3, v0}, LVW1;->o(Lr02;Lq02;LOW1;Lr02;)Lr02;

    move-result-object v0

    check-cast v0, LWW1;

    iput p1, v0, LWW1;->c:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    invoke-static {v3, p0}, LVW1;->n(LOW1;Lp02;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v2

    throw p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LKl1;->b:LWW1;

    invoke-static {v0}, LVW1;->h(Lr02;)Lr02;

    move-result-object v0

    check-cast v0, LWW1;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "MutableFloatState(value="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, v0, LWW1;->c:F

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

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
    .locals 0

    invoke-virtual {p0}, LKl1;->h()F

    move-result p2

    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeFloat(F)V

    return-void
.end method
