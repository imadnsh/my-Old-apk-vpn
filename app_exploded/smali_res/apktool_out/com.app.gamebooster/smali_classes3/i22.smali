.class public abstract Li22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lfp0;


# instance fields
.field public final a:Lx22;


# direct methods
.method public constructor <init>(Lx22;)V
    .locals 1

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li22;->a:Lx22;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 3

    sget-object v0, Ljm0;->a:Ljm0;

    iget-object v1, p0, Li22;->a:Lx22;

    invoke-virtual {v1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    invoke-virtual {v1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
