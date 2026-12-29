.class public final Lwj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHL1;
.implements LXN0;


# instance fields
.field public final a:LZN0;

.field public final b:LFL1;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LZN0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LZN0;-><init>(LXN0;Z)V

    iput-object v0, p0, Lwj1;->a:LZN0;

    new-instance v0, LGL1;

    new-instance v1, LfG;

    const/16 v2, 0x1d

    invoke-direct {v1, p0, v2}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, p0, v1}, LGL1;-><init>(LHL1;LfG;)V

    new-instance v1, LFL1;

    invoke-direct {v1, v0}, LFL1;-><init>(LGL1;)V

    iput-object v1, p0, Lwj1;->b:LFL1;

    return-void
.end method


# virtual methods
.method public final getLifecycle()LHN0;
    .locals 1

    iget-object v0, p0, Lwj1;->a:LZN0;

    return-object v0
.end method

.method public final getSavedStateRegistry()LEL1;
    .locals 1

    iget-object v0, p0, Lwj1;->b:LFL1;

    iget-object v0, v0, LFL1;->b:LEL1;

    return-object v0
.end method
