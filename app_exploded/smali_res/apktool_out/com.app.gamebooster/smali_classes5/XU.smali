.class public final LXU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly90;


# instance fields
.field public final a:Ly90;


# direct methods
.method public constructor <init>(Ly90;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXU;->a:Ly90;

    return-void
.end method


# virtual methods
.method public final collect(LA90;LyF;)Ljava/lang/Object;
    .locals 2

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sget-object v1, LY51;->g:LpV;

    iput-object v1, v0, LYE1;->a:Ljava/lang/Object;

    new-instance v1, LWU;

    invoke-direct {v1, p0, v0, p1}, LWU;-><init>(LXU;LYE1;LA90;)V

    iget-object p1, p0, LXU;->a:Ly90;

    invoke-interface {p1, v1, p2}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
