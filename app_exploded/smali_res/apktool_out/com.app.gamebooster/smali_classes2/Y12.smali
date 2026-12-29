.class public final LY12;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lb22;

.field public b:LHJ0;

.field public final c:LX12;

.field public final d:LX12;

.field public final e:LX12;


# direct methods
.method public constructor <init>(Lb22;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LY12;->a:Lb22;

    new-instance p1, LX12;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, LX12;-><init>(LY12;I)V

    iput-object p1, p0, LY12;->c:LX12;

    new-instance p1, LX12;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LX12;-><init>(LY12;I)V

    iput-object p1, p0, LY12;->d:LX12;

    new-instance p1, LX12;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, LX12;-><init>(LY12;I)V

    iput-object p1, p0, LY12;->e:LX12;

    return-void
.end method


# virtual methods
.method public final a()LHJ0;
    .locals 2

    iget-object v0, p0, LY12;->b:LHJ0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "SubcomposeLayoutState is not attached to SubcomposeLayout"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
