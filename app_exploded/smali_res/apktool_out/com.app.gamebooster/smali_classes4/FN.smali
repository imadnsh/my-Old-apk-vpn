.class public final LFN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMJ;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LyO;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    new-instance v0, LyO;

    invoke-direct {v0}, LyO;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LFN;->a:Landroid/content/Context;

    iput-object v0, p0, LFN;->b:LyO;

    return-void
.end method


# virtual methods
.method public final createDataSource()LOJ;
    .locals 3

    new-instance v0, LGN;

    iget-object v1, p0, LFN;->b:LyO;

    invoke-virtual {v1}, LyO;->createDataSource()LOJ;

    move-result-object v1

    iget-object v2, p0, LFN;->a:Landroid/content/Context;

    invoke-direct {v0, v2, v1}, LGN;-><init>(Landroid/content/Context;LOJ;)V

    return-object v0
.end method
