.class public final Ljd2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LjE;

.field public final b:Lrn;

.field public final c:LjE;

.field public final d:LjE;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lev2;)V
    .locals 5

    new-instance v0, Lrn;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "context.applicationContext"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x0

    invoke-direct {v0, v1, p2, v3}, Lrn;-><init>(Landroid/content/Context;Lev2;I)V

    new-instance v1, Lrn;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x1

    invoke-direct {v1, v3, p2, v4}, Lrn;-><init>(Landroid/content/Context;Lev2;I)V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, Lp81;->a:Ljava/lang/String;

    new-instance v4, Lo81;

    invoke-direct {v4, v3, p2}, Lo81;-><init>(Landroid/content/Context;Lev2;)V

    new-instance v3, Lrn;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x2

    invoke-direct {v3, p1, p2, v2}, Lrn;-><init>(Landroid/content/Context;Lev2;I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Ljd2;->a:LjE;

    iput-object v1, p0, Ljd2;->b:Lrn;

    iput-object v4, p0, Ljd2;->c:LjE;

    iput-object v3, p0, Ljd2;->d:LjE;

    return-void
.end method
