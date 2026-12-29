.class public final LXW1;
.super Lr02;
.source "SourceFile"


# instance fields
.field public c:I


# direct methods
.method public constructor <init>(JI)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lr02;-><init>(J)V

    iput p3, p0, LXW1;->c:I

    return-void
.end method


# virtual methods
.method public final a(Lr02;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LXW1;

    iget p1, p1, LXW1;->c:I

    iput p1, p0, LXW1;->c:I

    return-void
.end method

.method public final b(J)Lr02;
    .locals 2

    new-instance v0, LXW1;

    iget v1, p0, LXW1;->c:I

    invoke-direct {v0, p1, p2, v1}, LXW1;-><init>(JI)V

    return-object v0
.end method
