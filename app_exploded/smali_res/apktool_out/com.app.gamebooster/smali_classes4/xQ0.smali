.class public final LxQ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBa2;


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:LHw0;

.field public final c:Landroid/content/ContentResolver;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;LHw0;Landroid/content/ContentResolver;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LxQ0;->a:Ljava/util/concurrent/Executor;

    iput-object p2, p0, LxQ0;->b:LHw0;

    iput-object p3, p0, LxQ0;->c:Landroid/content/ContentResolver;

    return-void
.end method


# virtual methods
.method public final a(LFH1;)Z
    .locals 1

    const/16 v0, 0x200

    invoke-static {v0, v0, p1}, LeM;->U(IILFH1;)Z

    move-result p1

    return p1
.end method

.method public final b(Ljm;Lvs1;)V
    .locals 7

    move-object v0, p2

    check-cast v0, LDm;

    iget-object v4, v0, LDm;->c:Lys1;

    iget-object v6, v0, LDm;->a:LIr0;

    const-string v1, "local"

    const-string v2, "exif"

    invoke-virtual {v0, v1, v2}, LDm;->j(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, LwQ0;

    move-object v2, p0

    move-object v3, p1

    move-object v5, p2

    invoke-direct/range {v1 .. v6}, LwQ0;-><init>(LxQ0;Ljm;Lys1;Lvs1;LIr0;)V

    new-instance p1, LDM;

    const/4 p2, 0x2

    invoke-direct {p1, v1, p2}, LDM;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p1}, LDm;->a(LEm;)V

    iget-object p1, v2, LxQ0;->a:Ljava/util/concurrent/Executor;

    invoke-interface {p1, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
