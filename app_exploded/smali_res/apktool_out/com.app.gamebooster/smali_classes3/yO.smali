.class public final LyO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LMJ;


# instance fields
.field public final a:LbA2;

.field public final b:I

.field public final c:I

.field public d:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LbA2;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, LbA2;-><init>(I)V

    iput-object v0, p0, LyO;->a:LbA2;

    const/16 v0, 0x1f40

    iput v0, p0, LyO;->b:I

    iput v0, p0, LyO;->c:I

    return-void
.end method


# virtual methods
.method public final createDataSource()LOJ;
    .locals 5

    new-instance v0, LBO;

    iget-boolean v1, p0, LyO;->d:Z

    iget-object v2, p0, LyO;->a:LbA2;

    iget v3, p0, LyO;->b:I

    iget v4, p0, LyO;->c:I

    invoke-direct {v0, v3, v4, v1, v2}, LBO;-><init>(IIZLbA2;)V

    return-object v0
.end method
