.class public final Lmv0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LCo0;

.field public final b:LpD;


# direct methods
.method public constructor <init>(LCo0;LpD;)V
    .locals 1

    const-string v0, "preferences"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lmv0;->a:LCo0;

    iput-object p2, p0, Lmv0;->b:LpD;

    return-void
.end method
