.class public final LU4;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:Lnu;

.field public final synthetic b:LRe;

.field public final synthetic c:LQz0;


# direct methods
.method public constructor <init>(Lnu;LRe;LQz0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU4;->a:Lnu;

    iput-object p2, p0, LU4;->b:LRe;

    iput-object p3, p0, LU4;->c:LQz0;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/appcompat/app/AppCompatActivity;)V
    .locals 2

    iget-object v0, p0, LU4;->a:Lnu;

    invoke-virtual {v0}, Lnu;->isActive()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, LU4;->b:LRe;

    invoke-interface {v1, p0}, LRe;->e(LU4;)V

    :try_start_0
    iget-object v1, p0, LU4;->c:LQz0;

    iget-object v1, v1, LQz0;->a:Ljava/lang/Object;

    check-cast v1, Lig;

    invoke-virtual {v1, p1}, Lig;->k(Landroidx/appcompat/app/AppCompatActivity;)V

    sget-object p1, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    invoke-virtual {v0, p1}, Lnu;->resumeWith(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method
