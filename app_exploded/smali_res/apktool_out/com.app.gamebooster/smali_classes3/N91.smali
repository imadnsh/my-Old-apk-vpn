.class public final LN91;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LH91;

.field public final b:LO91;


# direct methods
.method public constructor <init>(LH91;LO91;)V
    .locals 1

    const-string v0, "_notification"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_result"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN91;->a:LH91;

    iput-object p2, p0, LN91;->b:LO91;

    return-void
.end method
