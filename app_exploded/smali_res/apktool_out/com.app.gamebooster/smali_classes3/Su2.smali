.class public final LSu2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lv62;

.field public final b:Lxc0;

.field public final c:Lqv2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "WMFgUpdater"

    invoke-static {v0}, Ly80;->l(Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase;Lrs1;Lev2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LSu2;->b:Lxc0;

    iput-object p3, p0, LSu2;->a:Lv62;

    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->workSpecDao()Lqv2;

    move-result-object p1

    iput-object p1, p0, LSu2;->c:Lqv2;

    return-void
.end method
