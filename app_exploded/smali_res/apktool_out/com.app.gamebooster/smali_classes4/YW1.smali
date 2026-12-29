.class public final LYW1;
.super Lr02;
.source "SourceFile"


# instance fields
.field public c:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lr02;-><init>(J)V

    iput-wide p3, p0, LYW1;->c:J

    return-void
.end method


# virtual methods
.method public final a(Lr02;)V
    .locals 2

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LYW1;

    iget-wide v0, p1, LYW1;->c:J

    iput-wide v0, p0, LYW1;->c:J

    return-void
.end method

.method public final b(J)Lr02;
    .locals 3

    new-instance v0, LYW1;

    iget-wide v1, p0, LYW1;->c:J

    invoke-direct {v0, p1, p2, v1, v2}, LYW1;-><init>(JJ)V

    return-object v0
.end method
