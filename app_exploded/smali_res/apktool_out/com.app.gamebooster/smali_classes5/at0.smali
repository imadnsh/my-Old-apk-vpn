.class public final Lat0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LYs0;

.field public final b:Lbt0;


# direct methods
.method public constructor <init>(LYs0;Lbt0;)V
    .locals 1

    const-string v0, "msg"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "actn"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lat0;->a:LYs0;

    iput-object p2, p0, Lat0;->b:Lbt0;

    return-void
.end method
