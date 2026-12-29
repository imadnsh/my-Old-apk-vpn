.class public final LEw;
.super LJ2;
.source "SourceFile"


# instance fields
.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>([B[BLFw;)V
    .locals 1

    const-string v0, "username"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "password"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p3}, LFw;->c()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p0, p1, p2}, LJ2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object p3, p0, LEw;->c:Ljava/lang/String;

    return-void
.end method
