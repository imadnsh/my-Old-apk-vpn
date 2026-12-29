.class public final LaX1;
.super Lr02;
.source "SourceFile"


# instance fields
.field public c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(JLjava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lr02;-><init>(J)V

    iput-object p3, p0, LaX1;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final a(Lr02;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LaX1;

    iget-object p1, p1, LaX1;->c:Ljava/lang/Object;

    iput-object p1, p0, LaX1;->c:Ljava/lang/Object;

    return-void
.end method

.method public final b(J)Lr02;
    .locals 2

    new-instance p1, LaX1;

    invoke-static {}, LVW1;->j()LOW1;

    move-result-object p2

    invoke-virtual {p2}, LOW1;->g()J

    move-result-wide v0

    iget-object p2, p0, LaX1;->c:Ljava/lang/Object;

    invoke-direct {p1, v0, v1, p2}, LaX1;-><init>(JLjava/lang/Object;)V

    return-object p1
.end method
