.class public final LnI;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lem0;


# instance fields
.field public final a:LLq0;

.field public final b:LpD;

.field public final c:LYn0;


# direct methods
.method public constructor <init>(LLq0;LpD;Lkp0;LYn0;)V
    .locals 1

    const-string v0, "identityModelStore"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configModelStore"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "time"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "opRepo"

    invoke-static {p4, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LnI;->a:LLq0;

    iput-object p2, p0, LnI;->b:LpD;

    iput-object p4, p0, LnI;->c:LYn0;

    return-void
.end method
