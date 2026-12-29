.class public final synthetic LBI0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw32;


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, LBI0;->a:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(LZT1;)Lx32;
    .locals 7

    const-string v0, "$context"

    iget-object v2, p0, LBI0;->a:Landroid/content/Context;

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LZT1;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    iget-object p1, p1, LZT1;->e:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LCK0;

    const-string p1, "callback"

    invoke-static {v4, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result p1

    if-eqz p1, :cond_0

    new-instance v1, Lge0;

    const/4 v5, 0x1

    move v6, v5

    invoke-direct/range {v1 .. v6}, Lge0;-><init>(Landroid/content/Context;Ljava/lang/String;LCK0;ZZ)V

    return-object v1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Must set a non-null database name to a configuration that uses the no backup directory."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
