.class public final LDw;
.super LJ2;
.source "SourceFile"


# instance fields
.field public final c:LTO1;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, LTO1;->a:LTO1;

    .line 2
    invoke-direct {p0, p1, p2, v0}, LDw;-><init>(Ljava/lang/String;Ljava/lang/String;LTO1;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;LTO1;)V
    .locals 1

    const-string v0, "username"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "password"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2}, LJ2;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    iput-object p3, p0, LDw;->c:LTO1;

    return-void
.end method
