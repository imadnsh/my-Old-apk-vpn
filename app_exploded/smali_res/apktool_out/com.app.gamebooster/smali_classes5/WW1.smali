.class public final LWW1;
.super Lr02;
.source "SourceFile"


# instance fields
.field public c:F


# direct methods
.method public constructor <init>(JF)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lr02;-><init>(J)V

    iput p3, p0, LWW1;->c:F

    return-void
.end method


# virtual methods
.method public final a(Lr02;)V
    .locals 1

    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LWW1;

    iget p1, p1, LWW1;->c:F

    iput p1, p0, LWW1;->c:F

    return-void
.end method

.method public final b(J)Lr02;
    .locals 2

    new-instance v0, LWW1;

    iget v1, p0, LWW1;->c:F

    invoke-direct {v0, p1, p2, v1}, LWW1;-><init>(JF)V

    return-object v0
.end method
