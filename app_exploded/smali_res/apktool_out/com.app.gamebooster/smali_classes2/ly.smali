.class public final Lly;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Z

.field public b:J

.field public final c:Lky;

.field public final d:Landroid/content/ClipboardManager;


# direct methods
.method public constructor <init>(Lry;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lly;->a:Z

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lly;->b:J

    new-instance v0, Lky;

    invoke-direct {v0, p1, p0}, Lky;-><init>(Lry;Lly;)V

    iput-object v0, p0, Lly;->c:Lky;

    :try_start_0
    invoke-virtual {p1}, Lry;->e()Landroid/content/ClipboardManager;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    instance-of v0, p1, LiI1;

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    check-cast p1, Landroid/content/ClipboardManager;

    iput-object p1, p0, Lly;->d:Landroid/content/ClipboardManager;

    return-void
.end method
