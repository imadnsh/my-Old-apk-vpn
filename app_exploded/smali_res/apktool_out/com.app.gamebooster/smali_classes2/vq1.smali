.class public final Lvq1;
.super LY51;
.source "SourceFile"


# instance fields
.field public final k:LgZ1;


# direct methods
.method public constructor <init>(LgZ1;)V
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x1a

    invoke-direct {p0, v0}, LY51;-><init>(I)V

    iput-object p1, p0, Lvq1;->k:LgZ1;

    return-void
.end method
