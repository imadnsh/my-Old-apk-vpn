.class public final LO4;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LE4;

.field public final b:LG4;


# direct methods
.method public constructor <init>(LG4;LE4;)V
    .locals 1

    const-string v0, "callback"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "contract"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LO4;->a:LE4;

    iput-object p1, p0, LO4;->b:LG4;

    return-void
.end method
