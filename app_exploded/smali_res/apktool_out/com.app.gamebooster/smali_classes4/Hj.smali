.class public final LHj;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/ContentResolver;

.field public final b:Landroid/net/Uri;

.field public final synthetic c:LIj;


# direct methods
.method public constructor <init>(LIj;Landroid/os/Handler;Landroid/content/ContentResolver;Landroid/net/Uri;)V
    .locals 0

    iput-object p1, p0, LHj;->c:LIj;

    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    iput-object p3, p0, LHj;->a:Landroid/content/ContentResolver;

    iput-object p4, p0, LHj;->b:Landroid/net/Uri;

    return-void
.end method


# virtual methods
.method public final onChange(Z)V
    .locals 3

    iget-object p1, p0, LHj;->c:LIj;

    iget-object v0, p1, LIj;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v1, p1, LIj;->j:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/AudioAttributes;

    iget-object v2, p1, LIj;->i:Ljava/lang/Object;

    check-cast v2, LJj;

    invoke-static {v0, v1, v2}, LEj;->c(Landroid/content/Context;Landroidx/media3/common/AudioAttributes;LJj;)LEj;

    move-result-object v0

    invoke-virtual {p1, v0}, LIj;->a(LEj;)V

    return-void
.end method
